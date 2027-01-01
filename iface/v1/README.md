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
| `conn_id` | `string` |  |
| `peer_id` | `string` |  |
| `success` | `boolean` |  |


**MUST** be sent after a successful login and switch to v1, informing the client of its
authenticated `user_id` and bound `conn_id` and `peer_id`


### `update_users`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_list` | `v1_shared_user[]` |  |


Sent by server to all connected v1 clients. **MUST** be remade and resent every time the user list changes


### `update_rooms`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_list` | `v1_shared_room[]` |  |


Send by server to all connected v1 clients. Includes all public rooms
as well as private rooms the receiving user has access to.


### `join_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `peer_id` | `string` |  |
| `room_id` | `string` |  |


Sent by server to connected v1 clients. **MUST** be sent whenever a Peer joins a voice room.
Only sent to users who have permission to see this room


### `leave_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `peer_id` | `string` |  |
| `room_id` | `string` |  |


Sent by server to connected v1 clients. **MUST** be sent whenever a Peer leaves a voice room.
Only sent to users who have permission to see this room


### `update_text`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `segment` | `number` |  |
| `messages` | `v1_shared_message_real[]` |  |


Sent by server to connected v1 clients. **MUST** be sent whenever a text message contents have changed.
Only sent to users who have permission to see this room


### `voice_session_started`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `routing` | `v1_shared_routing` |  |


Sent to the Connection that joined `room_id`.
The client *SHOULD* send a `peer_device_state` to set its initial state in response to this


### `voice_session_ended`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |


Sent to the Connection that left `room_id`


### `update_perms`

| Key | Type | Values |
| :--- | :--- | :--- |
| `perms` | `string[]` |  |


Sent by server to the User whenever something has changed their permissions.


### `update_groups`

| Key | Type | Values |
| :--- | :--- | :--- |
| `groups` | `v1_shared_groups_list` |  |


Sent by server to all connected v1 clients whenever the list of groups is changed.


### `invite`

| Key | Type | Values |
| :--- | :--- | :--- |
| `invite_code` | `string` | A string which can be used in `sign_up` to create a new account |


An invite code to join this server
Sent by server as a successful reply to client generating an `invite`.


### `send_message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `v1_shared_message_real` |  |


Inform client of a new message sent to a text room.
Only sent to users who have permission to see this room


### `message_react`

| Key | Type | Values |
| :--- | :--- | :--- |
| `ref` | `v1_shared_message_reference` |  |
| `value` | `v1_shared_reacts` |  |


Inform client that the reacts to a message have changed.
Only sent to users who have permission to see this room


### `update_seen`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `ref` | `v1_shared_message_reference` |  |


Tell a client that a user has seen up to and including
`idx` in a room. These should be sent to users on switching to v1
and as a broastcast in response to CtS seen.

If these are referencing a private room, it should only be sent to other members
of that private room

These are not broadcast to all users if the user_id has opted out of
`seen`


### `server_mute`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `message` | `boolean` |  |


Sent by server in response to a successful `servermute` from a client. Sent to all connected v1 clients.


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


Sent to the requesting Connection in response to `begin_two_factor_setup`.


### `update_devices`

| Key | Type | Values |
| :--- | :--- | :--- |
| `devices` | `v1_shared_device_metadata[]` | Trusted and active devices belonging to the authenticated user |


Sent to active Connections belonging to the same User whenever that Users
trusted/active device list changes (new device login, disconnect, or revocation).


### `two_factor_status`

| Key | Type | Values |
| :--- | :--- | :--- |
| `enabled` | `boolean` | Whether 2FA is currently enabled on the authenticated account |


Sent to the requesting Connection after `confirm_two_factor_setup` or `disable_two_factor`.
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


Sent to all connected v1 clients when a user's last active Connection disconnects
and the user is now offline.

This **MUST NOT** be sent while the User still has another active Connection connected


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


Sent in response to `list_uploads`, `delete_uploads`
and also when a users uploaded files list changes. To upload files to the server 
the user should POST to `/upload` with headers:
X-User-Id, X-Conn-Id, X-Password (Base64 encoded), Content-Length


### `message_receipt`

