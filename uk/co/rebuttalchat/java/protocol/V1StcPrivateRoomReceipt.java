package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcPrivateRoomReceipt(@NonNull String reqId, @NonNull Presence<@NonNull RoomId> roomId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcPrivateRoomReceipt {
        java.util.Objects.requireNonNull(reqId, "req_id");
        java.util.Objects.requireNonNull(roomId, "room_id");
        if (roomId.isNull()) throw new IllegalArgumentException("room_id cannot be null");
    }
    public @Nullable RoomId roomIdOrNull() { return roomId.orNull(); }
    public @NonNull RoomId requireRoomId() { return roomId.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "private_room_receipt");
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", ProtocolJson.encodeAny(reqId));
            if (roomId.isValue()) obj.put("room_id", roomId.value().toString());
            else if (roomId.isNull()) throw new ProtocolException("Unexpected null: room_id");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPrivateRoomReceipt fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "req_id");
        if (obj.isNull("req_id")) throw new ProtocolException("Unexpected null: req_id");
        String reqId = ProtocolJson.requireString(obj, "req_id");
        Presence<@NonNull RoomId> roomId;
        if (!obj.has("room_id")) {
            roomId = Presence.absent();
        } else if (obj.isNull("room_id")) {
            throw new ProtocolException("Unexpected null: room_id");
        } else {
            roomId = Presence.of(RoomId.of(ProtocolJson.requireUuid(obj, "room_id")));
        }
        return new V1StcPrivateRoomReceipt(reqId, roomId);
    }
    public static Builder builder(@NonNull String reqId) { return new Builder(reqId); }
    public static final class Builder {
        private @NonNull String reqId;
        private @NonNull Presence<@NonNull RoomId> roomId = Presence.absent();
        private Builder(@NonNull String reqId) {
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }
        public Builder roomId(@NonNull Presence<@NonNull RoomId> roomId) {
            java.util.Objects.requireNonNull(roomId, "room_id");
            if (roomId.isNull()) throw new IllegalArgumentException("room_id cannot be null");
            this.roomId = roomId;
            return this;
        }
        public Builder roomId(@Nullable RoomId roomId) {
            this.roomId = roomId == null ? Presence.absent() : Presence.of(roomId);
            return this;
        }
        public V1StcPrivateRoomReceipt build() { return new V1StcPrivateRoomReceipt(reqId, roomId); }
    }
}