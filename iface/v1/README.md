# Rebuttal Protocol v1

## Server to Client Messages

### `welcome`

| Key | Type | Values |
| :--- | :--- | :--- |
| `context_menus` | `v1_shared_context_menu_collection` |  |


**MUST** be sent after successful login and switch to v1. Contains all custom context menu options supplied
by server plugins


### `login`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `conn_uuid` | `string` |  |
| `success` | `boolean` |  |


**MUST** be sent after a successful login and switch to v1, informing the client of its
authenticated `user_id` and bound `conn_uuid`.


### `update_users`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_list` | `v1_shared_user[]` |  |


Sent by server to all connected v1 clients. **MUST** be remade and resent every time the user list changes


### `update_rooms`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_list` | `v1_shared_room[]` |  |


Sent by server to all connected v1 clients. **MUST** be remade and resent every time the room list changes


### `chat_dev`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `video` | `boolean` |  |
| `audio` | `boolean` |  |


Global device state for `user_id`, sent to all connected v1 clients.
`video` is true if **any** active `ConnUUID` for `user_id` has `video: true` (same for `audio`).
Used for general user-list indicators only.


### `join_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `room_id` | `string` |  |


Sent by server to all connected v1 clients. **MUST** be sent whenever a user joins a voice room.


### `update_text`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `segment` | `number` |  |
| `messages` | `v1_shared_message_real[]` |  |


Sent by server to all connected v1 clients. **MUST** be sent whenever a text message contents have changed.


### `leave_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `room_id` | `string` |  |


Sent by server to all connected v1 clients. **MUST** be sent whenever a user leaves a voice room.


### `voice_session_started`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |


Sent to the connection that joined `room_id`.
Instructs that client instance to initialize its WebRTC peer connections and media devices for `room_id`.
The client *MUST* send a `room_chat_dev` to set its initial state in response to this


### `voice_session_ended`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `reason` | `"left" \| "replaced_by_other_device"` |  |


Sent to the specific `ConnUUID` that left or was ousted from `room_id`
(for example, when another `ConnUUID` of the same `UserUUID` joins `room_id`).
Instructs that client instance to tear down its WebRTC peer connections and media devices.


### `update_perms`

| Key | Type | Values |
| :--- | :--- | :--- |
| `perms` | `string[]` |  |


Sent by server to the user whenever something has changed their permissions.


### `update_groups`

| Key | Type | Values |
| :--- | :--- | :--- |
| `groups` | `v1_shared_groups_list` |  |


Sent by server to all connected v1 clients whenever the list of groups is changed.


### `invite`

| Key | Type | Values |
| :--- | :--- | :--- |
| `invite_code` | `string` | A string which can be used in `sign_up` to create a new account |


Sent by server as a successful reply to client generating an `invite`.


### `send_message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `message` | `v1_shared_message_real` |  |


Inform client of a new message sent to a text room


### `server_mute`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `message` | `boolean` |  |


Sent by server in response to a successful `servermute` from a client. Sent to all connected v1 clients.


### `go_live`

| Key | Type | Values |
| :--- | :--- | :--- |
| `live_state` | `boolean` |  |
| `live_label` | `string` |  |
| `user_id` | `string` |  |


Global livestream state for `user_id`, sent to all connected v1 clients.
`live_state` is true if **any** active `ConnUUID` for `user_id` is livestreaming.
`live_label` is the label of the sole livestreaming `ConnUUID`, or a generic message when
more than one `ConnUUID` of `user_id` is livestreaming simultaneously.


### `present_custom_window`

| Key | Type | Values |
| :--- | :--- | :--- |
| `window` | `v1_shared_custom_window` |  |


Produced by server plugins which supply extra configuration or information windows.


### `close_custom_window`

| Key | Type | Values |
| :--- | :--- | :--- |
| `window_id` | `string` |  |


Close a plugin-provided window


### `two_factor_setup_challenge`

| Key | Type | Values |
| :--- | :--- | :--- |
| `secret` | `string` |  |
| `otpauth_uri` | `string` |  |


