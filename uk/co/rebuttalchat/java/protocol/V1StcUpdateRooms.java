package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcUpdateRooms(java.util.@NonNull List<@NonNull V1SharedRoom> roomList) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcUpdateRooms {
        java.util.Objects.requireNonNull(roomList, "room_list");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_rooms");
            java.util.Objects.requireNonNull(roomList, "room_list"); obj.put("room_list", ProtocolJson.toJsonArray(roomList, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateRooms fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_list");
        if (obj.isNull("room_list")) throw new ProtocolException("Unexpected null: room_list");
        java.util.List<@NonNull V1SharedRoom> roomList = ProtocolJson.requireList(obj, "room_list", (arr, i) -> V1SharedRoom.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcUpdateRooms(roomList);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull V1SharedRoom> roomList) { return new Builder(roomList); }
    public static final class Builder {
        private java.util.@NonNull List<@NonNull V1SharedRoom> roomList;
        private Builder(java.util.@NonNull List<@NonNull V1SharedRoom> roomList) {
            this.roomList = java.util.Objects.requireNonNull(roomList, "room_list");
        }

        public V1StcUpdateRooms build() { return new V1StcUpdateRooms(roomList); }
    }
}