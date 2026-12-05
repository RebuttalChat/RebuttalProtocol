/**
 * A message in the making. Does not contain room or idx because it doesn't exist
 * in the server yet.
 */
export interface v1_shared_message_ephemeral {
    /* An optional link to supply. Clients **MAY** ignore this, or **MAY** show a page preview, thumbnail or other indication of where it leads */
    url: string | null;
    /* The message contents */
    text: string,
    /* a list of User UUIDs who are mentioned in this message. **MAY** contain users whos name are not directly listed in the message but the user has chosen to notify specifically */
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

/* Describes a window that a plugin wishes to present to the user */
export interface v1_shared_custom_window {
    windowid: string,
    title: string,
    width?: number,
    body: v1_shared_ui_node,
    actions?: v1_shared_ui_button[]
}

/* Accepted text styles */
export type v1_shared_ui_text_style = "body" | "heading" | "caption" | "monospace" | "error";

/* Color or style hints for buttons */
export type v1_shared_ui_button_style = "default" | "suggested" | "destructive";

/* Whether to call input changed on every alteration to an element or only on submit */
export type v1_shared_ui_trigger = "change" | "submit";

/* Display/value pairing for one option in a select */
export interface v1_shared_ui_select_option {
    label: string,
    value: string,
}

export interface v1_shared_ui_button {
    id: string,
    label: string,
    style?: v1_shared_ui_button_style,
    closeWindow?: boolean, /* If the button automatically closes the client window when pressed */
}

/* Vertical list of elements */
export interface v1_shared_ui_vstack {
    type: 'vstack',
    spacing?: number,
    children: v1_shared_ui_node[]
}

/* Horizontal list of elements */
export interface v1_shared_ui_hstack {
    type: 'hstack',
    spacing?: number,
    children: v1_shared_ui_node[]
}

/* Presentation element to assist in describing parts of UI */
export interface v1_shared_ui_section {
    type: 'section',
    title?: string,
    description?: string,
    children: v1_shared_ui_node[]
}

export interface v1_shared_ui_text {
    type: 'text',
    content: string,
    style?: v1_shared_ui_text_style
}

export interface v1_shared_ui_image {
    type: 'image',
    url: string,
    width?: number,
    height?: number
}

export interface v1_shared_ui_divider {
    type: 'divider',
}

export interface v1_shared_ui_textinput {
    type: 'textinput',
    id: string,
    label?: string,
    placeholder?: string,
    value?: string,
    multiline?: boolean,
    secret?: boolean,
    trigger?: v1_shared_ui_trigger,
}

export interface v1_shared_ui_numberinput {
    type: 'numberinput',
    id: string,
    label?: string,
    value?: number,
    min?: number,
    max?: number,
    step?: number,
    trigger?: v1_shared_ui_trigger,
}

export interface v1_shared_ui_slider {
    type: 'slider',
    id: string,
    label?: string,
    value: number,
    min: number,
    max: number,
    step?: number,
    showValue?: boolean,
    trigger?: v1_shared_ui_trigger,
}

/* A color picker, either RGB or RGBA  */
export interface v1_shared_ui_color {
    type: 'color',
    id: string,
    label?: string,
    value: string,
    allowAlpha?: boolean,
    trigger?: v1_shared_ui_trigger,
}

/* A toggle button or checkbox */
export interface v1_shared_ui_toggle {
    type: 'toggle',
    id: string,
    label: string,
    description?: string,
    value: boolean,
    trigger?: v1_shared_ui_trigger,
}

/* A dropdown or other select-one-of widget. */
export interface v1_shared_ui_select {
    type: 'select',
    id: string,
    label?: string,
    value?: string,
    options: v1_shared_ui_select_option[],
    trigger?: v1_shared_ui_trigger,
}

/* A select which client populates with known users
 * Client is expected to maintain the contents of this select */
export interface v1_shared_ui_userselect {
    type: 'userselect',
    id: string,
    label?: string,
    value?: UserUUID,
    allowNone?: boolean,
    trigger?: v1_shared_ui_trigger,
}

/* A select which client populates with known rooms
 * Client is expected to maintain the contents of this select */
export interface v1_shared_ui_roomselect {
    type: 'roomselect',
    id: string,
    label?: string,
    value?: RoomUUID,
    roomType?: 'text' | 'voice' | 'any',
    allowNone?: boolean,
    trigger?: v1_shared_ui_trigger,
}

export interface v1_shared_ui_button_node {
    type: 'button',
    id: string,
    label: string,
    style?: v1_shared_ui_button_style,
    closeWindow?: boolean,
}
/* All the elements that can be children UI elements */
export type v1_shared_ui_node =
    | v1_shared_ui_section
    | v1_shared_ui_hstack
    | v1_shared_ui_vstack
    | v1_shared_ui_text
    | v1_shared_ui_image
    | v1_shared_ui_divider
    | v1_shared_ui_textinput
    | v1_shared_ui_numberinput
    | v1_shared_ui_slider
    | v1_shared_ui_color
    | v1_shared_ui_toggle
    | v1_shared_ui_select
    | v1_shared_ui_userselect
    | v1_shared_ui_roomselect
    | v1_shared_ui_button_node;


/* Key is group name, internal list is collection of permissions allowed to that group */
export interface v1_shared_groups_list {
    [key: string]: string[];
}

/* Contexts to which context menu items can be affixed */
export type v1_shared_context_type = "user" | "room" | "voiceroom" | "textroom" | "message";

export type UserUUID = string;
export type RoomUUID = string;
export type ConnUUID = string;