Sent to the requesting `ConnUUID` in response to `begin_two_factor_setup`.


### `update_devices`

| Key | Type | Values |
| :--- | :--- | :--- |
| `devices` | `v1_shared_device_metadata[]` | Trusted and active devices belonging to the authenticated user |


Sent **only** to active `ConnUUID`s belonging to the same `UserUUID` whenever that user's
trusted/active device list changes (new device login, disconnect, or revocation).


### `two_factor_status`

| Key | Type | Values |
| :--- | :--- | :--- |
| `enabled` | `boolean` | Whether 2FA is currently enabled on the authenticated account |


Sent to the requesting `ConnUUID` after `confirm_two_factor_setup` or `disable_two_factor`.
**SHOULD** also be sent once directly after switching to `v1` on login so the client knows
whether 2FA is enabled and can prompt the user to set it up.


### `update_server`

| Key | Type | Values |
| :--- | :--- | :--- |
| `name` | `string` | Updated server display name |
| `img` | `string` | Updated server icon URL/path |
| `message` | `string` | Updated server MOTD message |


Broadcast to all connected `v1` clients whenever the server's display name, icon, or MOTD changes,
allowing connected clients to update their cached server metadata without reconnecting.


### `disconnect`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |


Sent to all connected v1 clients when a user's last active connection (`ConnUUID`) disconnects
and the user is now offline.

This **MUST NOT** be sent while the user still has another active `ConnUUID` connected


### `server_config`

| Key | Type | Values |
| :--- | :--- | :--- |
| `config` | `v1_shared_server_config` | Current editable server configuration snapshot |


Sent once directly after `v1` login of a suitably permitted user
to populate client state/settings fields, and broadcast to permitted users
whenever editable server configuration (`gravatar_fallback`, `infinite_signup`,
`external_domain`/`external_port`, `plugins`, or `storage`) changes.


### `update_uploads`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` | Owner of the returned uploads |
| `uploads` | `v1_shared_upload[]` | List of uploaded items belonging to `user_id` |


Sent in response to `list_uploads` (or after `delete_upload`) with the target user's uploads.


### `room_chat_dev`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` | Participant whose in-room device state changed |
| `video` | `boolean` | True if this participant's active voice connection has camera enabled |
| `audio` | `boolean` | True if this participant's active voice connection has microphone enabled |


Voice-room device state relay.
Sent **only** to other connections currently active in the sender's voice room
whenever the sender updates `chat_dev`, reflecting the state
of `user_id`'s single active connection in that room.


### `room_talking`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` | Participant whose speaking state changed |
| `talking` | `boolean` | True while voice activity or push-to-talk is active on that connection |


Voice-room speaking indicator relay.
Sent **only** to other connections currently active in the sender's voice room
whenever the sender updates `talking`.


### `room_go_live`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` | Participant whose in-room livestream state changed |
| `live_state` | `boolean` | True if this participant's active voice connection is currently streaming |
| `live_label` | `string` | Stream title/label supplied by the broadcasting connection |


Voice-room livestream announcement relay.
Sent **only** to other connections currently active in the sender's voice room
whenever the sender updates `go_live`.


### `video`

| Key | Type | Values |
| :--- | :--- | :--- |
| `payload` | `unknown` | WebRTC signaling payload (see `CLIENT.md` Section 2) |
| `to_user_id` | `string` | Target participant in the same voice room |
| `from_user_id` | `string` | Sending participant in the same voice room |


Voice-room WebRTC signaling relay.
Originating from `from_user_id`s connection in this room only, this **MUST** be relayed **only**
to `to_user_id`'s single active connection in the same voice room, and **MUST** be
dropped if either user is not currently active in that room.


### `let_me_see`

| Key | Type | Values |
| :--- | :--- | :--- |
| `to_user_id` | `string` |  |
| `from_user_id` | `string` |  |
| `message` | `boolean` | `true` to subscribe to the broadcaster's livestream, `false` to unsubscribe |


