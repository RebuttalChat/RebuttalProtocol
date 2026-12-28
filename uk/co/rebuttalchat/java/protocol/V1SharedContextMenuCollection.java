package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedContextMenuCollection(java.util.@NonNull List<@NonNull V1SharedContextMenu> user, java.util.@NonNull List<@NonNull V1SharedContextMenu> room, java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> message) {
    public V1SharedContextMenuCollection {
        java.util.Objects.requireNonNull(user, "user");
        java.util.Objects.requireNonNull(room, "room");
        java.util.Objects.requireNonNull(textRoom, "text_room");
        java.util.Objects.requireNonNull(voiceRoom, "voice_room");
        java.util.Objects.requireNonNull(message, "message");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(user, "user"); obj.put("user", ProtocolJson.toJsonArray(user, item -> item.toJson()));
            java.util.Objects.requireNonNull(room, "room"); obj.put("room", ProtocolJson.toJsonArray(room, item -> item.toJson()));
            java.util.Objects.requireNonNull(textRoom, "text_room"); obj.put("text_room", ProtocolJson.toJsonArray(textRoom, item -> item.toJson()));
            java.util.Objects.requireNonNull(voiceRoom, "voice_room"); obj.put("voice_room", ProtocolJson.toJsonArray(voiceRoom, item -> item.toJson()));
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", ProtocolJson.toJsonArray(message, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedContextMenuCollection fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user");
        if (obj.isNull("user")) throw new ProtocolException("Unexpected null: user");
        java.util.List<@NonNull V1SharedContextMenu> user = ProtocolJson.requireList(obj, "user", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "room");
        if (obj.isNull("room")) throw new ProtocolException("Unexpected null: room");
        java.util.List<@NonNull V1SharedContextMenu> room = ProtocolJson.requireList(obj, "room", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "text_room");
        if (obj.isNull("text_room")) throw new ProtocolException("Unexpected null: text_room");
        java.util.List<@NonNull V1SharedContextMenu> textRoom = ProtocolJson.requireList(obj, "text_room", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "voice_room");
        if (obj.isNull("voice_room")) throw new ProtocolException("Unexpected null: voice_room");
        java.util.List<@NonNull V1SharedContextMenu> voiceRoom = ProtocolJson.requireList(obj, "voice_room", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        java.util.List<@NonNull V1SharedContextMenu> message = ProtocolJson.requireList(obj, "message", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedContextMenuCollection(user, room, textRoom, voiceRoom, message);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull V1SharedContextMenu> user, java.util.@NonNull List<@NonNull V1SharedContextMenu> room, java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> message) { return new Builder(user, room, textRoom, voiceRoom, message); }
    public static final class Builder {
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> user;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> room;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> message;
        private Builder(java.util.@NonNull List<@NonNull V1SharedContextMenu> user, java.util.@NonNull List<@NonNull V1SharedContextMenu> room, java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> message) {
            this.user = java.util.Objects.requireNonNull(user, "user");
            this.room = java.util.Objects.requireNonNull(room, "room");
            this.textRoom = java.util.Objects.requireNonNull(textRoom, "text_room");
            this.voiceRoom = java.util.Objects.requireNonNull(voiceRoom, "voice_room");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1SharedContextMenuCollection build() { return new V1SharedContextMenuCollection(user, room, textRoom, voiceRoom, message); }
    }
}