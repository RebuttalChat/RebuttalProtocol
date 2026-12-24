package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcUpdateRooms(java.util.List<V1SharedRoom> roomList) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_rooms");
            java.util.Objects.requireNonNull(roomList, "room_list"); obj.put("room_list", ProtocolJson.toJsonArray(roomList, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateRooms fromJson(JSONObject obj) {
        java.util.List<V1SharedRoom> roomList = ProtocolJson.requireList(obj, "room_list", (arr, i) -> V1SharedRoom.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcUpdateRooms(roomList);
    }
    public static Builder builder(java.util.List<V1SharedRoom> roomList) { return new Builder(roomList); }
    public static final class Builder {
        private java.util.List<V1SharedRoom> roomList;
        private Builder(java.util.List<V1SharedRoom> roomList) {
            this.roomList = java.util.Objects.requireNonNull(roomList, "room_list");
        }

        public V1StcUpdateRooms build() { return new V1StcUpdateRooms(roomList); }
    }
}