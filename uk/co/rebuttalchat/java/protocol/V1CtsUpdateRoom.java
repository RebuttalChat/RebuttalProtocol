package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsUpdateRoom(@NonNull RoomId roomId, @NonNull String roomName, @NonNull Integer position) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsUpdateRoom {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(roomName, "room_name");
        java.util.Objects.requireNonNull(position, "position");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_room");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(roomName, "room_name"); obj.put("room_name", ProtocolJson.encodeAny(roomName));
            java.util.Objects.requireNonNull(position, "position"); obj.put("position", ProtocolJson.encodeAny(position));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpdateRoom fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "room_name");
        if (obj.isNull("room_name")) throw new ProtocolException("Unexpected null: room_name");
        String roomName = ProtocolJson.requireString(obj, "room_name");
        ProtocolJson.requireKey(obj, "position");
        if (obj.isNull("position")) throw new ProtocolException("Unexpected null: position");
        Integer position = ProtocolJson.requireInt(obj, "position");
        return new V1CtsUpdateRoom(roomId, roomName, position);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull String roomName, @NonNull Integer position) { return new Builder(roomId, roomName, position); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull String roomName;
        private @NonNull Integer position;
        private Builder(@NonNull RoomId roomId, @NonNull String roomName, @NonNull Integer position) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.roomName = java.util.Objects.requireNonNull(roomName, "room_name");
            this.position = java.util.Objects.requireNonNull(position, "position");
        }

        public V1CtsUpdateRoom build() { return new V1CtsUpdateRoom(roomId, roomName, position); }
    }
}