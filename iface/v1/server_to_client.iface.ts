import {
    type v1_shared_context_menu_collection,
    type RoomUUID,
    type UserUUID,
    type v1_shared_groups_list,
    type v1_shared_message_real,
    type v1_shared_room,
    type v1_shared_user,
    type v1_shared_custom_window
} from "./shared.iface.ts";

/**
 * **MUST** be sent after successful login and switch to v1. Contains all custom context menu options supplied 
 * by server plugins
 */
export interface v1_stc_welcome {
    type: "welcome",
    contextmenus: v1_shared_context_menu_collection,
}

/**
 * **MUST** be send after a login attempt.
 */
export interface v1_stc_login {
    type: "login",
    userid: UserUUID,
    success: boolean,
}

/**
 * Sent by server to all connected v1 clients. **MUST** be remade and resent every time the user list changes
 */
export interface v1_stc_update_users {
    type: "updateUsers",
    userList: v1_shared_user[],
}

/**
 * Sent by server to all connected v1 clients. **MUST** be remade and resent every time the room list changes
 */
export interface v1_stc_update_rooms {
    type: "updateRooms",
    roomList: v1_shared_room[],
}

/**
 * Sent by server to all connected v1 clients. **MUST** be sent whenever a user sends a cts `chatdev` packet to server. The server *MUST* cache the last state of chatdev sent by each v1 user and send to all newly connecting users after protocol switch to v1
 */
export interface v1_stc_chatdev {
    type: "chatdev",
    userid: UserUUID,
    video: boolean,
    audio: boolean,
}

/**
 * Sent by server to all connected v1 clients. **MUST** be sent whenever a user joins a voice room.
 */
export interface v1_stc_join_room {
    type: "joinRoom",
    userid: UserUUID,
    roomid: RoomUUID,
}

/**
 * Sent by server to all connected v1 clients. **MUST** be sent whenever a text message contents have changed.
 */
export interface v1_stc_update_text {
    type: "updateText",
    roomid: RoomUUID,
    segment: number,
    messages: v1_shared_message_real[],
}

/**
 * Sent by server to all connected v1 clients. **MUST** be sent whenever a user leaves a voice room.
 */
export interface v1_stc_leave_room {
    type: "leaveRoom",
    userid: UserUUID,
    roomid: RoomUUID,
}

/**
 * Sent by server to the user `touserid`. This **MUST** only originate from a `video` packet from a client.
 */
export interface v1_stc_video {
    type: "video",
    payload: unknown,
    touserid: UserUUID,
    fromuserid: UserUUID,
}

/**
 * Sent by server to the user whenever something has changed their permissions.
 */
export interface v1_stc_update_perms {
    type: "updatePerms"
    perms: string[],
}

/**
 * Sent by server to all connected v1 clients whenever the list of groups is changed.
 */
export interface v1_stc_update_groups {
    type: "updateGroups",
    groups: v1_shared_groups_list,
}

/**
 * Sent by server as a successful reply to client generating an `invite`. 
 */
export interface v1_stc_invite {
    type: "invite",
    /* A string which can be used in `signUp` to create a new account */
    invite_code: string
}

/**
 * Inform client of a new message sent to a text room
 */
export interface v1_stc_send_message {
    type: "sendMessage",
    roomid: RoomUUID,
    message: v1_shared_message_real,
}

/**
 * Sent by server in response to a successful `servermute` from a client. Sent to all connected v1 clients.
 */
export interface v1_stc_server_mute {
    type: "servermute",
    userid: UserUUID,
    message: boolean,
}

/**
 * Sent by server in response to a successful `talking` from a client. Sent to all connected v1 clients.
 */
export interface v1_stc_talking {
    userid: UserUUID,
    type: "talking",
    talking: boolean,
}
/**
 * Sent by server in response to a successful `golive` from a client. Sent to all connected v1 clients.
 */
export interface v1_stc_go_live {
    type: "golive",
    livestate: boolean,
    livelabel: string,
    userid: UserUUID,
    roomid: RoomUUID,
}
/**
 * Sent by server in response to a `letmesee` from a client. Sent only to `touserid` 
 */
export interface v1_stc_let_me_see {
    type: "letmesee",
    touserid: UserUUID,
    fromuserid: UserUUID,
    message: boolean,
}

/**
 * Produced by server plugins which supply extra configuration or information windows. The format is not yet fully agreed, so the client **MAY** ignore this for now.
 */
export interface v1_stc_present_custom_window {
    type: 'presentcustomwindow';
    window: v1_shared_custom_window;
}
/**
 * Close a plugin-provided window
 */
export interface v1_stc_close_custom_window {
    type: 'closecustomwindow';
    windowid: string;
}
/**
 * Sent to all connected v1 clients when a connection belong to a user is disconnected.
 * 
 * This **MAY** be sent while the user is still connected on another connection.
 */
export interface v1_stc_disconnect {
    type: "disconnect",
    userid: UserUUID,
}
export type v1_stc_packet =
    v1_stc_welcome |
    v1_stc_login |
    v1_stc_update_rooms |
    v1_stc_update_users |
    v1_stc_chatdev |
    v1_stc_join_room |
    v1_stc_update_text |
    v1_stc_leave_room |
    v1_stc_video |
    v1_stc_update_perms |
    v1_stc_update_groups |
    v1_stc_invite |
    v1_stc_send_message |
    v1_stc_server_mute |
    v1_stc_talking |
    v1_stc_go_live |
    v1_stc_let_me_see |
    v1_stc_present_custom_window |
    v1_stc_close_custom_window |
    v1_stc_disconnect;

