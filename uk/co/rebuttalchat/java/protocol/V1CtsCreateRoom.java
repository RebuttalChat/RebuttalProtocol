package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsCreateRoom(V1SharedRoomType roomType, String roomName, Integer position) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "create_room");
            java.util.Objects.requireNonNull(roomType, "room_type"); obj.put("room_type", roomType.wireValue());
            java.util.Objects.requireNonNull(roomName, "room_name"); obj.put("room_name", roomName);
            java.util.Objects.requireNonNull(position, "position"); obj.put("position", position);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsCreateRoom fromJson(JSONObject obj) {
        V1SharedRoomType roomType = V1SharedRoomType.fromWire(ProtocolJson.requireString(obj, "room_type"));
        String roomName = ProtocolJson.requireString(obj, "room_name");
        Integer position = ProtocolJson.requireInt(obj, "position");
        return new V1CtsCreateRoom(roomType, roomName, position);
    }
    public static Builder builder(V1SharedRoomType roomType, String roomName, Integer position) { return new Builder(roomType, roomName, position); }
    public static final class Builder {
        private V1SharedRoomType roomType;
        private String roomName;
        private Integer position;
        private Builder(V1SharedRoomType roomType, String roomName, Integer position) {
            this.roomType = java.util.Objects.requireNonNull(roomType, "room_type");
            this.roomName = java.util.Objects.requireNonNull(roomName, "room_name");
            this.position = java.util.Objects.requireNonNull(position, "position");
        }

        public V1CtsCreateRoom build() { return new V1CtsCreateRoom(roomType, roomName, position); }
    }
}