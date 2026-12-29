package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsCreatePrivateRoom(@NonNull V1SharedRoomType roomType, @NonNull Presence<@NonNull String> roomName, java.util.@NonNull List<@NonNull UserId> members, @NonNull String reqId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsCreatePrivateRoom {
        java.util.Objects.requireNonNull(roomType, "room_type");
        java.util.Objects.requireNonNull(roomName, "room_name");
        if (roomName.isNull()) throw new IllegalArgumentException("room_name cannot be null");
        java.util.Objects.requireNonNull(members, "members");
        java.util.Objects.requireNonNull(reqId, "req_id");
    }
    public @Nullable String roomNameOrNull() { return roomName.orNull(); }
    public @NonNull String requireRoomName() { return roomName.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "create_private_room");
            java.util.Objects.requireNonNull(roomType, "room_type"); obj.put("room_type", roomType.wireValue());
            if (roomName.isValue()) obj.put("room_name", ProtocolJson.encodeAny(roomName.value()));
            else if (roomName.isNull()) throw new ProtocolException("Unexpected null: room_name");
            java.util.Objects.requireNonNull(members, "members"); obj.put("members", ProtocolJson.toJsonArray(members, item -> item.toString()));
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", ProtocolJson.encodeAny(reqId));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsCreatePrivateRoom fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_type");
        if (obj.isNull("room_type")) throw new ProtocolException("Unexpected null: room_type");
        V1SharedRoomType roomType = V1SharedRoomType.fromWire(ProtocolJson.requireString(obj, "room_type"));
        Presence<@NonNull String> roomName;
        if (!obj.has("room_name")) {
            roomName = Presence.absent();
        } else if (obj.isNull("room_name")) {
            throw new ProtocolException("Unexpected null: room_name");
        } else {
            roomName = Presence.of(ProtocolJson.requireString(obj, "room_name"));
        }
        ProtocolJson.requireKey(obj, "members");
        if (obj.isNull("members")) throw new ProtocolException("Unexpected null: members");
        java.util.List<@NonNull UserId> members = ProtocolJson.requireList(obj, "members", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "req_id");
        if (obj.isNull("req_id")) throw new ProtocolException("Unexpected null: req_id");
        String reqId = ProtocolJson.requireString(obj, "req_id");
        return new V1CtsCreatePrivateRoom(roomType, roomName, members, reqId);
    }
    public static Builder builder(@NonNull V1SharedRoomType roomType, java.util.@NonNull List<@NonNull UserId> members, @NonNull String reqId) { return new Builder(roomType, members, reqId); }
    public static final class Builder {
        private @NonNull V1SharedRoomType roomType;
        private @NonNull Presence<@NonNull String> roomName = Presence.absent();
        private java.util.@NonNull List<@NonNull UserId> members;
        private @NonNull String reqId;
        private Builder(@NonNull V1SharedRoomType roomType, java.util.@NonNull List<@NonNull UserId> members, @NonNull String reqId) {
            this.roomType = java.util.Objects.requireNonNull(roomType, "room_type");
            this.members = java.util.Objects.requireNonNull(members, "members");
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }
        public Builder roomName(@NonNull Presence<@NonNull String> roomName) {
            java.util.Objects.requireNonNull(roomName, "room_name");
            if (roomName.isNull()) throw new IllegalArgumentException("room_name cannot be null");
            this.roomName = roomName;
            return this;
        }
        public Builder roomName(@Nullable String roomName) {
            this.roomName = roomName == null ? Presence.absent() : Presence.of(roomName);
            return this;
        }
        public V1CtsCreatePrivateRoom build() { return new V1CtsCreatePrivateRoom(roomType, roomName, members, reqId); }
    }
}