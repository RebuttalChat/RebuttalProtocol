# Rebuttal Protocol v1

## Server to Client Messages

### `welcome`

| Key | Type | Values |
| :--- | :--- | :--- |
| `contextmenus` | `v1_shared_context_menu_collection` |  |


**MUST** be sent after successful login and switch to v1. Contains all custom context menu options supplied 
by server plugins


### `login`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `success` | `boolean` |  |


**MUST** be send after a login attempt.


### `updateUsers`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userList` | `v1_shared_user[]` |  |


Sent by server to all connected v1 clients. **MUST** be remade and resent every time the user list changes


### `updateRooms`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomList` | `v1_shared_room[]` |  |


Sent by server to all connected v1 clients. **MUST** be remade and resent every time the room list changes


### `chatdev`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `video` | `boolean` |  |
| `audio` | `boolean` |  |


Sent by server to all connected v1 clients. **MUST** be sent whenever a user sends a cts `chatdev` packet to server. The server *MUST* cache the last state of chatdev sent by each v1 user and send to all newly connecting users after protocol switch to v1


### `joinRoom`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `roomid` | `string` |  |


Sent by server to all connected v1 clients. **MUST** be sent whenever a user joins a voice room.


### `updateText`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |
| `segment` | `number` |  |
| `messages` | `v1_shared_message_real[]` |  |


Sent by server to all connected v1 clients. **MUST** be sent whenever a text message contents have changed.


### `leaveRoom`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `roomid` | `string` |  |


Sent by server to all connected v1 clients. **MUST** be sent whenever a user leaves a voice room.


### `video`

| Key | Type | Values |
| :--- | :--- | :--- |
| `payload` | `unknown` |  |
| `touserid` | `string` |  |
| `fromuserid` | `string` |  |


Sent by server to the user `touserid`. This **MUST** only originate from a `video` packet from a client.


### `updatePerms`

| Key | Type | Values |
| :--- | :--- | :--- |
| `perms` | `string[]` |  |


Sent by server to the user whenever something has changed their permissions.


### `updateGroups`

| Key | Type | Values |
| :--- | :--- | :--- |
| `groups` | `v1_shared_groups_list` |  |


Sent by server to all connected v1 clients whenever the list of groups is changed.


### `invite`

| Key | Type | Values |
| :--- | :--- | :--- |
| `invite_code` | `string` | A string which can be used in `signUp` to create a new account |


Sent by server as a successful reply to client generating an `invite`.


### `sendMessage`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |
| `message` | `v1_shared_message_real` |  |


Inform client of a new message sent to a text room


### `servermute`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `message` | `boolean` |  |


Sent by server in response to a successful `servermute` from a client. Sent to all connected v1 clients.


### `talking`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `talking` | `boolean` |  |


Sent by server in response to a successful `talking` from a client. Sent to all connected v1 clients.


### `golive`

| Key | Type | Values |
| :--- | :--- | :--- |
| `livestate` | `boolean` |  |
| `livelabel` | `string` |  |
| `userid` | `string` |  |
| `roomid` | `string` |  |


Sent by server in response to a successful `golive` from a client. Sent to all connected v1 clients.


### `letmesee`

| Key | Type | Values |
| :--- | :--- | :--- |
| `touserid` | `string` |  |
| `fromuserid` | `string` |  |
| `message` | `boolean` |  |


Sent by server in response to a `letmesee` from a client. Sent only to `touserid`


### `presentcustomwindow`

| Key | Type | Values |
| :--- | :--- | :--- |
| `window` | `any` | eslint-disable-next-line @typescript-eslint/no-explicit-any |


Produced by server plugins which supply extra configuration or information windows. The format is not yet fully agreed, so the client **MAY** ignore this for now.


### `disconnect`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |


Sent to all connected v1 clients when a connection belong to a user is disconnected.

This **MAY** be sent while the user is still connected on another connection.


## Client to Server Messages

### `invite`

| Key | Type | Values |
| :--- | :--- | :--- |
| `groupName` | `string` |  |