| Key | Type | Values |
| :--- | :--- | :--- |
| `req_id` | `string` |  |
| `ref` | `v1_shared_message_reference \| undefined` | Where our new message is. Undefined if refused by server |


A reply from server to an attempt to send a message


### `peer_device_state`

| Key | Type | Values |
| :--- | :--- | :--- |
| `peer_id` | `string` | Peer whose device state changed |
| `webcam` | `boolean` |  |
| `audio` | `boolean` |  |
| `livestream` | `string \| null` | A string if the Peer is broadcasting a livestream. null if not |
| `talking` | `boolean` | True if the user is talking |


Peer state relay, sent to all Peers in a voice room in response to a CtS `peer_device_state`.
The server **MAY** skip sending it if the contents match the last state of the peer unless
it is being sent to a newly joined Peer, who has no cached state


### `peer_video`

| Key | Type | Values |
| :--- | :--- | :--- |
| `payload` | `unknown` | WebRTC signaling payload (see `CLIENT.md` Section 2) |
| `to` | `string` | Target peer in the same voice room |
| `from` | `string` | Sending peer in the same voice room |


WebRTC signaling message as per `CLIENT.md`.
- In `routing: "p2p"` sessions: Relayed from `from` Peer to `to` Peer in the same room.
  Only relayed if both Connections are Peers.
- In `routing: "sfu"` sessions: Emitted by the server on behalf of `from` Peer (or the
  local `to` Peer for upstream tracks) to negotiate SFU-routed media streams.


### `warning`

| Key | Type | Values |
| :--- | :--- | :--- |
| `reason` | `string` |  |
| `req_id` | `string \| undefined` | For packets with receipts, server *MAY* send warnings with the req_id BEFORE the receipt to        allow for context |


Sent to clients when an issue has occured and an action
has not had the expected effect. Fatal errors *MUST* result in
close but *MAY* send a warning prior


### `private_room_receipt`

| Key | Type | Values |
| :--- | :--- | :--- |
| `req_id` | `string` |  |
| `room_id` | `string \| undefined` | Created or existing room ID; undefined if refused by server |


Reply to `create_private_room`. Also called when an existing 1-on-1 DM was returned.


### `private_room_overview`

| Key | Type | Values |
| :--- | :--- | :--- |
| `rooms` | `v1_shared_room[]` |  |


Pushed on v1 login and whenever any private room is created, edited, or deleted.
Sent **ONLY** to connected users with admin permission


### `v1_stc_packet`

**Type:** `v1_stc_welcome \| v1_stc_login \| v1_stc_update_rooms \| v1_stc_update_users \| v1_stc_peer_device_state \| v1_stc_join_room \| v1_stc_update_text \| v1_stc_leave_room \| v1_stc_voice_session_started \| v1_stc_voice_session_ended \| v1_stc_update_perms \| v1_stc_update_groups \| v1_stc_invite \| v1_stc_send_message \| v1_stc_server_mute \| v1_stc_present_custom_window \| v1_stc_close_custom_window \| v1_stc_update_devices \| v1_stc_two_factor_setup_challenge \| v1_stc_two_factor_status \| v1_stc_update_uploads \| v1_stc_update_server \| v1_stc_server_config \| v1_stc_disconnect \| v1_stc_peer_video \| v1_stc_message_receipt \| v1_stc_message_reacts \| v1_stc_seen \| v1_stc_warning \| v1_stc_private_room_receipt \| v1_stc_private_room_overview`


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
| `conn_id` | `string` | Device Connection identifier to revoke and disconnect |


Revoke trust and disconnect a Connection belonging to the current User.


### `invite`

| Key | Type | Values |
| :--- | :--- | :--- |
| `group_name` | `string` |  |


Instruct the server to create a new invite code. The invite code will be used to
generate a user assigned to the group from `group_name`. If the current user does not
have permission to create an invite or has insufficient permission to create an invite
of that group then a `warning` is returned to the client.


### `get_messages`

| Key | Type | Values |
| :--- | :--- | :--- |
| `segment` | `number \| undefined` |  |
| `room_id` | `string` |  |


Get a segment of text messages. If segment is undefined the most recent segment **MUST** be returned.
If the room_id references a private room and the calling user is not a member,
the server **MUST** act in the same way it would for a get_messages to a non-existant room


