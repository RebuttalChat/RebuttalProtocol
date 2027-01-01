import type { ConnUUID, v0_shared_device } from "../v0/shared.iface.ts";
export type { ConnUUID, v0_shared_device };

/**
 * A pointer to a message
 */
export interface v1_shared_message_reference {
    room_id: RoomUUID;
    idx: number;
}


/**
 * A message in the making. If the user has invalid permissions for attachments they should be removed by server
 */
export interface v1_shared_message_ephemeral {
    /* The message contents */
    text: string;
    /* A collection of URLs this message links to */
    url: string[];
    /* a list of User UUIDs who are mentioned in this message. **MAY** contain users whos name are not directly listed in the message but the user has chosen to notify specifically */
    tags: UserUUID[];
    /* attachments, as a list of server relative paths. */
    attachment: string[];
    /* other messages this references */
    reply: v1_shared_message_reference[];
}

/**
 * A message in-situ.
 */
export interface v1_shared_message_real {
    ref: v1_shared_message_reference;
    /* The message contents */
    text: string;
    /* A list of URL links */
    url: string[];
    /* The user who sent the message */
    user_id: UserUUID | null;
    /* A list of users who are tagged in this message */
    tags: UserUUID[];
    /* A list of attachments */
    attachment: v1_shared_upload[];
    /* A list of messages this is a reply to */
    reply: v1_shared_message_reference[];
    reacts: v1_shared_reacts;
    type: string | null;
    /* Used for name when user_id is null */
    user_name: string;
    /* Used for avatar when user_id is null */
    img: string;
    /* Unix timestamp (ms) when the message was created. Epoch must omit time/timesince from UI */
    created_at: number;
    /* Unix timestamp (ms) when the message was last edited, or null if never edited */
    edited_at: number | null;
}

/**
 * A message update. contains new contents to replace previous contents with.
 */
export interface v1_shared_message_update {
    ref: v1_shared_message_reference;
    /* If not undefined, the new contents of the message */
    text?: string;
    /* If not undefined, the new list of URLs */
    url?: string[];
    /* If not undefined, the new list of tags */
    tags?: UserUUID[];
    /* If not undefined, the new list of attachments */
    attachment?: string[];
    /* If not undefined, the new list of messages this is a reply to */
    reply?: v1_shared_message_reference[];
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
    type: v1_shared_room_type;
    name: string;
    /* List of Peer connections in this room. */
    peers: PeerUUID[];
    position: number;
    /* Undefined means public room */
    owner?: UserUUID;
    /* List of Users that have permission to be in this room. If owner is Undefined, this is unused */
    members: UserUUID[];
    /* In 'stage' a list of peers who are focused */
    focused: PeerUUID[];
    /* In 'stage' a list of peers who wish to be focused */
    raised: PeerUUID[];
}

/**
 * Describes a trusted/active Connection belonging to the authenticated user.
 */
export interface v1_shared_device_metadata {
    conn_id: ConnUUID;
    trusted_at: number;
    last_seen: number;
    online: boolean;
    is_current: boolean;
    device: v0_shared_device;
}

/**
 * Describes a User
 */
export interface v1_shared_user {
    id: UserUUID;
    /* Which Peer connections are this user */
    peers: PeerUUID[];
    name: string;
    /* This user is currently barred from sending message or media */
    suppress: boolean;
    /* true: online, false: offline */
    status: boolean;
    /* URL to users avatar */
    avatar?: string;
    /* This user is omitted from user list */
    hidden: boolean;
    /* If this user has their 'seen' status visible */
    public_seen: boolean;
}

/**
 * This is used in v1_stc_update_uploads
 * It is also the response body of calls to `/upload` if successful
 */
export interface v1_shared_upload {
    /* Server-relative path to the uploaded asset */
    path: string;
    /* Server-relative path to a generated preview thumbnail, if available (typically for images and videos) */
    thumbnail?: string;
    /* Server-sniffed MIME type of the asset (e.g. "image/webp", "video/mp4", "audio/mpeg") */
    mime_type: string;
    /* Original filename */
    file_name: string;
    /* Owner of the upload */
    user_id: UserUUID;
    /* Unix timestamp (ms) when uploaded */
    uploaded_at: number;
    /* File size in bytes, if tracked */
    size?: number;
    /* Duration of media, in seconds */
    duration?: number;
}

/**
 * Describes a Context Menu item
 */
export interface v1_shared_context_menu {
    label: string;
    /* The permission required to see this item in a context menu and to use it. */
    permission_required: string;
    option: string;
}

/**
 * Describes all the context menu items the server wishes the clients to show
 * Not stripped down to hide items from users without the required permission
 */
export interface v1_shared_context_menu_collection {
    /* Items which can be shown on user-based context menus */
    user: v1_shared_context_menu[];
    /* Items which can be shown on public text-room-based context menus */
    text_room: v1_shared_context_menu[];
    /* Items which can be shown on public voice-room-based context menus */
    voice_room: v1_shared_context_menu[];
    /* Items which can be shown on private text-room-based context menus */
    private_text_room: v1_shared_context_menu[];
    /* Items which can be shown on private voice-room-based context menus */
    private_voice_room: v1_shared_context_menu[];
    /* Items which can be shown on text-message-based context menus */
    message: v1_shared_context_menu[];
}

/* Describes a window that a plugin wishes to present to the user */
export interface v1_shared_custom_window {
    window_id: string;
    title: string;
    width?: number;
    body: v1_shared_ui_node;
    actions?: v1_shared_ui_button[];
}

/* Accepted text styles */
export type v1_shared_ui_text_style = "body" | "heading" | "caption" | "monospace" | "error";

