package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsRemoveMessage(@NonNull RoomId roomId, @NonNull Integer messageId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsRemoveMessage {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(messageId, "message_id");
    }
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
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "message_id");
        if (obj.isNull("message_id")) throw new ProtocolException("Unexpected null: message_id");
        Integer messageId = ProtocolJson.requireInt(obj, "message_id");
        return new V1CtsRemoveMessage(roomId, messageId);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull Integer messageId) { return new Builder(roomId, messageId); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull Integer messageId;
        private Builder(@NonNull RoomId roomId, @NonNull Integer messageId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.messageId = java.util.Objects.requireNonNull(messageId, "message_id");
        }

        public V1CtsRemoveMessage build() { return new V1CtsRemoveMessage(roomId, messageId); }
    }
}