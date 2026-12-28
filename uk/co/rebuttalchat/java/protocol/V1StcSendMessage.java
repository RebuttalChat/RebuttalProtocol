package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcSendMessage(@NonNull RoomId roomId, @NonNull V1SharedMessageReal message) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcSendMessage {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(message, "message");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "send_message");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcSendMessage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        V1SharedMessageReal message = V1SharedMessageReal.fromJson(ProtocolJson.requireObject(obj, "message"));
        return new V1StcSendMessage(roomId, message);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull V1SharedMessageReal message) { return new Builder(roomId, message); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull V1SharedMessageReal message;
        private Builder(@NonNull RoomId roomId, @NonNull V1SharedMessageReal message) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1StcSendMessage build() { return new V1StcSendMessage(roomId, message); }
    }
}