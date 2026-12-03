# Rebuttal Protocol v0

## Server to Client Messages

### `connect`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `string` |  |
| `icon` | `string` |  |
| `protocols` | `string[]` |  |


**MUST** be sent by the server directly after a client connects.
The icon URL **SHOULD** be a full URL, **SHOULD** use the same domain and port as the server
and clients **SHOULD** refuse to look it up if the domain and port are incorrect, or if it cannot
handle the file type. The list of protocols **MUST** contain at least one protocol to switch to
and **MUST NOT** contain v0.


### `error`

| Key | Type | Values |
| :--- | :--- | :--- |
| `message` | `string` |  |


Sent by the server whenever it has received an invalid or malformed packet,
when it encounters an unknown error which this connection cannot recover from or
when it encounters an unknown error which will cause it to exit or restart.

This packet **MUST** be followed by a disconnect of whichever clients it is sent to by the
server.


### `refreshNow`

Sent by the server when the client **MUST** log the user out and return them to the login screen.
In this case the client **SHOULD NOT** automatically log the user in again with saved credentials.


### `v0_stc_packet`

**Type:** `v0_stc_connect_packet \| v0_stc_error \| v0_stc_refresh_now`


## Client to Server Messages

### `signup`

| Key | Type | Values |
| :--- | :--- | :--- |
| `userName` | `string` | The users display name, **MAY** be changed later |
| `password` | `string` | The users password |
| `signUp` | `string` |  |
| `email` | `string` | The users email address |


Sent by client to create a new account.
The email and password are used to authenticate the user on login.
The signUp token is checked against valid invites to the server, if it does not match
then the server **MUST** send an error and disconnect. If the server is configured
for infinite signup the string **MUST** be `signup`


### `login`

| Key | Type | Values |
| :--- | :--- | :--- |
| `password` | `string` |  |
| `protocol` | `string` | The protocol the client has chosen to use after this message |
| `email` | `string` |  |


Sent by client after the Server sends `connect`
The protocol **MUST** be one of the protocols offered by the server in `connect`
The server **MUST** check credentials and send an `error` in the case they are invalid


### `v0_cts_packet`

**Type:** `v0_cts_login \| v0_cts_signup`


