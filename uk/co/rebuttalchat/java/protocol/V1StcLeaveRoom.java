package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcLeaveRoom(@NonNull PeerId peerId, @NonNull RoomId roomId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcLeaveRoom {
        java.util.Objects.requireNonNull(peerId, "peer_id");
        java.util.Objects.requireNonNull(roomId, "room_id");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "leave_room");
            java.util.Objects.requireNonNull(peerId, "peer_id"); obj.put("peer_id", peerId.toString());
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcLeaveRoom fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "peer_id");
        if (obj.isNull("peer_id")) throw new ProtocolException("Unexpected null: peer_id");
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        return new V1StcLeaveRoom(peerId, roomId);
    }
    public static Builder builder(@NonNull PeerId peerId, @NonNull RoomId roomId) { return new Builder(peerId, roomId); }
    public static final class Builder {
        private @NonNull PeerId peerId;
        private @NonNull RoomId roomId;
        private Builder(@NonNull PeerId peerId, @NonNull RoomId roomId) {
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
        }

        public V1StcLeaveRoom build() { return new V1StcLeaveRoom(peerId, roomId); }
    }
}