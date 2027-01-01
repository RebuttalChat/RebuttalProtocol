package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcVoiceSessionStarted(@NonNull RoomId roomId, @NonNull V1SharedRouting routing) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcVoiceSessionStarted {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(routing, "routing");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "voice_session_started");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(routing, "routing"); obj.put("routing", routing.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcVoiceSessionStarted fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "routing");
        if (obj.isNull("routing")) throw new ProtocolException("Unexpected null: routing");
        V1SharedRouting routing = V1SharedRouting.fromWire(ProtocolJson.requireString(obj, "routing"));
        return new V1StcVoiceSessionStarted(roomId, routing);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull V1SharedRouting routing) { return new Builder(roomId, routing); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull V1SharedRouting routing;
        private Builder(@NonNull RoomId roomId, @NonNull V1SharedRouting routing) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.routing = java.util.Objects.requireNonNull(routing, "routing");
        }

        public V1StcVoiceSessionStarted build() { return new V1StcVoiceSessionStarted(roomId, routing); }
    }
}