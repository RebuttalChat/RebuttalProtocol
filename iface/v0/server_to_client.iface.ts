import { type v0_shared_login_challenge_reason } from "./shared.iface.ts";

/**
 * **MUST** be sent by the server directly after a client connects.
 * The icon URL **SHOULD** be a full URL, **SHOULD** use the same domain and port as the server
 * and clients **SHOULD** refuse to look it up if the domain and port are incorrect, or if it cannot
 * handle the file type. The list of protocols **MUST** contain at least one protocol to switch to
 * and **MUST NOT** contain v0.
 */
export interface v0_stc_connect_packet {
    type: "connect";
    /* Server display name */
    name: string;
    /* MOTD to show the user before login */
    message: string;
    /* Icon URL (SHOULD match server domain and port) */
    icon: string;
    /* Protocol versions offered by the server (MUST NOT contain `v0`) */
    protocols: string[];
}

/**
 * Authentication challenge sent during v0 handshake without closing the socket:
 * - `"retry_new_conn_uuid"`: The supplied `conn_uuid` is already bound to another user or to a
 *   different `device` (`client`, `os`, `type`) tuple. The client **MUST** generate a fresh
 *   `ConnUUID`, persist it, and resend `login` (or `signup`).
 * - `"two_factor_required"`: Credentials (`email` and `password`) are valid and the account has
 *   2FA enabled, but this device is not yet trusted. To continue login, the client **SHOULD**
 *   prompt the user for a 2FA code and reply with `login_two_factor`.
 */
export interface v0_stc_login_challenge {
    type: "login_challenge";
    reason: v0_shared_login_challenge_reason;
    message?: string;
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
    type: "error";
    message: string;
}

/**
 * Sent by the server when the client **MUST** log the user out and return them to the login screen.
 * In this case the client **SHOULD NOT** automatically log the user in again with saved credentials.
 */
export interface v0_stc_refresh_now {
    type: "refresh_now";
}

export type v0_stc_packet =
    | v0_stc_connect_packet
    | v0_stc_login_challenge
    | v0_stc_error
    | v0_stc_refresh_now;
