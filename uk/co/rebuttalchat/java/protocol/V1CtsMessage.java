package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsMessage(String fileName, String rawFile, RoomId roomId, V1SharedMessageEphemeral message) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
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
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        V1SharedMessageEphemeral message = V1SharedMessageEphemeral.fromJson(ProtocolJson.requireObject(obj, "message"));
        return new V1CtsMessage(fileName, rawFile, roomId, message);
    }
    public static Builder builder(String fileName, String rawFile, RoomId roomId, V1SharedMessageEphemeral message) { return new Builder(fileName, rawFile, roomId, message); }
    public static final class Builder {
        private String fileName;
        private String rawFile;
        private RoomId roomId;
        private V1SharedMessageEphemeral message;
        private Builder(String fileName, String rawFile, RoomId roomId, V1SharedMessageEphemeral message) {
            this.fileName = fileName;
            this.rawFile = rawFile;
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1CtsMessage build() { return new V1CtsMessage(fileName, rawFile, roomId, message); }
    }
}