Voice-room livestream opt-in/opt-out relay.
Originating from `from_user_id`'s connection in this room, this **MUST** be relayed **only**
to `to_user_id`'s single active connection in the same voice room, and **MUST** be
dropped if either user is not currently active in that room.


### `v1_stc_packet`

**Type:** `v1_stc_welcome \| v1_stc_login \| v1_stc_update_rooms \| v1_stc_update_users \| v1_stc_chat_dev \| v1_stc_join_room \| v1_stc_update_text \| v1_stc_leave_room \| v1_stc_voice_session_started \| v1_stc_voice_session_ended \| v1_stc_video \| v1_stc_update_perms \| v1_stc_update_groups \| v1_stc_invite \| v1_stc_send_message \| v1_stc_server_mute \| v1_stc_present_custom_window \| v1_stc_close_custom_window \| v1_stc_update_devices \| v1_stc_two_factor_setup_challenge \| v1_stc_two_factor_status \| v1_stc_update_uploads \| v1_stc_update_server \| v1_stc_server_config \| v1_stc_disconnect \| v1_stc_room_chat_dev \| v1_stc_room_talking \| v1_stc_room_go_live \| v1_stc_go_live \| v1_stc_let_me_see`


## Client to Server Messages

### `begin_two_factor_setup`

Begin 2FA enrollment


### `confirm_two_factor_setup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `code` | `string` |  |


Confirm 2FA enrollment with a valid verification code (server replies with `two_factor_status`
and marks the current `ConnUUID` as trusted).


### `disable_two_factor`

| Key | Type | Values |
| :--- | :--- | :--- |
| `password` | `string` |  |
| `code` | `string` |  |


Disable 2FA for the current user after verifying password and current 2FA code.


### `revoke_device`

| Key | Type | Values |
| :--- | :--- | :--- |
| `conn_uuid` | `string` | Device connection identifier to revoke and disconnect |


Revoke trust and disconnect a device (`ConnUUID`) belonging to the current user.


### `invite`

| Key | Type | Values |
| :--- | :--- | :--- |
| `group_name` | `string` |  |


Instruct the server to create a new invite code. The invite code will be used to 
generate a user assigned to the group from `groupName`. If the current user does not
have permission to create an invite or has insufficient permission to create an invite
of that group then an `error` is returned to the client.


### `get_messages`

| Key | Type | Values |
| :--- | :--- | :--- |
| `segment` | `number \| undefined` |  |
| `room_id` | `string` |  |


Get a segment of text messages. If segment is undefined the most recent segment **MUST** be returned.


### `message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `file_name` | `string \| null` |  |
| `raw_file` | `string \| null` | The file contents, in base64. The server **MUST** discard file uploads that are incorrectly formatted |
| `room_id` | `string` | The room this message is to be sent to |
| `message` | `v1_shared_message_ephemeral` |  |


Send a new message to a text room. If no file attachment is sent both raw_file
and file_name **MUST** be null. If an attachment is sent, filename **MUST** be the name of the file,
and the server **MUST** accept any string and take any steps to clean or strip invalid names for
its own security. It **MAY** name the file anything else it desires for its own safety.


### `join_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |


Request to join a voice-chat room on the current connection (`ConnUUID`).
If this user is already in `room_id` on another connection, the server **MUST** oust that
older connection from `room_id` via `voice_session_ended`.


### `leave_room`

Request to leave the active voice-chat room on the current connection (`ConnUUID`).


### `video`

| Key | Type | Values |
| :--- | :--- | :--- |
| `to_user_id` | `string` |  |
| `payload` | `unknown` |  |


Send a WebRTC signaling payload via server directly to another participant in the same voice room.
*MUST* only be seen by the ConnUUID in the shared active voice-room or not at all


### `go_live`

| Key | Type | Values |
| :--- | :--- | :--- |
| `live_state` | `boolean` | true if this connection is now streaming content other than webcam/mic |
| `live_label` | `string` | A short description of the contents of the stream, usually window title from screen share, but **MAY** be arbitrarily chosen by user or client |


