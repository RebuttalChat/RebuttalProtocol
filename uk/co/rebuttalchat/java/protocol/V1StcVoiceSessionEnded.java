package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcVoiceSessionEnded(@NonNull RoomId roomId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcVoiceSessionEnded {
        java.util.Objects.requireNonNull(roomId, "room_id");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "voice_session_ended");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcVoiceSessionEnded fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        return new V1StcVoiceSessionEnded(roomId);
    }
    public static Builder builder(@NonNull RoomId roomId) { return new Builder(roomId); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private Builder(@NonNull RoomId roomId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
        }

        public V1StcVoiceSessionEnded build() { return new V1StcVoiceSessionEnded(roomId); }
    }
}