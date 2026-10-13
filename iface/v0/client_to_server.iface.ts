/**
 * Sent by client to create a new account.
 * The email and password are used to authenticate the user on login.
 * The signUp token is checked against valid invites to the server, if it does not match
 * then the server **MUST** send an error and disconnect. If the server is configured
 * for infinite signup the string **MUST** be `signup`
 */
export interface v0_cts_signup {
    type: "signup",
    /* The users display name, **MAY** be changed later */
    userName: string,
    /* The users password */
    password: string,
    signUp: string,
    /* The users email address */
    email: string
}

/**
 * Sent by client after the Server sends `connect`
 * The protocol **MUST** be one of the protocols offered by the server in `connect`
 * The server **MUST** check credentials and send an `error` in the case they are invalid
 */
export interface v0_cts_login {
    type: "login",
    password: string,
    /* The protocol the client has chosen to use after this message */
    protocol: string,
    email: string,
}
export type v0_cts_packet = v0_cts_login | v0_cts_signup;
