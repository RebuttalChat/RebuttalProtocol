package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsRemoveMessage(RoomId roomId, Integer messageId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "remove_message");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(messageId, "message_id"); obj.put("message_id", messageId);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsRemoveMessage fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        Integer messageId = ProtocolJson.requireInt(obj, "message_id");
        return new V1CtsRemoveMessage(roomId, messageId);
    }
    public static Builder builder(RoomId roomId, Integer messageId) { return new Builder(roomId, messageId); }
    public static final class Builder {
        private RoomId roomId;
        private Integer messageId;
        private Builder(RoomId roomId, Integer messageId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.messageId = java.util.Objects.requireNonNull(messageId, "message_id");
        }

        public V1CtsRemoveMessage build() { return new V1CtsRemoveMessage(roomId, messageId); }
    }
}