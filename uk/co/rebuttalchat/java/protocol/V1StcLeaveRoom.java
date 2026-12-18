package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcLeaveRoom(PeerId peerId, RoomId roomId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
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
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        return new V1StcLeaveRoom(peerId, roomId);
    }
    public static Builder builder(PeerId peerId, RoomId roomId) { return new Builder(peerId, roomId); }
    public static final class Builder {
        private PeerId peerId;
        private RoomId roomId;
        private Builder(PeerId peerId, RoomId roomId) {
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
        }

        public V1StcLeaveRoom build() { return new V1StcLeaveRoom(peerId, roomId); }
    }
}