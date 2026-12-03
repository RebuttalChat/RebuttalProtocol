import {
    type RoomUUID, type UserUUID,
    type v1_shared_context_type, type v1_shared_group_change,
    type v1_shared_message_ephemeral, type v1_shared_message_update
} from "./shared.iface.ts";

/**
 * Instruct the server to create a new invite code. The invite code will be used to 
 * generate a user assigned to the group from `groupName`. If the current user does not
 * have permission to create an invite or has insufficient permission to create an invite
 * of that group then an `error` is returned to the client.
 */
export interface v1_cts_invite {
    type: "invite",
    groupName: string
}

/**
 * Get a segment of text messages. If segment is undefined the most recent segment **MUST** be returned.
 */
export interface v1_cts_get_messages {
    type: "getmessages",
    segment: number | null | undefined,
    roomid: RoomUUID
}

/**
 * Send a new message to a text room. If no file attachment is sent both rawfile
 * and filename **MUST** be null. If an attachment is sent, filename **MUST** be the name of the file,
 * and the server **MUST** accept any string and take any steps to clean or strip invalid names for
 * its own security. It **MAY** name the file anything else it desires for its own safety.
 */
export interface v1_cts_message {
    type: "message",
    filename: string | null,
    /* The file contents, in base64. The server **MUST** discard file uploads that are incorrectly formatted */
    rawfile: string | null,
    /* The room this message is to be sent to */
    roomid: RoomUUID,
    message: v1_shared_message_ephemeral,
}

/**
 * Request to join a voice-chat room
 */
export interface v1_cts_join_room {
    type: "joinroom",
    roomid: RoomUUID
}

/**
 * Request to leave a voice-chat room
 */
export interface v1_cts_leave_room {
    type: "leaveroom",
}

/**
 * Send a WebRTC payload via server directly to another user
 */
export interface v1_cts_video {
    type: "video",
    touserid: UserUUID,
    payload: unknown,
}

/**
 * Alert the server that you also have a live-stream/screen-share
 */
export interface v1_cts_go_live {
    type: "golive",
    /* true if you are now streaming content other than webcam/mic */
    livestate: boolean,
    /* A short description of the contents of the stream, usually window title from screen share, but **MAY** be arbitrarily chosen by user or client */
    livelabel: string,
}

/**
 * Request to view a users live-stream/screen-share
 */
export interface v1_cts_let_me_see {
    type: "letmesee",
    touserid: UserUUID,
    message: boolean,
}

/**
 * Request to create a new room.
 */
export interface v1_cts_create_room {
    type: "createroom",
    roomType: "voice" | "text",
    roomName: string,
    position: number,
}

/**
 * Request to create a new user. Alternative to signup for administrators
 */
export interface v1_cts_create_user {
    type: "createuser",
    userName: string,
    groupName: string,
    email: string,
}

/**
 * Request to change a room name
 */
export interface v1_cts_update_room {
    type: "updateroom",
    roomid: RoomUUID,
    roomName: string,
}

/** Request to change a user name */
export interface v1_cts_update_user {
    type: "updateuser",
    userid: UserUUID,
    userName: string,
}

/**
 * Request to delete a room
 */
export interface v1_cts_remove_room {
    type: "removeroom",
    roomid: RoomUUID,
}

/**
 * Request to delete a user
 */
export interface v1_cts_remove_user {
    type: "removeuser",
    /* if true, all messages and file uploads from this user must also be deleted. */
    withvengence: boolean,
    touserid: UserUUID
}

/**
 * Request to change contents of a message
 */
export interface v1_cts_update_message {
    type: "updatemessage",
    message: v1_shared_message_update,
}

/**
 * Request to remove a message. The server **MAY** choose to instead update the message
 * to have a "deleted" or similar message.
 */
export interface v1_cts_remove_message {
    type: "removemessage",
    roomid: RoomUUID,
    messageid: number,
}

/**
 * Request to create a new group
 */
export interface v1_cts_create_group {
    type: "creategroup",
    groupName: string,
}

/**
 * Request to make permission changes to a group
 */
export interface v1_cts_update_group {
    type: "updategroup",
    groupName: string,
    changes: v1_shared_group_change[],
}

/**
 * Request to remove a group
 */
export interface v1_cts_remove_group {
    type: "removegroup",
    groupName: string,
}

/**
 * Request to set a user to belong to a group
 */
export interface v1_cts_set_user_group {
    type: "setusergroup",
    userid: UserUUID,
    groupName: string,
}

/**
 * Inform the server about the state of devices
 */
export interface v1_cts_chat_device {
    type: "chatdev",
    /* true if the user has video capabilities and has not chosen to disable them */
    video: boolean,
    /* true if the user has audio capabilities and has not chosen to disable them */
    audio: boolean,
}

/**
 * Request the server to mute the user.
 */
export interface v1_cts_server_mute {
    type: "servermute",
    userid: UserUUID,
    /* true if the server has muted the user. Clients **SHOULD NOT** play any audio streams from muted users */
    suppress: boolean,
}

/**
 * Inform the server that the user is actively talking. The server **MUST** pass this on to connected clients with `talking` packet
 * 
 * The client **SHOULD** analyse the audio stream from the user to ascertain if they are talking to set and unset this. If the client or user has
 * chosen a "push to talk" approach, this **SHOULD** be set and unset by pressing and releasing the talk button. Clients **MUST** silence their own audio stream
 * if the user is not considered to be talking, and **MUST NOT** transmit background noise from microphones when the user is not talking.
 */
export interface v1_cts_talking {
    type: "talking",
    talking: boolean,
}

/**
 * Inform the server that a context option has been activated.
 */
export interface v1_cts_context_option {
    type: "contextoption",
    context: v1_shared_context_type,
    option: string,
    value: string,
}

/**
 * Inform the server a window input has been changed. This is specifically ONLY for inputs sent to clients via `presentcustomwindow`
 */
export interface v1_cts_window_input {
    type: 'windowinput';
    windowid: string;
    inputid: string;
    value: string;
    allinputs: { [key: string]: string };
}


export type v1_cts_packet = v1_cts_invite |
    v1_cts_get_messages |
    v1_cts_message |
    v1_cts_join_room |
    v1_cts_leave_room |
    v1_cts_video |
    v1_cts_go_live |
    v1_cts_let_me_see |
    v1_cts_create_room |
    v1_cts_create_user |
    v1_cts_update_room |
    v1_cts_update_user |
    v1_cts_remove_room |
    v1_cts_remove_user |
    v1_cts_update_message |
    v1_cts_remove_message |
    v1_cts_create_group |
    v1_cts_update_group |
    v1_cts_remove_group |
    v1_cts_set_user_group |
    v1_cts_chat_device |
    v1_cts_server_mute |
    v1_cts_talking |
    v1_cts_context_option |
    v1_cts_window_input;
