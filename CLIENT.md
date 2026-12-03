# Rebuttal Protocol v1 — Client-to-Client Media Specification

## Overview
All real-time audio, webcam video, and livestream media between participants in a voice room is transmitted peer-to-peer over WebRTC.

* Signaling: Peers exchange WebRTC signaling messages exclusively through the `video` packet relayed by the server.
* State: UI visibility and media availability **MUST** be driven by server state packets (`chatdev`, `golive`, `letmesee`, `talking`, `servermute`).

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

## 4. Behavioral Flows

### 4.1 Voice Room Entry & Initial Negotiation
Upon joining a voice room (`joinroom`), for each existing participant in the voice room (relying on the `chatdev` state already cached and broadcast by the server):

1. Both peers initialize a peer connection.
2. The Impolite Peer establishes the initial `audio` and `"main"` `video` media sections (bidirectional) and sends an SDP `offer`.
3. The Polite Peer applies the `offer`, attaches its enabled local `audio` and `"main"` `video` sources, and replies with an SDP `answer`.

### 4.2 Microphone & Webcam State Changes
1. When a user toggles their microphone or camera, the client sends an updated `chatdev` packet to the server and attaches or detaches the local media source on its peer connections.
2. Receiving clients **MUST** update participant UI state (such as displaying the user's avatar vs. video surface and showing muted/no-camera indicators) based on the server's `chatdev` broadcast.
3. Audio Transmission & Playback Rules:
   * Clients **MUST** silence outbound audio frames whenever `talking` is `false` (push-to-talk released or voice activity below threshold).
   * Clients **MUST NOT** play audio received from any user whose `suppress` flag is `true` (`servermute`).

### 4.3 On-Demand Livestreaming (`golive` & `letmesee`)
Livestream media is transmitted only to peers that explicitly opt in:

1. Stream Announcement: Broadcaster starts capturing and sends `golive` (`livestate: true`, `livelabel`). Broadcaster **MUST NOT** initiate a negotiation of livestream media channel until requested via `letmesee`.
2. Viewer Opt-In:
   * Upon receiving `golive` (`livestate: true`), clients **SHOULD** show that broadcasting users have extra media content and offer the user a way to watch.
   * To opt in, the watcher client needs to send `letmesee` (`touserid: broadcaster_id`, `message: true`).
3. Stream Delivery:
   * Upon receiving `letmesee` (`fromuserid: viewer_id`, `message: true`), the broadcaster records `viewer_id` as an active viewer and binds its `"slides"` video source to that peer connection:
     * If a `"slides"` media section already exists, the broadcaster binds the video source directly (renegotiating only if the section direction is inactive).
     * If no `"slides"` media section exists and the broadcaster is Impolite, it creates the `"slides"` section and sends an SDP `offer`.
     * If no `"slides"` media section exists and the broadcaster is Polite, it sends `{ renegotiate: "slides" }` to `viewer_id`, instructing the viewer (Impolite) to create the `"slides"` section and send an SDP `offer`.
4. Viewer Opt-Out: When a viewer stops watching, it sends `letmesee` (`touserid: broadcaster_id`, `message: false`). The broadcaster removes `viewer_id` from its active viewers and detaches the `"slides"` video source for that peer.
5. Stream End: When the broadcaster stops streaming, it sends `golive` (`livestate: false`, `livelabel: ""`), clears all active viewers, and detaches its `"slides"` video source from all peer connections.

### 4.4 Room Exit & Disconnection
* Upon receiving `leaveRoom` or `disconnect` for a peer, clients **MUST** close the peer connection, release associated media decoders/renderers, and remove that user's participant and livestream tiles from the room view.
