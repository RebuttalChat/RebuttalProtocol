import type {
    v1_shared_room_type,
    ConnUUID,
    RoomUUID,
    UserUUID,
    v1_shared_context_type,
    v1_shared_group_change,
    v1_shared_message_ephemeral,
    v1_shared_message_update,
    PeerUUID,
    v1_shared_message_reference,
} from "./shared.iface.ts";

/**
 * Begin 2FA enrollment
 */
export interface v1_cts_begin_two_factor_setup {
    type: "begin_two_factor_setup";
}

/**
 * Confirm 2FA enrollment with a valid verification code (server replies with `two_factor_status`
 * and marks the current `ConnUUID` as trusted).
 */
export interface v1_cts_confirm_two_factor_setup {
    type: "confirm_two_factor_setup";
    code: string; /* Verification code generated from the secret provided in `two_factor_setup_challenge` */
}

/**
 * Disable 2FA for the current user after verifying password and current 2FA code.
 */
export interface v1_cts_disable_two_factor {
    type: "disable_two_factor";
    password: string; /* Current account password for confirmation */
    code: string; /* Current valid 2FA verification code */
}

/**
 * Revoke trust and disconnect a Connection belonging to the current User.
 */
export interface v1_cts_revoke_device {
    type: "revoke_device";
    /* Device Connection identifier to revoke and disconnect */
    conn_id: ConnUUID;
}

/**
 * Instruct the server to create a new invite code. The invite code will be used to
 * generate a user assigned to the group from `group_name`. If the current user does not
 * have permission to create an invite or has insufficient permission to create an invite
 * of that group then a `warning` is returned to the client.
 */
export interface v1_cts_invite {
    type: "invite";
    group_name: string;
}

/**
 * Get a segment of text messages. If segment is undefined the most recent segment **MUST** be returned.
 * If the room_id references a private room and the calling user is not a member,
 * the server **MUST** act in the same way it would for a get_messages to a non-existant room
 */
export interface v1_cts_get_messages {
    type: "get_messages";
    segment: number | undefined;
    room_id: RoomUUID;
}

/**
 * Mark messages in a room up to and including `idx` as seen
 */
export interface v1_cts_seen {
    type: "seen";
    ref: v1_shared_message_reference;
}

/**
 * Send a new message to a text room.
 */
export interface v1_cts_message {
    type: "message";
    room_id: RoomUUID;
    message: v1_shared_message_ephemeral;
    /* Request ID, returned to user in v1_stc_message_receipt */
    req_id: string;
}

/**
 * Send a reaction to a message.
 */
export interface v1_cts_message_react {
    type: "message_react";
    ref: v1_shared_message_reference;
    /* reaction *MUST* be a single grapheme cluster or blank to remove previous react.
       Ideally the reaction should be an emoji */
    reaction: string;
}

/**
 * Request to change contents of a message
 */
export interface v1_cts_update_message {
    type: "update_message";
    message: v1_shared_message_update;
}

/**
 * Request to join a voice-chat room on the current Connection.
 */
export interface v1_cts_join_room {
    type: "join_room";
    room_id: RoomUUID;
}

/**
 * Request to leave the active voice-chat room on the current Connection.
 */
export interface v1_cts_leave_room {
    type: "leave_room";
}

/**
 * Send a WebRTC signaling payload as per `CLIENT.md`.
 * - In `routing: "p2p"` sessions: Relayed directly to the target `to` Peer in the same room.
 *   **MUST** only be sent to the `to` Peer, and **MUST NOT** be relayed if they are not Peers.
 * - In `routing: "sfu"` sessions: Intercepted by the server's media router on behalf of `to`
 *   or using the sender's own `PeerUUID` for upstream media negotiation.
 */
export interface v1_cts_peer_video {
    type: "peer_video";
    to: PeerUUID;
    payload: unknown;
}

/**
 * Request to create a new room.
 */
export interface v1_cts_create_room {
    type: "create_room";
    room_type: v1_shared_room_type;
    room_name: string;
    position: number;
}

/**
 * Request to change a room
 */
export interface v1_cts_update_room {
    type: "update_room";
    room_id: RoomUUID;
    room_name: string;
    position: number;
}

/** Request to change a user name */
export interface v1_cts_update_user {
    type: "update_user";
    user_id: UserUUID;
    user_name: string;
}

/**
 * Request to delete a room
 */
export interface v1_cts_remove_room {
    type: "remove_room";
    room_id: RoomUUID;
}

/**
 * Request to delete a user
 */
export interface v1_cts_remove_user {
    type: "remove_user";
    /* if true, all messages and file uploads from this user must also be deleted. */
    with_vengeance: boolean;
    user_id: UserUUID;
}

/**
 * Request to remove a message. The server **MAY** choose to instead update the message
 * to have a "deleted" or similar message.
 */
