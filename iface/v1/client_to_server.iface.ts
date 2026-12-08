import {
    type ConnUUID,
    type RoomUUID,
    type UserUUID,
    type v1_shared_context_type,
    type v1_shared_group_change,
    type v1_shared_message_ephemeral,
    type v1_shared_message_update,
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
 * Revoke trust and disconnect a device (`ConnUUID`) belonging to the current user.
 */
export interface v1_cts_revoke_device {
    type: "revoke_device";
    /* Device connection identifier to revoke and disconnect */
    conn_uuid: ConnUUID;
}

/**
 * Instruct the server to create a new invite code. The invite code will be used to 
 * generate a user assigned to the group from `groupName`. If the current user does not
 * have permission to create an invite or has insufficient permission to create an invite
 * of that group then an `error` is returned to the client.
 */
export interface v1_cts_invite {
    type: "invite";
    group_name: string;
}

/**
 * Get a segment of text messages. If segment is undefined the most recent segment **MUST** be returned.
 */
export interface v1_cts_get_messages {
    type: "get_messages";
    segment: number | undefined;
    room_id: RoomUUID;
}

/**
 * Send a new message to a text room. If no file attachment is sent both raw_file
 * and file_name **MUST** be null. If an attachment is sent, filename **MUST** be the name of the file,
 * and the server **MUST** accept any string and take any steps to clean or strip invalid names for
 * its own security. It **MAY** name the file anything else it desires for its own safety.
 */
export interface v1_cts_message {
    type: "message";
    file_name: string | null;
    /* The file contents, in base64. The server **MUST** discard file uploads that are incorrectly formatted */
    raw_file: string | null;
    /* The room this message is to be sent to */
    room_id: RoomUUID;
    message: v1_shared_message_ephemeral;
}

/**
 * Request to join a voice-chat room on the current connection (`ConnUUID`).
 * If this user is already in `room_id` on another connection, the server **MUST** oust that
 * older connection from `room_id` via `voice_session_ended`.
 */
export interface v1_cts_join_room {
    type: "join_room";
    room_id: RoomUUID;
}

/**
 * Request to leave the active voice-chat room on the current connection (`ConnUUID`).
 */
export interface v1_cts_leave_room {
    type: "leave_room";
}

/**
 * Send a WebRTC signaling payload via server directly to another participant in the same voice room.
 * *MUST* only be seen by the ConnUUID in the shared active voice-room or not at all
 */
export interface v1_cts_video {
    type: "video";
    to_user_id: UserUUID;
    payload: unknown;
}

/**
 * Alert the server that this connection (`ConnUUID`) has a live-stream/screen-share.
 * Server relays to peers in the active voice room and aggregates user-level state (`live_state`, `live_label`).
 */
export interface v1_cts_go_live {
    type: "go_live";
    /* true if this connection is now streaming content other than webcam/mic */
    live_state: boolean;
    /* A short description of the contents of the stream, usually window title from screen share, but **MAY** be arbitrarily chosen by user or client */
    live_label: string;
}

/**
 * Request to view a user's live-stream/screen-share in the active voice room.
 */
export interface v1_cts_let_me_see {
    type: "let_me_see";
    to_user_id: UserUUID;
    message: boolean;
}

/**
 * Request to create a new room.
 */
export interface v1_cts_create_room {
    type: "create_room";
    room_type: "voice" | "text";
    room_name: string;
    position: number;
}

/**
 * Request to change a room name
 */
export interface v1_cts_update_room {
    type: "update_room";
    room_id: RoomUUID;
    room_name: string;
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
 * Request to change contents of a message
 */
export interface v1_cts_update_message {
    type: "update_message";
    message: v1_shared_message_update;
}

/**
 * Request to remove a message. The server **MAY** choose to instead update the message
 * to have a "deleted" or similar message.
 */
export interface v1_cts_remove_message {
    type: "remove_message";
    room_id: RoomUUID;
    message_id: number;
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
 * Inform the server about the state of devices
 */
export interface v1_cts_chat_device {
    type: "chat_dev";
    /* true if the user has video capabilities and has not chosen to disable them */
    video: boolean;
    /* true if the user has audio capabilities and has not chosen to disable them */
    audio: boolean;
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
 * Inform the server that the user is actively talking. The server **MUST** pass this on to connected clients with `talking` packet
 *
 * The client **SHOULD** analyse the audio stream from the user to ascertain if they are talking to set and unset this. If the client or user has
 * chosen a "push to talk" approach, this **SHOULD** be set and unset by pressing and releasing the talk button. Clients **MUST** silence their own audio stream
 * if the user is not considered to be talking, and **MUST NOT** transmit background noise from microphones when the user is not talking.
 */
export interface v1_cts_talking {
    type: "talking";
    talking: boolean;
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
    /* Valid upload path owned by the calling user, or `null` to revert to the server fallback without deleting the upload */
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
 * Upload a file directly to the server.
 * `file_name` be the name of the file, and the server **MUST** sanitize or rename it
 * for its own security. `raw_file` is the file contents in base64; the server **MUST** discard
 * incorrectly formatted uploads.
 */
export interface v1_cts_upload {
    type: "upload";
    /* Original filename; server **MUST** sanitize or rename for safety */
    file_name: string;
    /* File contents encoded in base64 */
    raw_file: string;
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


export type v1_cts_packet = v1_cts_invite |
    v1_cts_get_messages |
    v1_cts_message |
    v1_cts_join_room |
    v1_cts_leave_room |
    v1_cts_video |
    v1_cts_go_live |
    v1_cts_let_me_see |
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
    v1_cts_chat_device |
    v1_cts_server_mute |
    v1_cts_talking |
    v1_cts_context_option |
    v1_cts_window_input |
    v1_cts_list_uploads |
    v1_cts_delete_upload |
    v1_cts_set_avatar |
    v1_cts_set_server_name |
    v1_cts_upload |
    v1_cts_begin_two_factor_setup |
    v1_cts_confirm_two_factor_setup |
    v1_cts_set_gravatar_fallback |
    v1_cts_set_infinite_signup |
    v1_cts_set_external_address |
    v1_cts_set_plugin_enabled |
    v1_cts_set_storage |
    v1_cts_set_server_name |
    v1_cts_set_server_motd |
    v1_cts_disable_two_factor |
    v1_cts_revoke_device |
    v1_cts_set_server_image |
    v1_cts_change_password |
    v1_cts_delete_account;
