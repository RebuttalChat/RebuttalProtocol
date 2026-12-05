import {
    type ConnUUID,
    type RoomUUID,
    type UserUUID,
    type v1_shared_groups_list,
    type v1_shared_message_real,
    type v1_shared_room,
    type v1_shared_user,
    type v1_shared_custom_window,
    type v1_shared_server_config,
    type v1_shared_upload,
    type v1_shared_context_menu_collection,
    type v1_shared_device_metadata,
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
 * authenticated `user_id` and bound `conn_uuid`.
 */
export interface v1_stc_login {
    type: "login";
    user_id: UserUUID;
    conn_uuid: ConnUUID;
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
 * Sent by server to all connected v1 clients. **MUST** be remade and resent every time the room list changes
 */
export interface v1_stc_update_rooms {
    type: "update_rooms";
    room_list: v1_shared_room[];
}

/**
 * Global device state for `user_id`, sent to all connected v1 clients.
 * `video` is true if **any** active `ConnUUID` for `user_id` has `video: true` (same for `audio`).
 * Used for general user-list indicators only.
 */
export interface v1_stc_chat_dev {
    type: "chat_dev";
    user_id: UserUUID;
    video: boolean;
    audio: boolean;
}


/**
 * Sent by server to all connected v1 clients. **MUST** be sent whenever a user joins a voice room.
 */
export interface v1_stc_join_room {
    type: "join_room";
    user_id: UserUUID;
    room_id: RoomUUID;
}

/**
 * Sent by server to all connected v1 clients. **MUST** be sent whenever a text message contents have changed.
 */
export interface v1_stc_update_text {
    type: "update_text";
    room_id: RoomUUID;
    segment: number;
    messages: v1_shared_message_real[];
}

/**
 * Sent by server to all connected v1 clients. **MUST** be sent whenever a user leaves a voice room.
 */
export interface v1_stc_leave_room {
    type: "leave_room";
    user_id: UserUUID;
    room_id: RoomUUID;
}

/**
 * Sent to the connection that joined `room_id`.
 * Instructs that client instance to initialize its WebRTC peer connections and media devices for `room_id`.
 * The client *MUST* send a `room_chat_dev` to set its initial state in response to this
 */
export interface v1_stc_voice_session_started {
    type: "voice_session_started";
    room_id: RoomUUID;
}

/**
 * Sent to the specific `ConnUUID` that left or was ousted from `room_id`
 * (for example, when another `ConnUUID` of the same `UserUUID` joins `room_id`).
 * Instructs that client instance to tear down its WebRTC peer connections and media devices.
 */
export interface v1_stc_voice_session_ended {
    type: "voice_session_ended";
    room_id: RoomUUID;
    reason: "left" | "replaced_by_other_device";
}

/**
 * Sent by server to the user whenever something has changed their permissions.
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
 * Sent by server as a successful reply to client generating an `invite`.
 */
export interface v1_stc_invite {
    type: "invite";
    /* A string which can be used in `sign_up` to create a new account */
    invite_code: string;
}

/**
 * Inform client of a new message sent to a text room
 */
export interface v1_stc_send_message {
    type: "send_message";
    room_id: RoomUUID;
    message: v1_shared_message_real;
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
 * Global livestream state for `user_id`, sent to all connected v1 clients.
 * `live_state` is true if **any** active `ConnUUID` for `user_id` is livestreaming.
 * `live_label` is the label of the sole livestreaming `ConnUUID`, or a generic message when
 * more than one `ConnUUID` of `user_id` is livestreaming simultaneously.
 */
export interface v1_stc_go_live {
    type: "go_live";
    live_state: boolean;
    live_label: string;
    user_id: UserUUID;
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
 * Sent to the requesting `ConnUUID` in response to `begin_two_factor_setup`.
 */
export interface v1_stc_two_factor_setup_challenge {
    type: "two_factor_setup_challenge";
    secret: string;
    otpauth_uri: string;
}
/**
 * Sent **only** to active `ConnUUID`s belonging to the same `UserUUID` whenever that user's
 * trusted/active device list changes (new device login, disconnect, or revocation).
 */
export interface v1_stc_update_devices {
    type: "update_devices";
    /* Trusted and active devices belonging to the authenticated user */
    devices: v1_shared_device_metadata[];
}

/**
 * Sent to the requesting `ConnUUID` after `confirm_two_factor_setup` or `disable_two_factor`.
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
 * Sent to all connected v1 clients when a user's last active connection (`ConnUUID`) disconnects
 * and the user is now offline.
 *
 * This **MUST NOT** be sent while the user still has another active `ConnUUID` connected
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
 * Sent in response to `list_uploads` (or after `delete_upload`) with the target user's uploads.
 */
export interface v1_stc_update_uploads {
    type: "update_uploads";
    /* Owner of the returned uploads */
    user_id: UserUUID;
    /* List of uploaded items belonging to `user_id` */
    uploads: v1_shared_upload[];
}

/* ============================================================================
 * Voice-Room Peer Relay Packets
 * - Originate from one connection currently active in a voice room.
 * - **MUST NOT** be broadcast globally or to other `ConnUUID`s of the same user
 *   outside that voice room.
 * - Relayed **only** to other connections currently active in the same
 *   voice room.
 * - Other users are identified exclusively by `UserUUID`; `ConnUUID` values are
 *   never exposed across users.
 * ============================================================================ */

/**
 * Voice-room device state relay.
 * Sent **only** to other connections currently active in the sender's voice room
 * whenever the sender updates `chat_dev`, reflecting the state
 * of `user_id`'s single active connection in that room.
 */
export interface v1_stc_room_chat_dev {
    type: "room_chat_dev";
    /* Participant whose in-room device state changed */
    user_id: UserUUID;
    /* True if this participant's active voice connection has camera enabled */
    video: boolean;
    /* True if this participant's active voice connection has microphone enabled */
    audio: boolean;
}

/**
 * Voice-room speaking indicator relay.
 * Sent **only** to other connections currently active in the sender's voice room
 * whenever the sender updates `talking`.
 */
export interface v1_stc_room_talking {
    type: "room_talking";
    /* Participant whose speaking state changed */
    user_id: UserUUID;
    /* True while voice activity or push-to-talk is active on that connection */
    talking: boolean;
}

/**
 * Voice-room livestream announcement relay.
 * Sent **only** to other connections currently active in the sender's voice room
 * whenever the sender updates `go_live`.
 */
export interface v1_stc_room_go_live {
    type: "room_go_live";
    /* Participant whose in-room livestream state changed */
    user_id: UserUUID;
    /* True if this participant's active voice connection is currently streaming */
    live_state: boolean;
    /* Stream title/label supplied by the broadcasting connection */
    live_label: string;
}

/**
 * Voice-room WebRTC signaling relay.
 * Originating from `from_user_id`s connection in this room only, this **MUST** be relayed **only**
 * to `to_user_id`'s single active connection in the same voice room, and **MUST** be
 * dropped if either user is not currently active in that room.
 */
export interface v1_stc_video {
    type: "video";
    /* WebRTC signaling payload (see `CLIENT.md` Section 2) */
    payload: unknown;
    /* Target participant in the same voice room */
    to_user_id: UserUUID;
    /* Sending participant in the same voice room */
    from_user_id: UserUUID;
}

/**
 * Voice-room livestream opt-in/opt-out relay.
 * Originating from `from_user_id`'s connection in this room, this **MUST** be relayed **only**
 * to `to_user_id`'s single active connection in the same voice room, and **MUST** be
 * dropped if either user is not currently active in that room.
 */
export interface v1_stc_let_me_see {
    type: "let_me_see";
    to_user_id: UserUUID;
    from_user_id: UserUUID;
    /* `true` to subscribe to the broadcaster's livestream, `false` to unsubscribe */
    message: boolean;
}


export type v1_stc_packet =
    | v1_stc_welcome
    | v1_stc_login
    | v1_stc_update_rooms
    | v1_stc_update_users
    | v1_stc_chat_dev
    | v1_stc_join_room
    | v1_stc_update_text
    | v1_stc_leave_room
    | v1_stc_voice_session_started
    | v1_stc_voice_session_ended
    | v1_stc_video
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
    | v1_stc_room_chat_dev
    | v1_stc_room_talking
    | v1_stc_room_go_live
    | v1_stc_go_live
    | v1_stc_let_me_see;