export interface v1_cts_remove_message {
    type: "remove_message";
    ref: v1_shared_message_reference;
}

/**
 * Request to create a new group
 */
export interface v1_cts_create_group {
    type: "create_group";
    group_name: string;
}

/**
 * Request to make permission changes to a group
 */
export interface v1_cts_update_group {
    type: "update_group";
    group_name: string;
    changes: v1_shared_group_change[];
}

/**
 * Request to remove a group
 */
export interface v1_cts_remove_group {
    type: "remove_group";
    group_name: string;
}

/**
 * Request to set a user to belong to a group
 */
export interface v1_cts_set_user_group {
    type: "set_user_group";
    user_id: UserUUID;
    group_name: string;
}

/**
 * Inform the server about the state of devices on this connection
 * If any is omitted the server **SHOULD** use retained previous state of that device
 * The client **SHOULD NOT** send this with all undefined devices
 */
export interface v1_cts_peer_device_state {
    type: "peer_device_state";
    webcam?: boolean;
    audio?: boolean;
    /* A string if the user is broadcasting a livestream. null if not */
    livestream?: string | null;
    /* True if the user is talking */
    talking?: boolean;
}

/**
 * Request the server to mute the user.
 */
export interface v1_cts_server_mute {
    type: "server_mute";
    user_id: UserUUID;
    /* true if the server has muted the user. Clients **SHOULD NOT** play any audio streams from muted users */
    suppress: boolean;
}

/**
 * Inform the server that a context option has been activated.
 */
export interface v1_cts_context_option {
    type: "context_option";
    context: v1_shared_context_type;
    option: string;
    value: string;
}

/**
 * Inform the server a window input has been changed. This is specifically ONLY for inputs sent to clients via `presentcustomwindow`
 */
export interface v1_cts_window_input {
    type: 'window_input';
    window_id: string;
    input_id: string;
    value: string;
    all_inputs: { [key: string]: string; };
}

/**
 * Request the list of uploads for the calling user, or for `user_id` if permitted.
 */
export interface v1_cts_list_uploads {
    type: "list_uploads";
    /* Optional target user; requires permission when targeting another user */
    user_id?: UserUUID;
}

/**
 * Delete a previously uploaded file belonging to the calling user, or to `user_id` if permitted.
 */
export interface v1_cts_delete_upload {
    type: "delete_upload";
    /* Server-relative path of the upload to remove */
    path: string;
    /* Optional owner of the upload; requires permission when targeting another user */
    user_id?: UserUUID;
}

/**
 * Set or reset the calling user's avatar using an existing upload owned by that user.
 */
export interface v1_cts_set_avatar {
    type: "set_avatar";
    /* Valid upload path owned by the calling user, or `null` to revert to the server fallback*/
    path: string | null;
}

/**
 * Set or reset the server icon using a valid upload the calling user has permission to use.
 */
export interface v1_cts_set_server_image {
    type: "set_server_image";
    /* Valid upload path accessible to the calling user, or `null` to revert to the default server image */
    path: string | null;
}

/**
 * Change the server name
 */
export interface v1_cts_set_server_name {
    type: "set_server_name";
    /* The new short name for the server */
    name: string;
}

/**
 * Set the server's fallback avatar URL/style for users without a custom avatar.
 * Permission-gated.
 */
export interface v1_cts_set_gravatar_fallback {
    type: "set_gravatar_fallback";
    gravatar_fallback: string;
}

/**
 * Enable or disable open (`"signup"`) registration.
 * When `group_name` is provided, new open signups are placed into that group; when `null`, open
 * signup is disabled and a valid invite code is required. Permission-gated.
 */
export interface v1_cts_set_infinite_signup {
    type: "set_infinite_signup";
    group_name: string | null;
}

/**
 * Update the server's advertised external domain and port (used for webhook URLs and external links).
 */
export interface v1_cts_set_external_address {
    type: "set_external_address";
    /* Public hostname, or `null` if unset */
    external_domain: string | null;
    /* Public port, or `null` to omit explicit port */
    external_port: number | null;
}

/**
 * Enable or disable a plugin in server configuration.
 * Updates config only; plugins do not hot-load/unload and require a server restart to take effect.
 * Permission-gated.
 */
export interface v1_cts_set_plugin_enabled {
    type: "set_plugin_enabled";
    /* Name of the plugin to add or remove from `config.plugins` */
    plugin_name: string;
    /* `true` to enable in config, `false` to disable in config */
    enabled: boolean;
}

/**
 * Switch the configured storage backend in server configuration.
 * Takes effect only after a server restart. **WARNING**: There is no automatic data migration;
 * switching backends will start with an empty or previously existing state on that backend.
 * Permission-gated.
 */
export interface v1_cts_set_storage {
    type: "set_storage";
    /* Target storage backend identifier */
    storage: string;
}

