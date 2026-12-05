# Rebuttal Protocol v1 — Client-to-Client Media Specification

## Overview
All real-time audio, webcam video, and livestream media between participants in a voice room is transmitted peer-to-peer over WebRTC.

* Signaling: Peers exchange WebRTC signaling messages exclusively through the `video` packet relayed by the server.
* State: UI visibility and media availability **MUST** be driven by server state packets (`room_chat_dev`, `room_go_live`, `let_me_see`, `room_talking`, `server_mute`).


---

## 1. Peer Roles & Glare
Every pair of peers in a voice room deterministically assign roles using lexicographical string comparison of their canonical `UserUUID`s:

* Polite Peer (`local_user_id < remote_user_id`):
  * **MUST** yield to incoming SDP offers if a local offer is in flight (rolling back its pending local description before applying the remote offer).
  * **MUST NOT** create new media sections (`m=` lines) via offers. When it requires a new media section, it **MUST** send `{ renegotiate: role }` to the impolite peer.
* Impolite Peer (`local_user_id > remote_user_id`):
  * **MUST** ignore incoming SDP offers while its signaling state is not `"stable"`.
  * Owns media section creation and **MUST** generate and send SDP offers on initial connection and upon receiving `{ renegotiate: role }`.

---

## 2. `video` Packet `payload` Schema
While the Client<-> Server lists video payload as `unknown`, the `payload` field inside `video` packets **SHOULD** be one of the following three structures. Payloads **MAY** contain other contents, but unknown contents **MUST** be safely dropped by clients who do not recognise it.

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

* Clients **MUST** queue incoming ICE candidates received before a remote SDP description has been applied, and apply all queued candidates immediately after setting the remote description.

### Renegotiation Request

| Key | Type | Values |
| :--- | :--- | :--- |
| `renegotiate` | `"main" \| "slides"` | Sent by the polite peer to inform the impolite peer it needs to renegotiate an m line |

---

## 3. Media Channels & Content Roles
Each peer connection supports up to three logical media channels:

| Channel | Media Type | Role | Description |
| :--- | :--- | :--- | :--- |
| Voice | `audio` | — | Participant microphone audio |
| Webcam | `video` | `"main"` | Primary camera video |
| Livestream | `video` | `"slides"` | Secondary screen-share or window capture video |

### Stream Roles & Media Section Retention
* Role Mapping: Peers **MUST** distinguish `"main"` from `"slides"` video sections deterministically—either by SDP `a=content:main` / `a=content:slides` attributes (RFC 4796) or by canonical `m=` line ordering (`"main"` as the first video section, `"slides"` as the second video section) mapped by `mid`.
* Persistent Media Sections: Once negotiated, media sections **SHOULD NOT** be stopped or removed when a user disables their camera or stops streaming. Instead, the sender **SHOULD** detach its media source (sending silence/no frames) while keeping the `mid` slot intact for reuse.

---
## 4. Behavior

### 4.1 Voice Room Entry & Initial Negotiation
Upon receiving `voice_session_started` for a room (and upon receiving `join_room` for new entrants), for each existing participant in the voice room (relying on the `room_chat_dev` state broadcast by the server):

1. Both peers initialize a peer connection.

2. The Impolite Peer establishes the initial `audio` and `"main"` `video` media sections (bidirectional) and sends an SDP `offer`.
3. The Polite Peer applies the `offer`, attaches its enabled local `audio` and `"main"` `video` sources, and replies with an SDP `answer`.

### 4.2 Microphone & Webcam State Changes
1. When a user toggles their microphone or camera, the client sends an updated `chat_dev` packet to the server and attaches or detaches the local media source on its peer connections.
2. Receiving clients **MUST** update in-room participant UI state (such as displaying the user's avatar vs. video surface and showing muted/no-camera indicators) based on the server's `room_chat_dev` broadcast.
3. Audio Transmission & Playback Rules:
   * Clients **MUST** silence outbound audio frames whenever `talking` is `false` (push-to-talk released or voice activity below threshold).
   * Clients **MUST NOT** play audio received from any user whose `suppress` flag is `true` (`server_mute`).


### 4.3 On-Demand Livestreaming (`go_live` & `let_me_see`)
Livestream media is transmitted only to peers that explicitly opt in:

1. Stream Announcement: Broadcaster starts capturing and sends `go_live` (`live_state: true`, `live_label`). Broadcaster **MUST NOT** initiate negotiation of the livestream media channel until requested via `let_me_see`.
2. Viewer Opt-In:
   * Upon receiving `room_go_live` (`live_state: true`), clients **SHOULD** show that the broadcasting user in the room has extra media content and offer the user a way to watch.
   * To opt in, the watcher client sends `let_me_see` (`to_user_id: broadcaster_id`, `message: true`).
3. Stream Delivery:
   * Upon receiving `let_me_see` (`from_user_id: viewer_id`, `message: true`), the broadcaster records `viewer_id` as an active viewer and binds its `"slides"` video source to that peer connection:
     * If a `"slides"` media section already exists, the broadcaster binds the video source directly (renegotiating only if the section direction is inactive).
     * If no `"slides"` media section exists and the broadcaster is Impolite, it creates the `"slides"` section and sends an SDP `offer`.
     * If no `"slides"` media section exists and the broadcaster is Polite, it sends `{ renegotiate: "slides" }` to `viewer_id`, instructing the viewer (Impolite) to create the `"slides"` section and send an SDP `offer`.
4. Viewer Opt-Out: When a viewer stops watching, it sends `let_me_see` (`to_user_id: broadcaster_id`, `message: false`). The broadcaster removes `viewer_id` from its active viewers and detaches the `"slides"` video source for that peer.
5. Stream End: When the broadcaster stops streaming, it sends `go_live` (`live_state: false`, `live_label: ""`), clears all active viewers, and detaches its `"slides"` video source from all peer connections.

### 4.4 Room Exit & Disconnection
* Upon receiving `leave_room` (or `voice_session_ended` for the local connection) for a peer, clients **MUST** close the peer connection, release associated media decoders/renderers, and remove that user's participant and livestream tiles from the room view.
