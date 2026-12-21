package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsLeavePrivateRoom(RoomId roomId, UserId userId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "leave_private_room");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsLeavePrivateRoom fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        return new V1CtsLeavePrivateRoom(roomId, userId);
    }
    public static Builder builder(RoomId roomId, UserId userId) { return new Builder(roomId, userId); }
    public static final class Builder {
        private RoomId roomId;
        private UserId userId;
        private Builder(RoomId roomId, UserId userId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
        }

        public V1CtsLeavePrivateRoom build() { return new V1CtsLeavePrivateRoom(roomId, userId); }
    }
}