/**
 * Set or clear the server's Message of the Day (MOTD) shown on `connect`.
 * Permission-gated; triggers `update_server` broadcast.
 */
export interface v1_cts_set_server_motd {
    type: "set_server_motd";
    /* New MOTD message text */
    message: string;
}


/**
 * Change own account password.
 * Requires the current password, and a valid TOTP code if 2FA is enabled on the account.
 */
export interface v1_cts_change_password {
    type: "change_password";
    /* Current account password */
    old_password: string;
    /* New account password */
    new_password: string;
    /* Current 6-digit TOTP code (required when 2FA is enabled) */
    code?: string;
}

/**
 * Permanently delete the user's own account and associated uploads/messages.
 * Requires the account password, and a valid TOTP code if 2FA is enabled on the account.
 * Closes all active connections for the user and broadcasts `update_users`.
 */
export interface v1_cts_delete_account {
    type: "delete_account";
    /* Current account password */
    password: string;
    /* Current 6-digit TOTP code (required when 2FA is enabled) */
    code?: string;
}

/**
 * Create a private room or 1-on-1 DM. Requires private room permission.
 * If `members` contains a single target user and `room_name` is omitted, the server
 * **MAY** return an existing 1-on-1 private room between the two users instead of creating a duplicate.
 */
export interface v1_cts_create_private_room {
    type: "create_private_room";
    room_type: v1_shared_room_type;
    /* Optional custom title; if blank, clients *SHOULD* infer a name from participants other than self */
    room_name?: string;
    /* Initial participants, if calling user isn't included it must be implicity included by server */
    members: UserUUID[];
    /* Request ID, returned to user in v1_stc_private_room_receipt */
    req_id: string;
}

/**
 * Add one or more users to an existing private room.
 * Only available to users who are a member already or
 * by admin self-inviting. Existing members **MUST**
 * be alerted of the new member by a message from the server
 * added to the room
 */
export interface v1_cts_invite_private_room {
    type: "invite_private_room";
    room_id: RoomUUID;
    user_ids: UserUUID[];
}

/**
 * Remove a user from a private room (owner kick), or remove oneself (leave).
 * If no members remain, the server **MUST** delete the room.
 */
export interface v1_cts_leave_private_room {
    type: "leave_private_room";
    room_id: RoomUUID;
    /* Target user to remove */
    user_id: UserUUID;
}

/**
 * Change if this user wants their 'seen' state to be public
 */
export interface v1_cts_public_seen {
    type: "public_seen";
    value: boolean;
}

/**
 * In a stage room, a user signals if they want to speak
 */
export interface v1_cts_stage_raise {
    type: "stage_raise";
    /* True if the user is requesting to speak */
    value: boolean;
}

/**
 * In a stage room, admin promotes a user to speaker, or
 * returns them from speaker. If successful the server should
 * clear their `raise` state and emit another update_rooms
 * 
 * Users who are promoted to speaker may send a `value: false`
 * referencing one of their own peers to step down from speaker
 * without admin interaction
 */
export interface v1_cts_stage_speaker {
    type: "stage_speaker";
    peer_id: PeerUUID;
    value: boolean;
}

export type v1_cts_packet = v1_cts_invite |
    v1_cts_get_messages |
    v1_cts_message |
    v1_cts_message_react |
    v1_cts_seen |
    v1_cts_join_room |
    v1_cts_leave_room |
    v1_cts_create_room |
    v1_cts_update_room |
    v1_cts_update_user |
    v1_cts_remove_room |
    v1_cts_remove_user |
    v1_cts_update_message |
    v1_cts_remove_message |
    v1_cts_create_group |
    v1_cts_update_group |
    v1_cts_remove_group |
    v1_cts_set_user_group |
    v1_cts_server_mute |
    v1_cts_context_option |
    v1_cts_window_input |
    v1_cts_list_uploads |
    v1_cts_delete_upload |
    v1_cts_set_avatar |
    v1_cts_set_server_name |
    v1_cts_begin_two_factor_setup |
    v1_cts_confirm_two_factor_setup |
    v1_cts_set_gravatar_fallback |
    v1_cts_set_infinite_signup |
    v1_cts_set_external_address |
    v1_cts_set_plugin_enabled |
    v1_cts_set_storage |
    v1_cts_set_server_motd |
    v1_cts_disable_two_factor |
    v1_cts_revoke_device |
    v1_cts_set_server_image |
    v1_cts_change_password |
    v1_cts_delete_account |
    v1_cts_peer_video |
    v1_cts_peer_device_state |
    v1_cts_create_private_room |
    v1_cts_invite_private_room |
    v1_cts_leave_private_room |
    v1_cts_public_seen |
    v1_cts_stage_raise |
    v1_cts_stage_speaker;
