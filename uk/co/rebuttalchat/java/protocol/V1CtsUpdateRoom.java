package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsUpdateRoom(RoomId roomId, String roomName, Integer position) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_room");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(roomName, "room_name"); obj.put("room_name", roomName);
            java.util.Objects.requireNonNull(position, "position"); obj.put("position", position);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpdateRoom fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        String roomName = ProtocolJson.requireString(obj, "room_name");
        Integer position = ProtocolJson.requireInt(obj, "position");
        return new V1CtsUpdateRoom(roomId, roomName, position);
    }
    public static Builder builder(RoomId roomId, String roomName, Integer position) { return new Builder(roomId, roomName, position); }
    public static final class Builder {
        private RoomId roomId;
        private String roomName;
        private Integer position;
        private Builder(RoomId roomId, String roomName, Integer position) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.roomName = java.util.Objects.requireNonNull(roomName, "room_name");
            this.position = java.util.Objects.requireNonNull(position, "position");
        }

        public V1CtsUpdateRoom build() { return new V1CtsUpdateRoom(roomId, roomName, position); }
    }
}