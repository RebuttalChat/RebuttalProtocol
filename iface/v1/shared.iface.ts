/**
 * A message in the making. Does not contain room or idx because it doesn't exist
 * in the server yet.
 */
export interface v1_shared_message_ephemeral {
    /* An optional link to supply. Clients **MAY** ignore this, or **MAY** show a page preview, thumbnail or other indication of where it leads */
    url: string | null;
    /* The message contents */
    text: string,
    /* a list of User UUIDs who are mentioend in this message. **MAY** contain users whos name are not directly listed in the message but the user has chosen to notify specifically */
    tags: UserUUID[],
}

/**
 * A message in-situ.
 */
export interface v1_shared_message_real {
    roomid: RoomUUID;
    idx: number | null;
    text: string;
    img: string | null;
    url: string | null;
    height: number | null;
    width: number | null;
    userid: UserUUID | null;
    tags: string[];
    type: string | null;
    username: string;
}

/**
 * A message update. contains new contents to replace previous contents with.
 */
export interface v1_shared_message_update {
    roomid: RoomUUID,
    idx: number,
    text?: string,
    img?: string,
    url?: string,
    width?: number,
    height?: number,
    userid?: UserUUID,
    tags?: string[],
    type?: string,
    username?: string,
}

/**
 * Describes what permission changes are being made to a group
 */
export interface v1_shared_group_change {
    add?: string;
    remove?: string;
}

/**
 * Describes a Room
 */
export interface v1_shared_room {
    id: RoomUUID;
    type: string;
    name: string;
    userlist: v1_shared_user[];
    position: number;
}

/**
 * Describes a User
 */
export interface v1_shared_user {
    id: UserUUID;
    currentRoom: RoomUUID | null;
    livestate: boolean;
    livelabel: string;
    name: string;
    talking: boolean;
    suppress: boolean;
    status: boolean;
    avatar: string | undefined;
    hidden: boolean;
}

/**
 * Describes a Context Menu item
 */
export interface v1_shared_context_menu {
    label: string;
    /* The permission required to see this item in a context menu and to use it. */
    permissionRequired: string;
    option: string;
}

/**
 * Describes all the context menu items the server wishes the clients to show
 * Not stripped down to hide items from users without the required permission
 */
export interface v1_shared_context_menu_collection {
    /* Items which can be shown on user-based context menus */
    user: v1_shared_context_menu[];
    /* Items which can be shown on room-based context menus */
    room: v1_shared_context_menu[];
    /* Items which can be shown on text-room-based context menus */
    textroom: v1_shared_context_menu[];
    /* Items which can be shown on voice-room-based context menus */
    voiceroom: v1_shared_context_menu[];
    /* Items which can be shown on text-message-based context menus */
    message: v1_shared_context_menu[];
}


/* Key is group name, internal list is collection of permissions allowed to that group */
export interface v1_shared_groups_list {
    [key: string]: string[];
}

export type v1_shared_context_type = "user" | "room" | "voiceroom" | "textroom" | "message" | "livestream";

export type UserUUID = string;
export type RoomUUID = string;
export type ConnUUID = string;
