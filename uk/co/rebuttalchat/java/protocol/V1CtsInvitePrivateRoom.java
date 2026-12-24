package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsInvitePrivateRoom(RoomId roomId, java.util.List<UserId> userIds) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "invite_private_room");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(userIds, "user_ids"); obj.put("user_ids", ProtocolJson.toJsonArray(userIds, item -> item.toString()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsInvitePrivateRoom fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        java.util.List<UserId> userIds = ProtocolJson.requireList(obj, "user_ids", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        return new V1CtsInvitePrivateRoom(roomId, userIds);
    }
    public static Builder builder(RoomId roomId, java.util.List<UserId> userIds) { return new Builder(roomId, userIds); }
    public static final class Builder {
        private RoomId roomId;
        private java.util.List<UserId> userIds;
        private Builder(RoomId roomId, java.util.List<UserId> userIds) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.userIds = java.util.Objects.requireNonNull(userIds, "user_ids");
        }

        public V1CtsInvitePrivateRoom build() { return new V1CtsInvitePrivateRoom(roomId, userIds); }
    }
}