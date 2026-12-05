/**
 * Session identifier for client<->server only
 * A ConnUUID must not be shown to unrelated users as it is also
 * the return-without-2FA password. The server should keep track of last
 * full 2FA login from a ConnUUID that belongs to a 2FA enabled account and
 * eventually mark it as "needs 2FA to return"
 */
export type ConnUUID = string;

/**
 * Reason the server rejected or paused a `v0` login attempt without terminating the socket.
 */
export type v0_shared_login_challenge_reason =
    | "retry_new_conn_uuid"
    | "two_factor_required";


/**
 * Device information
 */
export interface v0_shared_device {
    os: string;
    client: string;
    type: v0_shared_device_type;
}

/*
 * While I disagree with using clients as bot users, and would rather server plugins,
 * if we don't add the provision we'll be left with legitimate looking accounts that are
 * actually bots. Might as well provide for it */
export type v0_shared_device_type = "mobile" | "desktop" | "bot" | "other";
