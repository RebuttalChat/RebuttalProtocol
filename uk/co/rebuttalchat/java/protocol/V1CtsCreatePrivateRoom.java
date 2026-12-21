package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsCreatePrivateRoom(V1SharedRoomType roomType, String roomName, java.util.List<UserId> members, String reqId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "create_private_room");
            java.util.Objects.requireNonNull(roomType, "room_type"); obj.put("room_type", roomType.wireValue());
            if (roomName != null) obj.put("room_name", roomName);
            java.util.Objects.requireNonNull(members, "members"); obj.put("members", ProtocolJson.toJsonArray(members, item -> item.toString()));
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", reqId);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsCreatePrivateRoom fromJson(JSONObject obj) {
        V1SharedRoomType roomType = V1SharedRoomType.fromWire(ProtocolJson.requireString(obj, "room_type"));
        String roomName = ProtocolJson.isAbsentOrNull(obj, "room_name") ? null : ProtocolJson.requireString(obj, "room_name");
        java.util.List<UserId> members = ProtocolJson.requireList(obj, "members", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        String reqId = ProtocolJson.requireString(obj, "req_id");
        return new V1CtsCreatePrivateRoom(roomType, roomName, members, reqId);
    }
    public static Builder builder(V1SharedRoomType roomType, java.util.List<UserId> members, String reqId) { return new Builder(roomType, members, reqId); }
    public static final class Builder {
        private V1SharedRoomType roomType;
        private String roomName;
        private java.util.List<UserId> members;
        private String reqId;
        private Builder(V1SharedRoomType roomType, java.util.List<UserId> members, String reqId) {
            this.roomType = java.util.Objects.requireNonNull(roomType, "room_type");
            this.members = java.util.Objects.requireNonNull(members, "members");
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }
        public Builder roomName(String roomName) { this.roomName = roomName; return this; }
        public V1CtsCreatePrivateRoom build() { return new V1CtsCreatePrivateRoom(roomType, roomName, members, reqId); }
    }
}