/* Color or style hints for buttons */
export type v1_shared_ui_button_style = "default" | "suggested" | "destructive";

/* Whether to call input changed on every alteration to an element or only on submit */
export type v1_shared_ui_trigger = "change" | "submit";

/* Display/value pairing for one option in a select */
export interface v1_shared_ui_select_option {
    label: string;
    value: string;
}

export interface v1_shared_ui_button {
    id: string;
    label: string;
    style?: v1_shared_ui_button_style;
    close_window?: boolean; /* If the button automatically closes the client window when pressed */
}

/* Vertical list of elements */
export interface v1_shared_ui_vstack {
    type: 'vstack';
    spacing?: number;
    children: v1_shared_ui_node[];
}

/* Horizontal list of elements */
export interface v1_shared_ui_hstack {
    type: 'hstack';
    spacing?: number;
    children: v1_shared_ui_node[];
}

/* Presentation element to assist in describing parts of UI */
export interface v1_shared_ui_section {
    type: 'section';
    title?: string;
    description?: string;
    children: v1_shared_ui_node[];
}

export interface v1_shared_ui_text {
    type: 'text';
    content: string;
    style?: v1_shared_ui_text_style;
}

export interface v1_shared_ui_image {
    type: 'image';
    url: string;
    width?: number;
    height?: number;
}

export interface v1_shared_ui_divider {
    type: 'divider';
}

export interface v1_shared_ui_textinput {
    type: 'textinput';
    id: string;
    label?: string;
    placeholder?: string;
    value?: string;
    multiline?: boolean;
    secret?: boolean;
    trigger?: v1_shared_ui_trigger;
}

export interface v1_shared_ui_numberinput {
    type: 'numberinput';
    id: string;
    label?: string;
    value?: number;
    min?: number;
    max?: number;
    step?: number;
    trigger?: v1_shared_ui_trigger;
}

export interface v1_shared_ui_slider {
    type: 'slider';
    id: string;
    label?: string;
    value: number;
    min: number;
    max: number;
    step?: number;
    show_value?: boolean;
    trigger?: v1_shared_ui_trigger;
}

/* A color picker, either RGB or RGBA  */
export interface v1_shared_ui_color {
    type: 'color';
    id: string;
    label?: string;
    value: string;
    allow_alpha?: boolean;
    trigger?: v1_shared_ui_trigger;
}

/* A toggle button or checkbox */
export interface v1_shared_ui_toggle {
    type: 'toggle';
    id: string;
    label: string;
    description?: string;
    value: boolean;
    trigger?: v1_shared_ui_trigger;
}

/* A dropdown or other select-one-of widget. */
export interface v1_shared_ui_select {
    type: 'select';
    id: string;
    label?: string;
    value?: string;
    options: v1_shared_ui_select_option[];
    trigger?: v1_shared_ui_trigger;
}

/* A select which client populates with known users
 * Client is expected to maintain the contents of this select */
export interface v1_shared_ui_userselect {
    type: 'userselect';
    id: string;
    label?: string;
    value?: UserUUID;
    allow_none?: boolean;
    trigger?: v1_shared_ui_trigger;
}

/* A select which client populates with known rooms
 * Client is expected to maintain the contents of this select */
export interface v1_shared_ui_roomselect {
    type: 'roomselect';
    id: string;
    label?: string;
    value?: RoomUUID;
    room_type?: v1_shared_room_filter;
    allow_none?: boolean;
    trigger?: v1_shared_ui_trigger;
}

export interface v1_shared_ui_button_node {
    type: 'button';
    id: string;
    label: string;
    style?: v1_shared_ui_button_style;
    close_window?: boolean;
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

export interface v1_shared_reacts {
    [key: UserUUID]: string;
}

/* The manner in which media is routed */
export type v1_shared_routing = "sfu" | "p2p";

/* Room types:
  - `text` is a text-message based room, using `v1_cts_get_messages` and `v1_stc_update_text` and similar
  - `voice` is a group voice-and-video chat using `v1_stc_voice_session_started`, `v1_cts_join_room` and similar
  - `stage` is a text-and-media chat room which supports both messaging and streaming
  - `announcement` is a text room where only permitted users may post toplevel messages and other users may react/reply
  */
export type v1_shared_room_type = "voice" | "text" | "stage" | "announcement";
/* Used in UI room drop down */
export type v1_shared_room_filter = "voice" | "text" | "stage" | "announcement" | "any";

/* Contexts to which context menu items can be affixed */
export type v1_shared_context_type =
    "user" |
    "voice_room" |
    "text_room" |
    "private_voice_room" |
    "private_text_room" |
    "stage_room" |
    "announcement_room" |
    "message";

export interface v1_shared_server_config {
    /* Fallback avatar style/URL when user has no custom avatar */
    gravatar_fallback: string | null;
    /* Group name assigned to open signups, or `null` if invite-only */
    infinite_signup: string | null;
    /* Publicly reachable hostname for external links/webhooks */
    external_domain: string | null;
    /* Publicly reachable port for external links/webhooks */
    external_port: number | null;
    /* List of plugin names enabled in config (takes effect after restart) */
    plugins: string[];
    /* Active storage backend identifier (takes effect after restart; no migration) */
    storage: string;
    /* Optional list of discoverable plugins on the server */
    available_plugins?: string[];
    /* Optional list of supported storage backends */
    available_storage?: string[];
    /* True when pending `plugins` or `storage` changes require a server restart */
    restart_required: boolean;
}

export type UserUUID = string;
export type RoomUUID = string;
export type PeerUUID = string;
