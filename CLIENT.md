# Rebuttal Protocol v1 — Client-to-Client Media Specification

## Overview
All real-time audio, webcam video, and livestream media between Peers in a voice room is transmitted peer-to-peer over WebRTC.

* Signaling: Peers exchange WebRTC signaling messages exclusively through the `peer_video` packet relayed by the server.
* State: UI visibility and media availability **MUST** be driven by server state packets (`peer_device_state`, `server_mute`).


---

## 1. Peer Roles & Glare
Every pair of Peers in a voice room deterministically assigns roles using lexicographical string comparison of their canonical `PeerUUID`s:

* Polite Peer (`local_peer_id < remote_peer_id`):
  * **MUST** yield to incoming SDP offers if a local offer is in flight (rolling back its pending local description before applying the remote offer).
  * **MUST NOT** create new media sections (`m=` lines) via offers. When it requires a new media section, it **MUST** send `{ renegotiate: role }` to the Impolite Peer.
* Impolite Peer (`local_peer_id > remote_peer_id`):
  * **MUST** ignore incoming SDP offers while its signaling state is not `"stable"`.
  * Owns media section creation and **MUST** generate and send SDP offers on initial connection and upon receiving `{ renegotiate: role }`.

---

## 2. `peer_video` Packet `payload` Schema
While the Client <-> Server specification types `peer_video.payload` as `unknown`, the `payload` field inside `peer_video` packets **SHOULD** be one of the following four structures. Payloads **MAY** contain other contents, but unknown contents **MUST** be safely dropped by Connections that do not recognize them.

### SDP Offer / Answer

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"offer" \| "answer"` | SDP session description type |
| `sdp` | `string` | Standard SDP payload |

### ICE Candidate

| Key | Type | Values |
| :--- | :--- | :--- |
| `candidate` | `string` | ICE candidate attribute line (empty string `""` indicates end-of-candidates) |
| `sdpMid` | `string \| null` | Media stream identification tag (`mid`) |
| `sdpMLineIndex` | `number \| null` | Zero-based index of the corresponding `m=` line |

* Connections **MUST** queue incoming ICE candidates received before a remote SDP description has been applied, and apply all queued candidates immediately after setting the remote description.

### Renegotiation Request

| Key | Type | Values |
| :--- | :--- | :--- |
| `renegotiate` | `"main" \| "slides"` | Sent by the Polite Peer to inform the Impolite Peer it needs to renegotiate an `m=` line |

### Livestream Subscription (`stream_on` / `stream_off`)

| Value | Type | Description |
| :--- | :--- | :--- |
| `"stream_on"` | `string` | Sent by a viewing Peer to opt in to the target Peer's livestream |
| `"stream_off"` | `string` | Sent by a viewing Peer to stop watching the target Peer's livestream |

---

## 3. Media Channels & Content Roles
Each WebRTC peer connection supports up to three logical media channels:

| Channel | Media Type | Role | Description |
| :--- | :--- | :--- | :--- |
| Voice | `audio` | — | Peer microphone audio |
| Webcam | `video` | `"main"` | Primary camera video |
| Livestream | `video` | `"slides"` | Secondary screen-share or window capture video |

### Stream Roles & Media Section Retention
* Role Mapping: Peers **MUST** distinguish `"main"` from `"slides"` video sections deterministically—either by SDP `a=content:main` / `a=content:slides` attributes (RFC 4796) or by canonical `m=` line ordering (`"main"` as the first video section, `"slides"` as the second video section) mapped by `mid`.
* Persistent Media Sections: Once negotiated, media sections **SHOULD NOT** be stopped or removed when a Peer disables its camera or stops streaming. Instead, the sender **SHOULD** detach its media source (sending silence/no frames) while keeping the `mid` slot intact for reuse.

---

## 4. Behavior

### 4.1 Voice Room Entry & Initial Negotiation
Upon receiving `voice_session_started` for a room (and upon receiving `join_room` for new entrants), for each other Peer in `room.peers`:

1. Both Peers initialize a WebRTC peer connection.
2. The Impolite Peer establishes the initial `audio` and `"main"` `video` media sections (bidirectional) and sends an SDP `offer`.
3. The Polite Peer applies the `offer`, attaches its enabled local `audio` and `"main"` `video` sources, and replies with an SDP `answer`.

### 4.2 Microphone & Webcam State Changes
1. When a Peer toggles its microphone, camera, livestream, or talking state, the Connection sends a `peer_device_state` packet to the server and attaches or detaches the local media source on its WebRTC peer connections.
2. Receiving Peers **MUST** update in-room Peer UI state (such as displaying the User's avatar vs. video surface and showing muted/no-camera/talking indicators) based on the server's `peer_device_state` packets and not the WebRTC media properties.
3. Audio Transmission & Playback Rules:
   * Connections **MUST** silence outbound audio frames whenever `talking` is `false` (push-to-talk released or voice activity below threshold).
   * Connections **MUST NOT** play audio received from any Peer belonging to a User whose `suppress` flag is `true` (`server_mute`).

### 4.3 On-Demand Livestreaming (`peer_device_state.livestream` & `peer_video`)
Livestream media is transmitted only to Peers that explicitly opt in:

1. Stream Announcement: The broadcasting Peer starts capturing and sends `peer_device_state` with `livestream` . The broadcaster **MUST NOT** initiate negotiation of the `"slides"` media channel until requested via `"stream_on"`.
2. Viewer Opt-In:
   * Upon receiving `peer_device_state` with `livestream !== null`, other Peers **SHOULD** indicate that the broadcasting Peer has a livestream available and offer the user a way to watch.
   * To opt in, the watching Peer sends `peer_video` "stream_on".
3. Stream Delivery:
   * Upon receiving `peer_video` "stream_on", if the broadcaster currently has a livestream, it binds its `"slides"` video source to that WebRTC peer connection:
     * If a `"slides"` media section already exists, the broadcaster binds the video source directly (renegotiating only if the section direction is inactive).
     * If no `"slides"` media section exists and the broadcaster is Impolite, it creates the `"slides"` section and sends an SDP `offer`.
     * If no `"slides"` media section exists and the broadcaster is Polite, it sends `{ renegotiate: "slides" }` to `viewer_peer_id`, instructing the viewer (Impolite) to create the `"slides"` section and send an SDP `offer`.
4. Viewer Opt-Out: When a viewer stops watching, it sends `peer_video` "stream_off". The broadcaster detaches the `"slides"` video source for that Peer.
5. Stream End: When the broadcaster stops streaming, it sends `peer_device_state` `livestream: null`, and detaches its `"slides"` video source from all WebRTC peer connections.

### 4.4 Room Exit & Disconnection
* Upon receiving `leave_room` for another Peer or `voice_session_ended`, Connections **MUST** close the corresponding WebRTC peer connection(s), release associated media decoders/renderers, and remove the departed Peer's media and livestream tiles from the room view.
