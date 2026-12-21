package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcPrivateRoomReceipt(String reqId, RoomId roomId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "private_room_receipt");
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", reqId);
            if (roomId != null) obj.put("room_id", roomId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPrivateRoomReceipt fromJson(JSONObject obj) {
        String reqId = ProtocolJson.requireString(obj, "req_id");
        RoomId roomId = ProtocolJson.isAbsentOrNull(obj, "room_id") ? null : RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        return new V1StcPrivateRoomReceipt(reqId, roomId);
    }
    public static Builder builder(String reqId) { return new Builder(reqId); }
    public static final class Builder {
        private String reqId;
        private RoomId roomId;
        private Builder(String reqId) {
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }
        public Builder roomId(RoomId roomId) { this.roomId = roomId; return this; }
        public V1StcPrivateRoomReceipt build() { return new V1StcPrivateRoomReceipt(reqId, roomId); }
    }
}