Alert the server that this connection (`ConnUUID`) has a live-stream/screen-share.
Server relays to peers in the active voice room and aggregates user-level state (`live_state`, `live_label`).


### `let_me_see`

| Key | Type | Values |
| :--- | :--- | :--- |
| `to_user_id` | `string` |  |
| `message` | `boolean` |  |


Request to view a user's live-stream/screen-share in the active voice room.


### `create_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_type` | `"voice" \| "text"` |  |
| `room_name` | `string` |  |
| `position` | `number` |  |


Request to create a new room.


### `update_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `room_name` | `string` |  |


Request to change a room name


### `update_user`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `user_name` | `string` |  |


Request to change a user name


### `remove_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |


Request to delete a room


### `remove_user`

| Key | Type | Values |
| :--- | :--- | :--- |
| `with_vengeance` | `boolean` | if true, all messages and file uploads from this user must also be deleted. |
| `user_id` | `string` |  |


Request to delete a user


### `update_message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `v1_shared_message_update` |  |


Request to change contents of a message


### `remove_message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `message_id` | `number` |  |


Request to remove a message. The server **MAY** choose to instead update the message
to have a "deleted" or similar message.


### `create_group`

| Key | Type | Values |
| :--- | :--- | :--- |
| `group_name` | `string` |  |


Request to create a new group


### `update_group`

| Key | Type | Values |
| :--- | :--- | :--- |
| `group_name` | `string` |  |
| `changes` | `v1_shared_group_change[]` |  |


Request to make permission changes to a group


### `remove_group`

| Key | Type | Values |
| :--- | :--- | :--- |
| `group_name` | `string` |  |


Request to remove a group


### `set_user_group`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `group_name` | `string` |  |


Request to set a user to belong to a group


### `chat_dev`

| Key | Type | Values |
| :--- | :--- | :--- |
| `video` | `boolean` | true if the user has video capabilities and has not chosen to disable them |
| `audio` | `boolean` | true if the user has audio capabilities and has not chosen to disable them |


Inform the server about the state of devices


### `server_mute`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `suppress` | `boolean` | true if the server has muted the user. Clients **SHOULD NOT** play any audio streams from muted users |


Request the server to mute the user.


### `talking`

| Key | Type | Values |
| :--- | :--- | :--- |
| `talking` | `boolean` |  |


Inform the server that the user is actively talking. The server **MUST** pass this on to connected clients with `talking` packet

The client **SHOULD** analyse the audio stream from the user to ascertain if they are talking to set and unset this. If the client or user has
chosen a "push to talk" approach, this **SHOULD** be set and unset by pressing and releasing the talk button. Clients **MUST** silence their own audio stream
if the user is not considered to be talking, and **MUST NOT** transmit background noise from microphones when the user is not talking.


### `context_option`

| Key | Type | Values |
| :--- | :--- | :--- |
| `context` | `v1_shared_context_type` |  |
| `option` | `string` |  |
| `value` | `string` |  |


Inform the server that a context option has been activated.


### `window_input`

| Key | Type | Values |
| :--- | :--- | :--- |
| `window_id` | `string` |  |
| `input_id` | `string` |  |
| `value` | `string` |  |
| `all_inputs` | `{ [key: string]: string; }` |  |


Inform the server a window input has been changed. This is specifically ONLY for inputs sent to clients via `presentcustomwindow`


### `list_uploads`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string \| undefined` | Optional target user; requires permission when targeting another user |


Request the list of uploads for the calling user, or for `user_id` if permitted.


### `delete_upload`

| Key | Type | Values |
| :--- | :--- | :--- |
| `path` | `string` | Server-relative path of the upload to remove |
| `user_id` | `string \| undefined` | Optional owner of the upload; requires permission when targeting another user |


Delete a previously uploaded file belonging to the calling user, or to `user_id` if permitted.


### `set_avatar`

| Key | Type | Values |
| :--- | :--- | :--- |
| `path` | `string \| null` | Valid upload path owned by the calling user, or `null` to revert to the server fallback without deleting the upload |


