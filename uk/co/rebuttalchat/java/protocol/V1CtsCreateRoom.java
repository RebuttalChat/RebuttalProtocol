package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsCreateRoom(@NonNull V1SharedRoomType roomType, @NonNull String roomName, @NonNull Integer position) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsCreateRoom {
        java.util.Objects.requireNonNull(roomType, "room_type");
        java.util.Objects.requireNonNull(roomName, "room_name");
        java.util.Objects.requireNonNull(position, "position");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "create_room");
            java.util.Objects.requireNonNull(roomType, "room_type"); obj.put("room_type", roomType.wireValue());
            java.util.Objects.requireNonNull(roomName, "room_name"); obj.put("room_name", ProtocolJson.encodeAny(roomName));
            java.util.Objects.requireNonNull(position, "position"); obj.put("position", ProtocolJson.encodeAny(position));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsCreateRoom fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_type");
        if (obj.isNull("room_type")) throw new ProtocolException("Unexpected null: room_type");
        V1SharedRoomType roomType = V1SharedRoomType.fromWire(ProtocolJson.requireString(obj, "room_type"));
        ProtocolJson.requireKey(obj, "room_name");
        if (obj.isNull("room_name")) throw new ProtocolException("Unexpected null: room_name");
        String roomName = ProtocolJson.requireString(obj, "room_name");
        ProtocolJson.requireKey(obj, "position");
        if (obj.isNull("position")) throw new ProtocolException("Unexpected null: position");
        Integer position = ProtocolJson.requireInt(obj, "position");
        return new V1CtsCreateRoom(roomType, roomName, position);
    }
    public static Builder builder(@NonNull V1SharedRoomType roomType, @NonNull String roomName, @NonNull Integer position) { return new Builder(roomType, roomName, position); }
    public static final class Builder {
        private @NonNull V1SharedRoomType roomType;
        private @NonNull String roomName;
        private @NonNull Integer position;
        private Builder(@NonNull V1SharedRoomType roomType, @NonNull String roomName, @NonNull Integer position) {
            this.roomType = java.util.Objects.requireNonNull(roomType, "room_type");
            this.roomName = java.util.Objects.requireNonNull(roomName, "room_name");
            this.position = java.util.Objects.requireNonNull(position, "position");
        }

        public V1CtsCreateRoom build() { return new V1CtsCreateRoom(roomType, roomName, position); }
    }
}