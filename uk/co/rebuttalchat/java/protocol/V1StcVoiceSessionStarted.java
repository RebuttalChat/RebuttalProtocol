package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcVoiceSessionStarted(RoomId roomId, Object routing) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "voice_session_started");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(routing, "routing"); obj.put("routing", routing);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcVoiceSessionStarted fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        Object routing = ProtocolJson.requireAny(obj, "routing");
        return new V1StcVoiceSessionStarted(roomId, routing);
    }
    public static Builder builder(RoomId roomId, Object routing) { return new Builder(roomId, routing); }
    public static final class Builder {
        private RoomId roomId;
        private Object routing;
        private Builder(RoomId roomId, Object routing) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.routing = java.util.Objects.requireNonNull(routing, "routing");
        }

        public V1StcVoiceSessionStarted build() { return new V1StcVoiceSessionStarted(roomId, routing); }
    }
}