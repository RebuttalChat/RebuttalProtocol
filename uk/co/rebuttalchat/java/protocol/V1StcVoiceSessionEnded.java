package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcVoiceSessionEnded(RoomId roomId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "voice_session_ended");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcVoiceSessionEnded fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        return new V1StcVoiceSessionEnded(roomId);
    }
    public static Builder builder(RoomId roomId) { return new Builder(roomId); }
    public static final class Builder {
        private RoomId roomId;
        private Builder(RoomId roomId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
        }

        public V1StcVoiceSessionEnded build() { return new V1StcVoiceSessionEnded(roomId); }
    }
}