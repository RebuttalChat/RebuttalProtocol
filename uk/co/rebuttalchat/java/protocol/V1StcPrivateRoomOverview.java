package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcPrivateRoomOverview(java.util.@NonNull List<@NonNull V1SharedRoom> rooms) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcPrivateRoomOverview {
        java.util.Objects.requireNonNull(rooms, "rooms");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "private_room_overview");
            java.util.Objects.requireNonNull(rooms, "rooms"); obj.put("rooms", ProtocolJson.toJsonArray(rooms, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPrivateRoomOverview fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "rooms");
        if (obj.isNull("rooms")) throw new ProtocolException("Unexpected null: rooms");
        java.util.List<@NonNull V1SharedRoom> rooms = ProtocolJson.requireList(obj, "rooms", (arr, i) -> V1SharedRoom.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcPrivateRoomOverview(rooms);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull V1SharedRoom> rooms) { return new Builder(rooms); }
    public static final class Builder {
        private java.util.@NonNull List<@NonNull V1SharedRoom> rooms;
        private Builder(java.util.@NonNull List<@NonNull V1SharedRoom> rooms) {
            this.rooms = java.util.Objects.requireNonNull(rooms, "rooms");
        }

        public V1StcPrivateRoomOverview build() { return new V1StcPrivateRoomOverview(rooms); }
    }
}