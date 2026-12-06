import { type v0_shared_device, type ConnUUID } from "./shared.iface.ts";

/**
 * Sent by client to create a new account.
 * The email and password are used to authenticate the user on login.
 * The sign_up token is checked against valid invites to the server, if it does not match
 * then the server **MUST** send an error and disconnect. If the server is configured
 * for infinite signup the string **MUST** be `sign_up`
 */
export interface v0_cts_signup {
    type: "signup";
    /* The user's display name, **MAY** be changed later */
    user_name: string;
    /* The user's password */
    password: string;
    /* The invite code with which the user is creating an account, or `"sign_up"` if infinite signup is enabled */
    sign_up: string;
    /* The user's email address */
    email: string;
    /* A connection identifier. The client **MUST** generate one when first signing up or connecting on a new client */
    conn_uuid: ConnUUID;
    /* A client **MUST** describe itself to the server. There is no requirement for any of it to be true */
    device: v0_shared_device;
}

/**
 * Sent by client after the Server sends `connect`
 * - `protocol` **MUST** be one of the protocols offered in `connect` and **MUST NOT** be `"v0"`.
 * - If `email` or `password` is invalid, the server **MUST** send `error` and disconnect.
 * - If `conn_uuid` belongs to another user or does not match the stored `device` tuple first used for this `ConnUUID`,
 *   the server **MUST** send `login_challenge` (`reason: "retry_new_conn_uuid"`).
 * - If 2FA is enabled and `conn_uuid` is untrusted or expired, the server **MUST** send
 *   `login_challenge` (`reason: "two_factor_required"`).
 * - If another socket is already active for the same `(user_id, conn_uuid, device)`, the server **MUST**
 *   disconnect the older socket and complete login on the new socket.
 */
export interface v0_cts_login {
    type: "login";
    /* The password with which this user authenticated */
    password: string;
    /* The protocol the client has chosen to speak after successful login. **MUST NOT** be `v0` */
    protocol: string;
    email: string;
    /* A connection identifier, from the client cached session */
    conn_uuid: ConnUUID;
    /* A client **MUST** describe itself to the server. There is no requirement for any of it to be true. It **MUST** match the one used at signup or first login for this `ConnUUID` */
    device: v0_shared_device;
}

/**
 * Sent by client to respond to `v0_stc_login_challenge` (`reason: "two_factor_required"`).
 * - **MUST** only be sent after receiving `login_challenge` with `reason: "two_factor_required"`
 *   on the same connection; otherwise the server **MUST** send `error` and disconnect.
 * - If `code` is invalid, the server **MUST** send `error` and disconnect.
 * - On success, the server **MUST** mark `(conn_uuid, device)` as trusted and switch to the
 *   requested protocol.
 */
export interface v0_cts_login_two_factor {
    type: "login_two_factor";
    /* One-time 2FA verification code for the pending login attempt */
    code: string;
}

export type v0_cts_packet = v0_cts_login | v0_cts_signup | v0_cts_login_two_factor;
