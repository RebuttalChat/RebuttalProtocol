package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedContextMenuCollection(java.util.@NonNull List<@NonNull V1SharedContextMenu> user, java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> privateTextRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> privateVoiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> message) {
    public V1SharedContextMenuCollection {
        java.util.Objects.requireNonNull(user, "user");
        java.util.Objects.requireNonNull(textRoom, "text_room");
        java.util.Objects.requireNonNull(voiceRoom, "voice_room");
        java.util.Objects.requireNonNull(privateTextRoom, "private_text_room");
        java.util.Objects.requireNonNull(privateVoiceRoom, "private_voice_room");
        java.util.Objects.requireNonNull(message, "message");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(user, "user"); obj.put("user", ProtocolJson.toJsonArray(user, item -> item.toJson()));
            java.util.Objects.requireNonNull(textRoom, "text_room"); obj.put("text_room", ProtocolJson.toJsonArray(textRoom, item -> item.toJson()));
            java.util.Objects.requireNonNull(voiceRoom, "voice_room"); obj.put("voice_room", ProtocolJson.toJsonArray(voiceRoom, item -> item.toJson()));
            java.util.Objects.requireNonNull(privateTextRoom, "private_text_room"); obj.put("private_text_room", ProtocolJson.toJsonArray(privateTextRoom, item -> item.toJson()));
            java.util.Objects.requireNonNull(privateVoiceRoom, "private_voice_room"); obj.put("private_voice_room", ProtocolJson.toJsonArray(privateVoiceRoom, item -> item.toJson()));
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", ProtocolJson.toJsonArray(message, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedContextMenuCollection fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user");
        if (obj.isNull("user")) throw new ProtocolException("Unexpected null: user");
        java.util.List<@NonNull V1SharedContextMenu> user = ProtocolJson.requireList(obj, "user", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "text_room");
        if (obj.isNull("text_room")) throw new ProtocolException("Unexpected null: text_room");
        java.util.List<@NonNull V1SharedContextMenu> textRoom = ProtocolJson.requireList(obj, "text_room", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "voice_room");
        if (obj.isNull("voice_room")) throw new ProtocolException("Unexpected null: voice_room");
        java.util.List<@NonNull V1SharedContextMenu> voiceRoom = ProtocolJson.requireList(obj, "voice_room", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "private_text_room");
        if (obj.isNull("private_text_room")) throw new ProtocolException("Unexpected null: private_text_room");
        java.util.List<@NonNull V1SharedContextMenu> privateTextRoom = ProtocolJson.requireList(obj, "private_text_room", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "private_voice_room");
        if (obj.isNull("private_voice_room")) throw new ProtocolException("Unexpected null: private_voice_room");
        java.util.List<@NonNull V1SharedContextMenu> privateVoiceRoom = ProtocolJson.requireList(obj, "private_voice_room", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        java.util.List<@NonNull V1SharedContextMenu> message = ProtocolJson.requireList(obj, "message", (arr, i) -> V1SharedContextMenu.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedContextMenuCollection(user, textRoom, voiceRoom, privateTextRoom, privateVoiceRoom, message);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull V1SharedContextMenu> user, java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> privateTextRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> privateVoiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> message) { return new Builder(user, textRoom, voiceRoom, privateTextRoom, privateVoiceRoom, message); }
    public static final class Builder {
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> user;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> privateTextRoom;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> privateVoiceRoom;
        private java.util.@NonNull List<@NonNull V1SharedContextMenu> message;
        private Builder(java.util.@NonNull List<@NonNull V1SharedContextMenu> user, java.util.@NonNull List<@NonNull V1SharedContextMenu> textRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> voiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> privateTextRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> privateVoiceRoom, java.util.@NonNull List<@NonNull V1SharedContextMenu> message) {
            this.user = java.util.Objects.requireNonNull(user, "user");
            this.textRoom = java.util.Objects.requireNonNull(textRoom, "text_room");
            this.voiceRoom = java.util.Objects.requireNonNull(voiceRoom, "voice_room");
            this.privateTextRoom = java.util.Objects.requireNonNull(privateTextRoom, "private_text_room");
            this.privateVoiceRoom = java.util.Objects.requireNonNull(privateVoiceRoom, "private_voice_room");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1SharedContextMenuCollection build() { return new V1SharedContextMenuCollection(user, textRoom, voiceRoom, privateTextRoom, privateVoiceRoom, message); }
    }
}