import type {
    ConnUUID,
    RoomUUID,
    UserUUID,
    v1_shared_groups_list,
    v1_shared_message_real,
    v1_shared_room,
    v1_shared_user,
    v1_shared_custom_window,
    v1_shared_server_config,
    v1_shared_upload,
    v1_shared_context_menu_collection,
    v1_shared_device_metadata,
    PeerUUID,
    v1_shared_reacts,
    v1_shared_message_reference,
    v1_shared_routing,
} from "./shared.iface.ts";

/**
 * **MUST** be sent after successful login and switch to v1. Contains all custom context menu options supplied
 * by server plugins
 */
export interface v1_stc_welcome {
    type: "welcome";
    context_menus: v1_shared_context_menu_collection;
}

/**
 * **MUST** be sent after a successful login and switch to v1, informing the client of its
 * authenticated `user_id` and bound `conn_id` and `peer_id`
 */
export interface v1_stc_login {
    type: "login";
    user_id: UserUUID;
    conn_id: ConnUUID;
    peer_id: PeerUUID;
    success: boolean;
}

/**
 * Sent by server to all connected v1 clients. **MUST** be remade and resent every time the user list changes
 */
export interface v1_stc_update_users {
    type: "update_users";
    user_list: v1_shared_user[];
}

/**
 * Send by server to all connected v1 clients. Includes all public rooms
 * as well as private rooms the receiving user has access to.
 */
export interface v1_stc_update_rooms {
    type: "update_rooms";
    room_list: v1_shared_room[];
}

/**
 * Sent by server to connected v1 clients. **MUST** be sent whenever a Peer joins a voice room.
 * Only sent to users who have permission to see this room
 */
export interface v1_stc_join_room {
    type: "join_room";
    peer_id: PeerUUID;
    room_id: RoomUUID;
}

/**
 * Sent by server to connected v1 clients. **MUST** be sent whenever a Peer leaves a voice room.
 * Only sent to users who have permission to see this room
 */
export interface v1_stc_leave_room {
    type: "leave_room";
    peer_id: PeerUUID;
    room_id: RoomUUID;
}

/**
 * Sent by server to connected v1 clients. **MUST** be sent whenever a text message contents have changed.
 * Only sent to users who have permission to see this room
 */
export interface v1_stc_update_text {
    type: "update_text";
    room_id: RoomUUID;
    segment: number;
    messages: v1_shared_message_real[];
}

/**
 * Sent to the Connection that joined `room_id`.
 * The client *SHOULD* send a `peer_device_state` to set its initial state in response to this
 */
export interface v1_stc_voice_session_started {
    type: "voice_session_started";
    room_id: RoomUUID;
    routing: v1_shared_routing;
}

/**
 * Sent to the Connection that left `room_id`
 */
export interface v1_stc_voice_session_ended {
    type: "voice_session_ended";
    room_id: RoomUUID;
}

/**
 * Sent by server to the User whenever something has changed their permissions.
 */
export interface v1_stc_update_perms {
    type: "update_perms";
    perms: string[];
}

/**
 * Sent by server to all connected v1 clients whenever the list of groups is changed.
 */
export interface v1_stc_update_groups {
    type: "update_groups";
    groups: v1_shared_groups_list;
}

/**
 * An invite code to join this server
 * Sent by server as a successful reply to client generating an `invite`.
 */
export interface v1_stc_invite {
    type: "invite";
    /* A string which can be used in `sign_up` to create a new account */
    invite_code: string;
}

/**
 * Inform client of a new message sent to a text room.
 * Only sent to users who have permission to see this room
 */
export interface v1_stc_send_message {
    type: "send_message";
    message: v1_shared_message_real;
}

/**
 * Inform client that the reacts to a message have changed.
 * Only sent to users who have permission to see this room
 */
export interface v1_stc_message_reacts {
    type: "message_react";
    ref: v1_shared_message_reference;
    value: v1_shared_reacts;
}

/**
 * Tell a client that a user has seen up to and including
 * `idx` in a room. These should be sent to users on switching to v1
 * and as a broastcast in response to CtS seen.
 *
 * If these are referencing a private room, it should only be sent to other members
 * of that private room
 *
 * These are not broadcast to all users if the user_id has opted out of
 * `seen`
 */
export interface v1_stc_seen {
    type: "update_seen";
    user_id: UserUUID;
    ref: v1_shared_message_reference;
}

/**
 * Sent by server in response to a successful `servermute` from a client. Sent to all connected v1 clients.
 */
export interface v1_stc_server_mute {
    type: "server_mute";
    user_id: UserUUID;
    message: boolean;
}

/**
 * Produced by server plugins which supply extra configuration or information windows.
 */
export interface v1_stc_present_custom_window {
    type: 'present_custom_window';
    window: v1_shared_custom_window;
}

/**
 * Close a plugin-provided window
 */
export interface v1_stc_close_custom_window {
    type: 'close_custom_window';
    window_id: string;
}

/**
 * Sent to the requesting Connection in response to `begin_two_factor_setup`.
 */
export interface v1_stc_two_factor_setup_challenge {
    type: "two_factor_setup_challenge";
    secret: string;
    otpauth_uri: string;
}
/**
 * Sent to active Connections belonging to the same User whenever that Users
 * trusted/active device list changes (new device login, disconnect, or revocation).
 */
export interface v1_stc_update_devices {
    type: "update_devices";
    /* Trusted and active devices belonging to the authenticated user */
    devices: v1_shared_device_metadata[];
}

