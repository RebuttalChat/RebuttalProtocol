package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsUpdateRoom(RoomId roomId, String roomName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_room");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(roomName, "room_name"); obj.put("room_name", roomName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpdateRoom fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        String roomName = ProtocolJson.requireString(obj, "room_name");
        return new V1CtsUpdateRoom(roomId, roomName);
    }
    public static Builder builder(RoomId roomId, String roomName) { return new Builder(roomId, roomName); }
    public static final class Builder {
        private RoomId roomId;
        private String roomName;
        private Builder(RoomId roomId, String roomName) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.roomName = java.util.Objects.requireNonNull(roomName, "room_name");
        }

        public V1CtsUpdateRoom build() { return new V1CtsUpdateRoom(roomId, roomName); }
    }
}