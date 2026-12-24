package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsMessage(RoomId roomId, V1SharedMessageEphemeral message, String reqId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message.toJson());
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", reqId);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsMessage fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        V1SharedMessageEphemeral message = V1SharedMessageEphemeral.fromJson(ProtocolJson.requireObject(obj, "message"));
        String reqId = ProtocolJson.requireString(obj, "req_id");
        return new V1CtsMessage(roomId, message, reqId);
    }
    public static Builder builder(RoomId roomId, V1SharedMessageEphemeral message, String reqId) { return new Builder(roomId, message, reqId); }
    public static final class Builder {
        private RoomId roomId;
        private V1SharedMessageEphemeral message;
        private String reqId;
        private Builder(RoomId roomId, V1SharedMessageEphemeral message, String reqId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.message = java.util.Objects.requireNonNull(message, "message");
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }

        public V1CtsMessage build() { return new V1CtsMessage(roomId, message, reqId); }
    }
}