### `seen`

| Key | Type | Values |
| :--- | :--- | :--- |
| `ref` | `v1_shared_message_reference` |  |


Mark messages in a room up to and including `idx` as seen


### `message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `message` | `v1_shared_message_ephemeral` |  |
| `req_id` | `string` | Request ID, returned to user in v1_stc_message_receipt |


Send a new message to a text room.


### `message_react`

| Key | Type | Values |
| :--- | :--- | :--- |
| `ref` | `v1_shared_message_reference` |  |
| `reaction` | `string` | reaction *MUST* be a single grapheme cluster or blank to remove previous react.        Ideally the reaction should be an emoji |


Send a reaction to a message.


### `update_message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `v1_shared_message_update` |  |


Request to change contents of a message


### `join_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |


Request to join a voice-chat room on the current Connection.


### `leave_room`

Request to leave the active voice-chat room on the current Connection.


### `peer_video`

| Key | Type | Values |
| :--- | :--- | :--- |
| `to` | `string` |  |
| `payload` | `unknown` |  |


Send a WebRTC signaling payload as per `CLIENT.md`.
- In `routing: "p2p"` sessions: Relayed directly to the target `to` Peer in the same room.
  **MUST** only be sent to the `to` Peer, and **MUST NOT** be relayed if they are not Peers.
- In `routing: "sfu"` sessions: Intercepted by the server's media router on behalf of `to`
  or using the sender's own `PeerUUID` for upstream media negotiation.


### `create_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_type` | `v1_shared_room_type` |  |
| `room_name` | `string` |  |
| `position` | `number` |  |


Request to create a new room.


### `update_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `room_name` | `string` |  |
| `position` | `number` |  |


Request to change a room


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


### `remove_message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `ref` | `v1_shared_message_reference` |  |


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


### `peer_device_state`

| Key | Type | Values |
| :--- | :--- | :--- |
| `webcam` | `boolean \| undefined` |  |
| `audio` | `boolean \| undefined` |  |
| `livestream` | `string \| null \| undefined` | A string if the user is broadcasting a livestream. null if not |
| `talking` | `boolean \| undefined` | True if the user is talking |


Inform the server about the state of devices on this connection
If any is omitted the server **SHOULD** use retained previous state of that device
The client **SHOULD NOT** send this with all undefined devices


### `server_mute`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_id` | `string` |  |
| `suppress` | `boolean` | true if the server has muted the user. Clients **SHOULD NOT** play any audio streams from muted users |


Request the server to mute the user.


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
| `path` | `string \| null` | Valid upload path owned by the calling user, or `null` to revert to the server fallback |


Set or reset the calling user's avatar using an existing upload owned by that user.


### `set_server_image`

| Key | Type | Values |
| :--- | :--- | :--- |
| `path` | `string \| null` | Valid upload path accessible to the calling user, or `null` to revert to the default server image |


Set or reset the server icon using a valid upload the calling user has permission to use.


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


### `create_private_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_type` | `v1_shared_room_type` |  |
| `room_name` | `string \| undefined` | Optional custom title; if blank, clients *SHOULD* infer a name from participants other than self |
| `members` | `string[]` | Initial participants, if calling user isn't included it must be implicity included by server |
| `req_id` | `string` | Request ID, returned to user in v1_stc_private_room_receipt |


Create a private room or 1-on-1 DM. Requires private room permission.
If `members` contains a single target user and `room_name` is omitted, the server
**MAY** return an existing 1-on-1 private room between the two users instead of creating a duplicate.


### `invite_private_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `user_ids` | `string[]` |  |


Add one or more users to an existing private room.
Only available to users who are a member already or
by admin self-inviting. Existing members **MUST**
be alerted of the new member by a message from the server
added to the room


### `leave_private_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `user_id` | `string` | Target user to remove |


Remove a user from a private room (owner kick), or remove oneself (leave).
If no members remain, the server **MUST** delete the room.


### `public_seen`

| Key | Type | Values |
| :--- | :--- | :--- |
| `value` | `boolean` |  |


Change if this user wants their 'seen' state to be public


### `stage_raise`

| Key | Type | Values |
| :--- | :--- | :--- |
| `value` | `boolean` | True if the user is requesting to speak |