Set or reset the calling user's avatar using an existing upload owned by that user.


### `set_server_image`

| Key | Type | Values |
| :--- | :--- | :--- |
| `path` | `string \| null` | Valid upload path accessible to the calling user, or `null` to revert to the default server image |


Set or reset the server icon using a valid upload the calling user has permission to use.


### `upload`

| Key | Type | Values |
| :--- | :--- | :--- |
| `file_name` | `string` | Original filename; server **MUST** sanitize or rename for safety |
| `raw_file` | `string` | File contents encoded in base64 |


Upload a file directly to the server.
`file_name` be the name of the file, and the server **MUST** sanitize or rename it
for its own security. `raw_file` is the file contents in base64; the server **MUST** discard
incorrectly formatted uploads.


### `set_server_name`

| Key | Type | Values |
| :--- | :--- | :--- |
| `name` | `string` | The new short name for the server |


Change the server name


### `set_gravatar_fallback`

| Key | Type | Values |
| :--- | :--- | :--- |
| `gravatar_fallback` | `string` |  |


Set the server's fallback avatar URL/style for users without a custom avatar.
Permission-gated.


### `set_infinite_signup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `group_name` | `string \| null` |  |


Enable or disable open (`"signup"`) registration.
When `group_name` is provided, new open signups are placed into that group; when `null`, open
signup is disabled and a valid invite code is required. Permission-gated.


### `set_external_address`

| Key | Type | Values |
| :--- | :--- | :--- |
| `external_domain` | `string \| null` | Public hostname, or `null` if unset |
| `external_port` | `number \| null` | Public port, or `null` to omit explicit port |


Update the server's advertised external domain and port (used for webhook URLs and external links).


### `set_plugin_enabled`

| Key | Type | Values |
| :--- | :--- | :--- |
| `plugin_name` | `string` | Name of the plugin to add or remove from `config.plugins` |
| `enabled` | `boolean` | `true` to enable in config, `false` to disable in config |


Enable or disable a plugin in server configuration.
Updates config only; plugins do not hot-load/unload and require a server restart to take effect.
Permission-gated.


### `set_storage`

| Key | Type | Values |
| :--- | :--- | :--- |
| `storage` | `string` | Target storage backend identifier |


Switch the configured storage backend in server configuration.
Takes effect only after a server restart. **WARNING**: There is no automatic data migration;
switching backends will start with an empty or previously existing state on that backend.
Permission-gated.


### `set_server_motd`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `string` | New MOTD message text |


Set or clear the server's Message of the Day (MOTD) shown on `connect`.
Permission-gated; triggers `update_server` broadcast.


### `change_password`

| Key | Type | Values |
| :--- | :--- | :--- |
| `old_password` | `string` | Current account password |
| `new_password` | `string` | New account password |
| `code` | `string \| undefined` | Current 6-digit TOTP code (required when 2FA is enabled) |


Change own account password.
Requires the current password, and a valid TOTP code if 2FA is enabled on the account.


### `delete_account`

| Key | Type | Values |
| :--- | :--- | :--- |
| `password` | `string` | Current account password |
| `code` | `string \| undefined` | Current 6-digit TOTP code (required when 2FA is enabled) |


Permanently delete the user's own account and associated uploads/messages.
Requires the account password, and a valid TOTP code if 2FA is enabled on the account.
Closes all active connections for the user and broadcasts `update_users`.


### `v1_cts_packet`

