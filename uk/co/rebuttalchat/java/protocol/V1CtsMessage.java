package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsMessage(@NonNull RoomId roomId, @NonNull V1SharedMessageEphemeral message, @NonNull String reqId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsMessage {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(message, "message");
        java.util.Objects.requireNonNull(reqId, "req_id");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message.toJson());
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", ProtocolJson.encodeAny(reqId));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsMessage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        V1SharedMessageEphemeral message = V1SharedMessageEphemeral.fromJson(ProtocolJson.requireObject(obj, "message"));
        ProtocolJson.requireKey(obj, "req_id");
        if (obj.isNull("req_id")) throw new ProtocolException("Unexpected null: req_id");
        String reqId = ProtocolJson.requireString(obj, "req_id");
        return new V1CtsMessage(roomId, message, reqId);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull V1SharedMessageEphemeral message, @NonNull String reqId) { return new Builder(roomId, message, reqId); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull V1SharedMessageEphemeral message;
        private @NonNull String reqId;
        private Builder(@NonNull RoomId roomId, @NonNull V1SharedMessageEphemeral message, @NonNull String reqId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.message = java.util.Objects.requireNonNull(message, "message");
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }

        public V1CtsMessage build() { return new V1CtsMessage(roomId, message, reqId); }
    }
}