In a stage room, a user signals if they want to speak


### `stage_speaker`

| Key | Type | Values |
| :--- | :--- | :--- |
| `peer_id` | `string` |  |
| `value` | `boolean` |  |


In a stage room, admin promotes a user to speaker, or
returns them from speaker. If successful the server should
clear their `raise` state and emit another update_rooms

Users who are promoted to speaker may send a `value: false`
referencing one of their own peers to step down from speaker
without admin interaction


### `v1_cts_packet`

**Type:** `v1_cts_invite \| v1_cts_get_messages \| v1_cts_message \| v1_cts_message_react \| v1_cts_seen \| v1_cts_join_room \| v1_cts_leave_room \| v1_cts_create_room \| v1_cts_update_room \| v1_cts_update_user \| v1_cts_remove_room \| v1_cts_remove_user \| v1_cts_update_message \| v1_cts_remove_message \| v1_cts_create_group \| v1_cts_update_group \| v1_cts_remove_group \| v1_cts_set_user_group \| v1_cts_server_mute \| v1_cts_context_option \| v1_cts_window_input \| v1_cts_list_uploads \| v1_cts_delete_upload \| v1_cts_set_avatar \| v1_cts_set_server_name \| v1_cts_begin_two_factor_setup \| v1_cts_confirm_two_factor_setup \| v1_cts_set_gravatar_fallback \| v1_cts_set_infinite_signup \| v1_cts_set_external_address \| v1_cts_set_plugin_enabled \| v1_cts_set_storage \| v1_cts_set_server_motd \| v1_cts_disable_two_factor \| v1_cts_revoke_device \| v1_cts_set_server_image \| v1_cts_change_password \| v1_cts_delete_account \| v1_cts_peer_video \| v1_cts_peer_device_state \| v1_cts_create_private_room \| v1_cts_invite_private_room \| v1_cts_leave_private_room \| v1_cts_public_seen \| v1_cts_stage_raise \| v1_cts_stage_speaker`


## Shared Objects

### `v1_shared_message_reference`

| Key | Type | Values |
| :--- | :--- | :--- |
| `room_id` | `string` |  |
| `idx` | `number` |  |


A pointer to a message


### `v1_shared_message_ephemeral`

| Key | Type | Values |
| :--- | :--- | :--- |
| `text` | `string` | The message contents |
| `url` | `string[]` | A collection of URLs this message links to |
| `tags` | `string[]` | a list of User UUIDs who are mentioned in this message. **MAY** contain users whos name are not directly listed in the message but the user has chosen to notify specifically |
| `attachment` | `string[]` | attachments, as a list of server relative paths. |
| `reply` | `v1_shared_message_reference[]` | other messages this references |


A message in the making. If the user has invalid permissions for attachments they should be removed by server


### `v1_shared_message_real`

| Key | Type | Values |
| :--- | :--- | :--- |
| `ref` | `v1_shared_message_reference` |  |
| `text` | `string` | The message contents |
| `url` | `string[]` | A list of URL links |
| `user_id` | `string \| null` | The user who sent the message |
| `tags` | `string[]` | A list of users who are tagged in this message |
| `attachment` | `v1_shared_upload[]` | A list of attachments |
| `reply` | `v1_shared_message_reference[]` | A list of messages this is a reply to |
| `reacts` | `v1_shared_reacts` |  |
| `type` | `string \| null` |  |
| `user_name` | `string` | Used for name when user_id is null |
| `img` | `string` | Used for avatar when user_id is null |
| `created_at` | `number` | Unix timestamp (ms) when the message was created. Epoch must omit time/timesince from UI |
| `edited_at` | `number \| null` | Unix timestamp (ms) when the message was last edited, or null if never edited |


A message in-situ.


### `v1_shared_message_update`