/**
 * Sent to the requesting Connection after `confirm_two_factor_setup` or `disable_two_factor`.
 * **SHOULD** also be sent once directly after switching to `v1` on login so the client knows
 * whether 2FA is enabled and can prompt the user to set it up.
 */
export interface v1_stc_two_factor_status {
    type: "two_factor_status";
    /* Whether 2FA is currently enabled on the authenticated account */
    enabled: boolean;
}

/**
 * Broadcast to all connected `v1` clients whenever the server's display name, icon, or MOTD changes,
 * allowing connected clients to update their cached server metadata without reconnecting.
 */

export interface v1_stc_update_server {
    type: "update_server";
    /* Updated server display name */
    name: string;
    /* Updated server icon URL/path */
    img: string;
    /* Updated server MOTD message */
    message: string;
}

/**
 * Sent to all connected v1 clients when a user's last active Connection disconnects
 * and the user is now offline.
 *
 * This **MUST NOT** be sent while the User still has another active Connection connected
 */
export interface v1_stc_disconnect {
    type: "disconnect";
    user_id: UserUUID;
}


/**
 * Sent once directly after `v1` login of a suitably permitted user
 * to populate client state/settings fields, and broadcast to permitted users
 * whenever editable server configuration (`gravatar_fallback`, `infinite_signup`,
 * `external_domain`/`external_port`, `plugins`, or `storage`) changes.
 */
export interface v1_stc_server_config {
    type: "server_config";
    /* Current editable server configuration snapshot */
    config: v1_shared_server_config;
}

/**
 * Sent in response to `list_uploads`, `delete_uploads`
 * and also when a users uploaded files list changes. To upload files to the server 
 * the user should POST to `/upload` with headers:
 * X-User-Id, X-Conn-Id, X-Password (Base64 encoded), Content-Length
 */
export interface v1_stc_update_uploads {
    type: "update_uploads";
    /* Owner of the returned uploads */
    user_id: UserUUID;
    /* List of uploaded items belonging to `user_id` */
    uploads: v1_shared_upload[];
}

/**
 * A reply from server to an attempt to send a message
 */
export interface v1_stc_message_receipt {
    type: "message_receipt";
    req_id: string;
    /* Where our new message is. Undefined if refused by server */
    ref?: v1_shared_message_reference;
}

/**
 * Peer state relay, sent to all Peers in a voice room in response to a CtS `peer_device_state`.
 * The server **MAY** skip sending it if the contents match the last state of the peer unless
 * it is being sent to a newly joined Peer, who has no cached state
 */
export interface v1_stc_peer_device_state {
    type: "peer_device_state";
    /* Peer whose device state changed */
    peer_id: PeerUUID;
    webcam: boolean;
    audio: boolean;
    /* A string if the Peer is broadcasting a livestream. null if not */
    livestream: string | null;
    /* True if the user is talking */
    talking: boolean;
}

/**
 * WebRTC signaling message as per `CLIENT.md`.
 * - In `routing: "p2p"` sessions: Relayed from `from` Peer to `to` Peer in the same room.
 *   Only relayed if both Connections are Peers.
 * - In `routing: "sfu"` sessions: Emitted by the server on behalf of `from` Peer (or the
 *   local `to` Peer for upstream tracks) to negotiate SFU-routed media streams.
 */
export interface v1_stc_peer_video {
    type: "peer_video";
    /* WebRTC signaling payload (see `CLIENT.md` Section 2) */
    payload: unknown;
    /* Target peer in the same voice room */
    to: PeerUUID;
    /* Sending peer in the same voice room */
    from: PeerUUID;
}

/**
 * Sent to clients when an issue has occured and an action
 * has not had the expected effect. Fatal errors *MUST* result in
 * close but *MAY* send a warning prior
 */
export interface v1_stc_warning {
    type: "warning";
    reason: string;
    /* For packets with receipts, server *MAY* send warnings with the req_id BEFORE the receipt to
       allow for context */
    req_id?: string;
}

/**
 * Reply to `create_private_room`. Also called when an existing 1-on-1 DM was returned.
 */
export interface v1_stc_private_room_receipt {
    type: "private_room_receipt";
    req_id: string;
    /* Created or existing room ID; undefined if refused by server */
    room_id?: RoomUUID;
}

/**
 * Pushed on v1 login and whenever any private room is created, edited, or deleted.
 * Sent **ONLY** to connected users with admin permission
 */
export interface v1_stc_private_room_overview {
    type: "private_room_overview";
    rooms: v1_shared_room[];
}



export type v1_stc_packet =
    | v1_stc_welcome
    | v1_stc_login
    | v1_stc_update_rooms
    | v1_stc_update_users
    | v1_stc_peer_device_state
    | v1_stc_join_room
    | v1_stc_update_text
    | v1_stc_leave_room
    | v1_stc_voice_session_started
    | v1_stc_voice_session_ended
    | v1_stc_update_perms
    | v1_stc_update_groups
    | v1_stc_invite
    | v1_stc_send_message
    | v1_stc_server_mute
    | v1_stc_present_custom_window
    | v1_stc_close_custom_window
    | v1_stc_update_devices
    | v1_stc_two_factor_setup_challenge
    | v1_stc_two_factor_status
    | v1_stc_update_uploads
    | v1_stc_update_server
    | v1_stc_server_config
    | v1_stc_disconnect
    | v1_stc_peer_video
    | v1_stc_message_receipt
    | v1_stc_message_reacts
    | v1_stc_seen
    | v1_stc_warning
    | v1_stc_private_room_receipt
    | v1_stc_private_room_overview;