Instruct the server to create a new invite code. The invite code will be used to 
generate a user assigned to the group from `groupName`. If the current user does not
have permission to create an invite or has insufficient permission to create an invite
of that group then an `error` is returned to the client.


### `getmessages`

| Key | Type | Values |
| :--- | :--- | :--- |
| `segment` | `number | null | undefined` |  |
| `roomid` | `string` |  |


Get a segment of text messages. If segment is undefined the most recent segment **MUST** be returned.


### `message`

| Key | Type | Values |
| :--- | :--- | :--- |
| `filename` | `string | null` |  |
| `rawfile` | `string | null` | The file contents, in base64. The server **MUST** discard file uploads that are incorrectly formatted |
| `roomid` | `string` | The room this message is to be sent to |
| `message` | `v1_shared_message_ephemeral` |  |


Send a new message to a text room. If no file attachment is sent both rawfile
and filename **MUST** be null. If an attachment is sent, filename **MUST** be the name of the file,
and the server **MUST** accept any string and take any steps to clean or strip invalid names for
its own security. It **MAY** name the file anything else it desires for its own safety.


### `joinroom`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |


Request to join a voice-chat room


### `leaveroom`

Request to leave a voice-chat room


### `video`

| Key | Type | Values |
| :--- | :--- | :--- |
| `touserid` | `string` |  |
| `payload` | `unknown` |  |


Send a WebRTC payload via server directly to another user


### `golive`

| Key | Type | Values |
| :--- | :--- | :--- |
| `livestate` | `boolean` | true if you are now streaming content other than webcam/mic |
| `livelabel` | `string` | A short description of the contents of the stream, usually window title from screen share, but **MAY** be arbitrarily chosen by user or client |


Alert the server that you also have a live-stream/screen-share


### `letmesee`

| Key | Type | Values |
| :--- | :--- | :--- |
| `touserid` | `string` |  |
| `message` | `boolean` |  |


Request to view a users live-stream/screen-share


### `createroom`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomType` | `"voice" | "text"` |  |
| `roomName` | `string` |  |
| `position` | `number` |  |


Request to create a new room.


### `createuser`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userName` | `string` |  |
| `groupName` | `string` |  |
| `email` | `string` |  |


Request to create a new user. Alternative to signup for administrators


### `updateroom`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |
| `roomName` | `string` |  |


Request to change a room name


### `updateuser`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `userName` | `string` |  |


Request to change a user name


### `removeroom`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |


Request to delete a room


### `removeuser`

| Key | Type | Values |
| :--- | :--- | :--- |
| `withvengence` | `boolean` | if true, all messages and file uploads from this user must also be deleted. |
| `touserid` | `string` |  |


Request to delete a user


### `updatemessage`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `v1_shared_message_update` |  |


Request to change contents of a message


### `removemessage`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |
| `messageid` | `number` |  |


Request to remove a message. The server **MAY** choose to instead update the message
to have a "deleted" or similar message.


### `creategroup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `groupName` | `string` |  |


Request to create a new group


### `updategroup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `groupName` | `string` |  |
| `changes` | `v1_shared_group_change[]` |  |


Request to make permission changes to a group


### `removegroup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `groupName` | `string` |  |


Request to remove a group


### `setusergroup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `groupName` | `string` |  |


Request to set a user to belong to a group


### `chatdev`

| Key | Type | Values |
| :--- | :--- | :--- |
| `video` | `boolean` | true if the user has video capabilities and has not chosen to disable them |
| `audio` | `boolean` | true if the user has audio capabilities and has not chosen to disable them |


Inform the server about the state of devices


### `servermute`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userid` | `string` |  |
| `suppress` | `boolean` | true if the server has muted the user. Clients *SHOULD NOT* play any audio streams from muted users |


Request the server to mute the user.


### `talking`

| Key | Type | Values |
| :--- | :--- | :--- |
| `talking` | `boolean` |  |


Inform the server that the user is actively talking. The server **MUST** pass this on to connected clients with `talking` packet

The client **SHOULD** analyse the audio stream from the user to ascertain if they are talking to set and unset this. If the client or user has
chosen a "push to talk" approach, this **SHOULD** be set and unset by pressing and releasing the talk button. Clients **MUST** silence their own audio stream
if the user is not considered to be talking, and **MUST NOT** transmit background noise from microphones when the user is not talking.