| Key | Type | Values |
| :--- | :--- | :--- |
| `ref` | `v1_shared_message_reference` |  |
| `text` | `string \| undefined` | If not undefined, the new contents of the message |
| `url` | `string[] \| undefined` | If not undefined, the new list of URLs |
| `tags` | `string[] \| undefined` | If not undefined, the new list of tags |
| `attachment` | `string[] \| undefined` | If not undefined, the new list of attachments |
| `reply` | `v1_shared_message_reference[] \| undefined` | If not undefined, the new list of messages this is a reply to |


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
| `type` | `v1_shared_room_type` |  |
| `name` | `string` |  |
| `peers` | `string[]` | List of Peer connections in this room. |
| `position` | `number` |  |
| `owner` | `string \| undefined` | Undefined means public room |
| `members` | `string[]` | List of Users that have permission to be in this room. If owner is Undefined, this is unused |
| `focused` | `string[]` | In 'stage' a list of peers who are focused |
| `raised` | `string[]` | In 'stage' a list of peers who wish to be focused |


Describes a Room


### `v1_shared_device_metadata`

| Key | Type | Values |
| :--- | :--- | :--- |
| `conn_id` | `string` |  |
| `trusted_at` | `number` |  |
| `last_seen` | `number` |  |
| `online` | `boolean` |  |
| `is_current` | `boolean` |  |
| `device` | `v0_shared_device` |  |


Describes a trusted/active Connection belonging to the authenticated user.


### `v1_shared_user`

| Key | Type | Values |
| :--- | :--- | :--- |
| `id` | `string` |  |
| `peers` | `string[]` | Which Peer connections are this user |
| `name` | `string` |  |
| `suppress` | `boolean` | This user is currently barred from sending message or media |
| `status` | `boolean` | true: online, false: offline |
| `avatar` | `string \| undefined` | URL to users avatar |
| `hidden` | `boolean` | This user is omitted from user list |
| `public_seen` | `boolean` | If this user has their 'seen' status visible |


Describes a User


### `v1_shared_upload`

| Key | Type | Values |
| :--- | :--- | :--- |
| `path` | `string` | Server-relative path to the uploaded asset |
| `thumbnail` | `string \| undefined` | Server-relative path to a generated preview thumbnail, if available (typically for images and videos) |
| `mime_type` | `string` | Server-sniffed MIME type of the asset (e.g. "image/webp", "video/mp4", "audio/mpeg") |
| `file_name` | `string` | Original filename |
| `user_id` | `string` | Owner of the upload |
| `uploaded_at` | `number` | Unix timestamp (ms) when uploaded |
| `size` | `number \| undefined` | File size in bytes, if tracked |
| `duration` | `number \| undefined` | Duration of media, in seconds |


This is used in v1_stc_update_uploads
It is also the response body of calls to `/upload` if successful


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
| `text_room` | `v1_shared_context_menu[]` | Items which can be shown on public text-room-based context menus |
| `voice_room` | `v1_shared_context_menu[]` | Items which can be shown on public voice-room-based context menus |
| `private_text_room` | `v1_shared_context_menu[]` | Items which can be shown on private text-room-based context menus |
| `private_voice_room` | `v1_shared_context_menu[]` | Items which can be shown on private voice-room-based context menus |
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
| `room_type` | `v1_shared_room_filter \| undefined` |  |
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


### `v1_shared_reacts`

| Key | Type | Values |
| :--- | :--- | :--- |
| `[key: string]` | `string` |  |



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


### `v1_shared_routing`

**Type:** `"sfu" \| "p2p"`

The manner in which media is routed


### `v1_shared_room_type`

**Type:** `"voice" \| "text" \| "stage" \| "announcement"`

Room types:
  - `text` is a text-message based room, using `v1_cts_get_messages` and `v1_stc_update_text` and similar
  - `voice` is a group voice-and-video chat using `v1_stc_voice_session_started`, `v1_cts_join_room` and similar
  - `stage` is a text-and-media chat room which supports both messaging and streaming
  - `announcement` is a text room where only permitted users may post toplevel messages and other users may react/reply


### `v1_shared_room_filter`

**Type:** `"voice" \| "text" \| "stage" \| "announcement" \| "any"`

Used in UI room drop down


### `v1_shared_context_type`

**Type:** `"user" \| "voice_room" \| "text_room" \| "private_voice_room" \| "private_text_room" \| "stage_room" \| "announcement_room" \| "message"`

Contexts to which context menu items can be affixed


### `UserUUID`

**Type:** `string`


### `RoomUUID`

**Type:** `string`


### `PeerUUID`

**Type:** `string`