**Type:** `v1_cts_invite \| v1_cts_get_messages \| v1_cts_message \| v1_cts_join_room \| v1_cts_leave_room \| v1_cts_video \| v1_cts_go_live \| v1_cts_let_me_see \| v1_cts_create_room \| v1_cts_update_room \| v1_cts_update_user \| v1_cts_remove_room \| v1_cts_remove_user \| v1_cts_update_message \| v1_cts_remove_message \| v1_cts_create_group \| v1_cts_update_group \| v1_cts_remove_group \| v1_cts_set_user_group \| v1_cts_chat_device \| v1_cts_server_mute \| v1_cts_talking \| v1_cts_context_option \| v1_cts_window_input \| v1_cts_list_uploads \| v1_cts_delete_upload \| v1_cts_set_avatar \| v1_cts_set_server_name \| v1_cts_upload \| v1_cts_begin_two_factor_setup \| v1_cts_confirm_two_factor_setup \| v1_cts_set_gravatar_fallback \| v1_cts_set_infinite_signup \| v1_cts_set_external_address \| v1_cts_set_plugin_enabled \| v1_cts_set_storage \| v1_cts_set_server_motd \| v1_cts_disable_two_factor \| v1_cts_revoke_device \| v1_cts_set_server_image \| v1_cts_change_password \| v1_cts_delete_account`


## Shared Objects

### `v1_shared_message_ephemeral`

| Key | Type | Values |
| :--- | :--- | :--- |
| `url` | `string \| null` | An optional link to supply. Clients **MAY** ignore this, or **MAY** show a page preview, thumbnail or other indication of where it leads |
| `text` | `string` | The message contents |
| `tags` | `string[]` | a list of User UUIDs who are mentioned in this message. **MAY** contain users whos name are not directly listed in the message but the user has chosen to notify specifically |


A message in the making. Does not contain room or idx because it doesn't exist
in the server yet.


### `v1_shared_message_real`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `idx` | `number \| null` |  |
| `text` | `string` |  |
| `img` | `string \| null` |  |
| `url` | `string \| null` |  |
| `height` | `number \| null` |  |
| `width` | `number \| null` |  |
| `user_id` | `string \| null` |  |
| `tags` | `string[]` |  |
| `type` | `string \| null` |  |
| `user_name` | `string` |  |


A message in-situ.


### `v1_shared_message_update`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `idx` | `number` |  |
| `text` | `string \| undefined` |  |
| `img` | `string \| undefined` |  |
| `url` | `string \| undefined` |  |
| `width` | `number \| undefined` |  |
| `height` | `number \| undefined` |  |
| `user_id` | `string \| undefined` |  |
| `tags` | `string[] \| undefined` |  |
| `type` | `string \| undefined` |  |
| `user_name` | `string \| undefined` |  |


A message update. contains new contents to replace previous contents with.


### `v1_shared_group_change`

| Key | Type | Values |
| :--- | :--- | :--- |
| `add` | `string \| undefined` |  |
| `remove` | `string \| undefined` |  |


Describes what permission changes are being made to a group


### `v1_shared_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `id` | `string` |  |
| `type` | `string` |  |
| `name` | `string` |  |
| `user_list` | `v1_shared_user[]` |  |
| `position` | `number` |  |


Describes a Room


### `v1_shared_device_metadata`

| Key | Type | Values |
| :--- | :--- | :--- |
| `conn_uuid` | `string` |  |
| `trusted_at` | `number` |  |
| `last_seen` | `number` |  |
| `online` | `boolean` |  |
| `is_current` | `boolean` |  |
| `device` | `v0_shared_device` |  |


Describes a trusted/active device (`ConnUUID`) belonging to the authenticated user.


### `v1_shared_user`

| Key | Type | Values |
| :--- | :--- | :--- |
| `id` | `string` |  |
| `current_rooms` | `string[]` |  |
| `live_state` | `boolean` |  |
| `live_label` | `string` |  |
| `name` | `string` |  |
| `talking` | `boolean` |  |
| `suppress` | `boolean` |  |
| `status` | `boolean` |  |
| `avatar` | `string \| undefined` |  |
| `hidden` | `boolean` |  |


Describes a User


### `v1_shared_upload`

| Key | Type | Values |
| :--- | :--- | :--- |
| `path` | `string` | Server-relative path to the uploaded asset |
| `file_name` | `string` | Original filename |
| `user_id` | `string` | Owner of the upload |
| `uploaded_at` | `number` | Unix timestamp (ms) when uploaded |
| `size` | `number \| undefined` | File size in bytes, if tracked |



