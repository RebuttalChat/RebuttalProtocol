package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsInvitePrivateRoom(@NonNull RoomId roomId, java.util.@NonNull List<@NonNull UserId> userIds) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsInvitePrivateRoom {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(userIds, "user_ids");
    }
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
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "user_ids");
        if (obj.isNull("user_ids")) throw new ProtocolException("Unexpected null: user_ids");
        java.util.List<@NonNull UserId> userIds = ProtocolJson.requireList(obj, "user_ids", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        return new V1CtsInvitePrivateRoom(roomId, userIds);
    }
    public static Builder builder(@NonNull RoomId roomId, java.util.@NonNull List<@NonNull UserId> userIds) { return new Builder(roomId, userIds); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private java.util.@NonNull List<@NonNull UserId> userIds;
        private Builder(@NonNull RoomId roomId, java.util.@NonNull List<@NonNull UserId> userIds) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.userIds = java.util.Objects.requireNonNull(userIds, "user_ids");
        }

        public V1CtsInvitePrivateRoom build() { return new V1CtsInvitePrivateRoom(roomId, userIds); }
    }
}