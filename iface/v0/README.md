# Rebuttal Protocol v0

## Server to Client Messages

### `connect`

| Key | Type | Values |
| :--- | :--- | :--- |
| `name` | `string` | Server display name |
| `message` | `string` | MOTD to show the user before login |
| `icon` | `string` | Icon URL (SHOULD match server domain and port) |
| `protocols` | `string[]` | Protocol versions offered by the server (MUST NOT contain `v0`) |


**MUST** be sent by the server directly after a client connects.
The icon URL **SHOULD** be a full URL, **SHOULD** use the same domain and port as the server
and clients **SHOULD** refuse to look it up if the domain and port are incorrect, or if it cannot
handle the file type. The list of protocols **MUST** contain at least one protocol to switch to
and **MUST NOT** contain v0.


### `login_challenge`

| Key | Type | Values |
| :--- | :--- | :--- |
| `reason` | `v0_shared_login_challenge_reason` |  |
| `message` | `string \| undefined` |  |


Authentication challenge sent during v0 handshake without closing the socket:
- `"retry_new_conn_uuid"`: The supplied `conn_uuid` is already bound to another user or to a
  different `device` (`client`, `os`, `type`) tuple. The client **MUST** generate a fresh
  `ConnUUID`, persist it, and resend `login` (or `signup`).
- `"two_factor_required"`: Credentials (`email` and `password`) are valid and the account has
  2FA enabled, but this device is not yet trusted. To continue login, the client **SHOULD**
  prompt the user for a 2FA code and reply with `login_two_factor`.


### `error`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `string` |  |


Sent by the server whenever it has received an invalid or malformed packet,
when it encounters an unknown error which this connection cannot recover from or
when it encounters an unknown error which will cause it to exit or restart.

This packet **MUST** be followed by a disconnect of whichever clients it is sent to by the
server.


### `refresh_now`

Sent by the server when the client **MUST** log the user out and return them to the login screen.
In this case the client **SHOULD NOT** automatically log the user in again with saved credentials.


### `v0_stc_packet`

**Type:** `v0_stc_connect_packet \| v0_stc_login_challenge \| v0_stc_error \| v0_stc_refresh_now`


## Client to Server Messages

### `signup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `user_name` | `string` | The user's display name, **MAY** be changed later |
| `password` | `string` | The user's password |
| `sign_up` | `string` | The invite code with which the user is creating an account, or `"sign_up"` if infinite signup is enabled |
| `email` | `string` | The user's email address |
| `conn_uuid` | `string` | A connection identifier. The client **MUST** generate one when first signing up or connecting on a new client |
| `device` | `v0_shared_device` | A client **MUST** describe itself to the server. There is no requirement for any of it to be true |


Sent by client to create a new account.
The email and password are used to authenticate the user on login.
The sign_up token is checked against valid invites to the server, if it does not match
then the server **MUST** send an error and disconnect. If the server is configured
for infinite signup the string **MUST** be `sign_up`


### `login`

| Key | Type | Values |
| :--- | :--- | :--- |
| `password` | `string` | The password with which this user authenticated |
| `protocol` | `string` | The protocol the client has chosen to speak after successful login. **MUST NOT** be `v0` |
| `email` | `string` |  |
| `conn_uuid` | `string` | A connection identifier, from the client cached session |
| `device` | `v0_shared_device` | A client **MUST** describe itself to the server. There is no requirement for any of it to be true. It **MUST** match the one used at signup or first login for this `ConnUUID` |


Sent by client after the Server sends `connect`
- `protocol` **MUST** be one of the protocols offered in `connect` and **MUST NOT** be `"v0"`.
- If `email` or `password` is invalid, the server **MUST** send `error` and disconnect.
- If `conn_uuid` belongs to another user or does not match the stored `device` tuple first used for this `ConnUUID`,
  the server **MUST** send `login_challenge` (`reason: "retry_new_conn_uuid"`).
- If 2FA is enabled and `conn_uuid` is untrusted or expired, the server **MUST** send
  `login_challenge` (`reason: "two_factor_required"`).
- If another socket is already active for the same `(user_id, conn_uuid, device)`, the server **MUST**
  disconnect the older socket and complete login on the new socket.


### `login_two_factor`

| Key | Type | Values |
| :--- | :--- | :--- |
| `code` | `string` | One-time 2FA verification code for the pending login attempt |


Sent by client to respond to `v0_stc_login_challenge` (`reason: "two_factor_required"`).
- **MUST** only be sent after receiving `login_challenge` with `reason: "two_factor_required"`
  on the same connection; otherwise the server **MUST** send `error` and disconnect.
- If `code` is invalid, the server **MUST** send `error` and disconnect.
- On success, the server **MUST** mark `(conn_uuid, device)` as trusted and switch to the
  requested protocol.


### `v0_cts_packet`

**Type:** `v0_cts_login \| v0_cts_signup \| v0_cts_login_two_factor`


## Shared Objects

### `v0_shared_device`

| Key | Type | Values |
| :--- | :--- | :--- |
| `os` | `string` |  |
| `client` | `string` |  |
| `type` | `v0_shared_device_type` |  |


Device information


### `ConnUUID`

**Type:** `string`

Session identifier for client<->server only
A ConnUUID must not be shown to unrelated users as it is also
the return-without-2fa password. The server should keep track of last
full 2FA login from a ConnUUID that belongs to a 2FA enabled account and
eventually mark it as "needs 2FA to return"


### `v0_shared_login_challenge_reason`

**Type:** `"retry_new_conn_uuid" \| "two_factor_required"`

Reason the server rejected or paused a `v0` login attempt without terminating the socket.


### `v0_shared_device_type`

**Type:** `"mobile" \| "desktop" \| "bot" \| "other"`

While I disagree with using clients as bot users, and would rather server plugins,
if we don't add the provision we'll be left with legitimate looking accounts that are
actually bots. Might as well provide for it


