/**
 * **MUST** be sent by the server directly after a client connects.
 * The icon URL **SHOULD** be a full URL, **SHOULD** use the same domain and port as the server
 * and clients **SHOULD** refuse to look it up if the domain and port are incorrect, or if it cannot
 * handle the file type. The list of protocols **MUST** contain at least one protocol to switch to
 * and **MUST NOT** contain v0.
 */
export interface v0_stc_connect_packet {
    type: "connect",
    message: string, // MOTD to show the user before login
    icon: string,
    protocols: string[],
}

/**
 * Sent by the server whenever it has received an invalid or malformed packet,
 * when it encounters an unknown error which this connection cannot recover from or
 * when it encounters an unknown error which will cause it to exit or restart.
 *
 * This packet **MUST** be followed by a disconnect of whichever clients it is sent to by the
 * server.
 */
export interface v0_stc_error {
    type: "error",
    message: string
}

/**
 * Sent by the server when the client **MUST** log the user out and return them to the login screen.
 * In this case the client **SHOULD NOT** automatically log the user in again with saved credentials.
 */
export interface v0_stc_refresh_now {
    type: "refreshNow"
}

export type v0_stc_packet = v0_stc_connect_packet | v0_stc_error | v0_stc_refresh_now;