### `v1_shared_context_menu`

| Key | Type | Values |
| :--- | :--- | :--- |
| `label` | `string` |  |
| `permission_required` | `string` | The permission required to see this item in a context menu and to use it. |
| `option` | `string` |  |


Describes a Context Menu item


### `v1_shared_context_menu_collection`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user` | `v1_shared_context_menu[]` | Items which can be shown on user-based context menus |
| `room` | `v1_shared_context_menu[]` | Items which can be shown on room-based context menus |
| `text_room` | `v1_shared_context_menu[]` | Items which can be shown on text-room-based context menus |
| `voice_room` | `v1_shared_context_menu[]` | Items which can be shown on voice-room-based context menus |
| `message` | `v1_shared_context_menu[]` | Items which can be shown on text-message-based context menus |


Describes all the context menu items the server wishes the clients to show
Not stripped down to hide items from users without the required permission


### `v1_shared_custom_window`

| Key | Type | Values |
| :--- | :--- | :--- |
| `window_id` | `string` |  |
| `title` | `string` |  |
| `width` | `number \| undefined` |  |
| `body` | `v1_shared_ui_node` |  |
| `actions` | `v1_shared_ui_button[] \| undefined` |  |


Describes a window that a plugin wishes to present to the user


### `v1_shared_ui_select_option`

| Key | Type | Values |
| :--- | :--- | :--- |
| `label` | `string` |  |
| `value` | `string` |  |


Display/value pairing for one option in a select


### `v1_shared_ui_button`

| Key | Type | Values |
| :--- | :--- | :--- |
| `id` | `string` |  |
| `label` | `string` |  |
| `style` | `v1_shared_ui_button_style \| undefined` |  |
| `close_window` | `boolean \| undefined` |  |



### `v1_shared_ui_vstack`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"vstack"` |  |
| `spacing` | `number \| undefined` |  |
| `children` | `v1_shared_ui_node[]` |  |


Vertical list of elements


### `v1_shared_ui_hstack`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"hstack"` |  |
| `spacing` | `number \| undefined` |  |
| `children` | `v1_shared_ui_node[]` |  |


Horizontal list of elements


### `v1_shared_ui_section`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"section"` |  |
| `title` | `string \| undefined` |  |
| `description` | `string \| undefined` |  |
| `children` | `v1_shared_ui_node[]` |  |


Presentation element to assist in describing parts of UI


### `v1_shared_ui_text`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"text"` |  |
| `content` | `string` |  |
| `style` | `v1_shared_ui_text_style \| undefined` |  |



### `v1_shared_ui_image`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"image"` |  |
| `url` | `string` |  |
| `width` | `number \| undefined` |  |
| `height` | `number \| undefined` |  |



### `v1_shared_ui_divider`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"divider"` |  |



### `v1_shared_ui_textinput`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"textinput"` |  |
| `id` | `string` |  |
| `label` | `string \| undefined` |  |
| `placeholder` | `string \| undefined` |  |
| `value` | `string \| undefined` |  |
| `multiline` | `boolean \| undefined` |  |
| `secret` | `boolean \| undefined` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |



### `v1_shared_ui_numberinput`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"numberinput"` |  |
| `id` | `string` |  |
| `label` | `string \| undefined` |  |
| `value` | `number \| undefined` |  |
| `min` | `number \| undefined` |  |
| `max` | `number \| undefined` |  |
| `step` | `number \| undefined` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |



### `v1_shared_ui_slider`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"slider"` |  |
| `id` | `string` |  |
| `label` | `string \| undefined` |  |
| `value` | `number` |  |
| `min` | `number` |  |
| `max` | `number` |  |
| `step` | `number \| undefined` |  |
| `show_value` | `boolean \| undefined` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |



### `v1_shared_ui_color`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"color"` |  |
| `id` | `string` |  |
| `label` | `string \| undefined` |  |
| `value` | `string` |  |
| `allow_alpha` | `boolean \| undefined` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |


A color picker, either RGB or RGBA


### `v1_shared_ui_toggle`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"toggle"` |  |
| `id` | `string` |  |
| `label` | `string` |  |
| `description` | `string \| undefined` |  |
| `value` | `boolean` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |


A toggle button or checkbox


### `v1_shared_ui_select`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"select"` |  |
| `id` | `string` |  |
| `label` | `string \| undefined` |  |
| `value` | `string \| undefined` |  |
| `options` | `v1_shared_ui_select_option[]` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |


A dropdown or other select-one-of widget.


### `v1_shared_ui_userselect`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"userselect"` |  |
| `id` | `string` |  |
| `label` | `string \| undefined` |  |
| `value` | `string \| undefined` |  |
| `allow_none` | `boolean \| undefined` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |


A select which client populates with known users
Client is expected to maintain the contents of this select


### `v1_shared_ui_roomselect`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"roomselect"` |  |
| `id` | `string` |  |
| `label` | `string \| undefined` |  |
| `value` | `string \| undefined` |  |
| `room_type` | `"text" \| "voice" \| "any" \| undefined` |  |
| `allow_none` | `boolean \| undefined` |  |
| `trigger` | `v1_shared_ui_trigger \| undefined` |  |


A select which client populates with known rooms
Client is expected to maintain the contents of this select


### `v1_shared_ui_button_node`

| Key | Type | Values |
| :--- | :--- | :--- |
| `type` | `"button"` |  |
| `id` | `string` |  |
| `label` | `string` |  |
| `style` | `v1_shared_ui_button_style \| undefined` |  |
| `close_window` | `boolean \| undefined` |  |



### `v1_shared_groups_list`

| Key | Type | Values |
| :--- | :--- | :--- |
| `[key: string]` | `string[]` |  |


Key is group name, internal list is collection of permissions allowed to that group


### `v1_shared_server_config`

| Key | Type | Values |
| :--- | :--- | :--- |
| `gravatar_fallback` | `string \| null` | Fallback avatar style/URL when user has no custom avatar |
| `infinite_signup` | `string \| null` | Group name assigned to open signups, or `null` if invite-only |
| `external_domain` | `string \| null` | Publicly reachable hostname for external links/webhooks |
| `external_port` | `number \| null` | Publicly reachable port for external links/webhooks |
| `plugins` | `string[]` | List of plugin names enabled in config (takes effect after restart) |
| `storage` | `string` | Active storage backend identifier (takes effect after restart; no migration) |
| `available_plugins` | `string[] \| undefined` | Optional list of discoverable plugins on the server |
| `available_storage` | `string[] \| undefined` | Optional list of supported storage backends |
| `restart_required` | `boolean` | True when pending `plugins` or `storage` changes require a server restart |



### `v1_shared_ui_text_style`

**Type:** `"body" \| "heading" \| "caption" \| "monospace" \| "error"`

Accepted text styles


### `v1_shared_ui_button_style`

**Type:** `"default" \| "suggested" \| "destructive"`

Color or style hints for buttons


### `v1_shared_ui_trigger`

**Type:** `"change" \| "submit"`

Whether to call input changed on every alteration to an element or only on submit


### `v1_shared_ui_node`

**Type:** `v1_shared_ui_section \| v1_shared_ui_hstack \| v1_shared_ui_vstack \| v1_shared_ui_text \| v1_shared_ui_image \| v1_shared_ui_divider \| v1_shared_ui_textinput \| v1_shared_ui_numberinput \| v1_shared_ui_slider \| v1_shared_ui_color \| v1_shared_ui_toggle \| v1_shared_ui_select \| v1_shared_ui_userselect \| v1_shared_ui_roomselect \| v1_shared_ui_button_node`

All the elements that can be children UI elements


### `v1_shared_context_type`

**Type:** `"user" \| "room" \| "voice_room" \| "text_room" \| "message"`

Contexts to which context menu items can be affixed


### `UserUUID`

**Type:** `string`


### `RoomUUID`

**Type:** `string`


