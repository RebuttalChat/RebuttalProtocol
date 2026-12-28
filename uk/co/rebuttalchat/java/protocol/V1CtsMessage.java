package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsMessage(@Nullable String fileName, @Nullable String rawFile, @NonNull RoomId roomId, @NonNull V1SharedMessageEphemeral message) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsMessage {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(message, "message");
    }
    public @NonNull String requireFileName() { return java.util.Objects.requireNonNull(fileName, "file_name"); }
    public @NonNull String requireRawFile() { return java.util.Objects.requireNonNull(rawFile, "raw_file"); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message");
            obj.put("file_name", fileName == null ? JSONObject.NULL : fileName);
            obj.put("raw_file", rawFile == null ? JSONObject.NULL : rawFile);
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsMessage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "file_name"); String fileName = obj.isNull("file_name") ? null : ProtocolJson.requireString(obj, "file_name");
        ProtocolJson.requireKey(obj, "raw_file"); String rawFile = obj.isNull("raw_file") ? null : ProtocolJson.requireString(obj, "raw_file");
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        V1SharedMessageEphemeral message = V1SharedMessageEphemeral.fromJson(ProtocolJson.requireObject(obj, "message"));
        return new V1CtsMessage(fileName, rawFile, roomId, message);
    }
    public static Builder builder(@Nullable String fileName, @Nullable String rawFile, @NonNull RoomId roomId, @NonNull V1SharedMessageEphemeral message) { return new Builder(fileName, rawFile, roomId, message); }
    public static final class Builder {
        private @Nullable String fileName;
        private @Nullable String rawFile;
        private @NonNull RoomId roomId;
        private @NonNull V1SharedMessageEphemeral message;
        private Builder(@Nullable String fileName, @Nullable String rawFile, @NonNull RoomId roomId, @NonNull V1SharedMessageEphemeral message) {
            this.fileName = fileName;
            this.rawFile = rawFile;
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1CtsMessage build() { return new V1CtsMessage(fileName, rawFile, roomId, message); }
    }
}