### `contextoption`

| Key | Type | Values |
| :--- | :--- | :--- |
| `context` | `v1_shared_context_type` |  |
| `option` | `string` |  |
| `value` | `string` |  |


Inform the server that a context option has been activated.


### `windowinput`

| Key | Type | Values |
| :--- | :--- | :--- |
| `inputid` | `string` |  |
| `value` | `string` |  |
| `allinputs` | `string` |  |


Inform the server a window input has been changed. This is specifically ONLY for inputs sent to clients via `presentcustomwindow`


## Shared Objects

### `v1_shared_message_ephemeral`

| Key | Type | Values |
| :--- | :--- | :--- |
| `url` | `string | null` | An optional link to supply. Clients **MAY** ignore this, or **MAY** show a page preview, thumbnail or other indication of where it leads |
| `text` | `string` | The message contents |
| `tags` | `string[]` | a list of User UUIDs who are mentioend in this message. **MAY** contain users whos name are not directly listed in the message but the user has chosen to notify specifically |


A message in the making. Does not contain room or idx because it doesn't exist
in the server yet.


### `v1_shared_message_real`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |
| `idx` | `number | null` |  |
| `text` | `string` |  |
| `img` | `string | null` |  |
| `url` | `string | null` |  |
| `height` | `number | null` |  |
| `width` | `number | null` |  |
| `userid` | `string | null` |  |
| `tags` | `string[]` |  |
| `type` | `string | null` |  |
| `username` | `string` |  |


A message in-situ.


### `v1_shared_message_update`

| Key | Type | Values |
| :--- | :--- | :--- |
| `roomid` | `string` |  |
| `idx` | `number` |  |
| `text` | `string | undefined` |  |
| `img` | `string | undefined` |  |
| `url` | `string | undefined` |  |
| `width` | `number | undefined` |  |
| `height` | `number | undefined` |  |
| `userid` | `string | undefined` |  |
| `tags` | `string[] | undefined` |  |
| `type` | `string | undefined` |  |
| `username` | `string | undefined` |  |


A message update. contains new contents to replace previous contents with.


### `v1_shared_group_change`

| Key | Type | Values |
| :--- | :--- | :--- |
| `add` | `string | undefined` |  |
| `remove` | `string | undefined` |  |


Describes what permission changes are being made to a group


### `v1_shared_room`

| Key | Type | Values |
| :--- | :--- | :--- |
| `id` | `string` |  |
| `type` | `string` |  |
| `name` | `string` |  |
| `userlist` | `v1_shared_user[]` |  |
| `position` | `number` |  |


Describes a Room


### `v1_shared_user`

| Key | Type | Values |
| :--- | :--- | :--- |
| `id` | `string` |  |
| `currentRoom` | `string | null` |  |
| `livestate` | `boolean` |  |
| `livelabel` | `string` |  |
| `name` | `string` |  |
| `talking` | `boolean` |  |
| `suppress` | `boolean` |  |
| `status` | `boolean` |  |
| `avatar` | `string | undefined` |  |
| `hidden` | `boolean` |  |


Describes a User


### `v1_shared_context_menu`

| Key | Type | Values |
| :--- | :--- | :--- |
| `label` | `string` |  |
| `permissionRequired` | `string` | The permission required to see this item in a context menu and to use it. |
| `option` | `string` |  |


Describes a Context Menu item


### `v1_shared_context_menu_collection`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user` | `v1_shared_context_menu[]` | Items which can be shown on user-based context menus |
| `room` | `v1_shared_context_menu[]` | Items which can be shown on room-based context menus |
| `textroom` | `v1_shared_context_menu[]` | Items which can be shown on text-room-based context menus |
| `voiceroom` | `v1_shared_context_menu[]` | Items which can be shown on voice-room-based context menus |
| `message` | `v1_shared_context_menu[]` | Items which can be shown on text-message-based context menus |


Describes all the context menu items the server wishes the clients to show
Not stripped down to hide items from users without the required permission


### `v1_shared_groups_list`


