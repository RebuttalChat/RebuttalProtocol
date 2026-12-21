package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcUpdateText(RoomId roomId, Integer segment, java.util.List<V1SharedMessageReal> messages) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_text");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(segment, "segment"); obj.put("segment", segment);
            java.util.Objects.requireNonNull(messages, "messages"); obj.put("messages", ProtocolJson.toJsonArray(messages, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateText fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        Integer segment = ProtocolJson.requireInt(obj, "segment");
        java.util.List<V1SharedMessageReal> messages = ProtocolJson.requireList(obj, "messages", (arr, i) -> V1SharedMessageReal.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcUpdateText(roomId, segment, messages);
    }
    public static Builder builder(RoomId roomId, Integer segment, java.util.List<V1SharedMessageReal> messages) { return new Builder(roomId, segment, messages); }
    public static final class Builder {
        private RoomId roomId;
        private Integer segment;
        private java.util.List<V1SharedMessageReal> messages;
        private Builder(RoomId roomId, Integer segment, java.util.List<V1SharedMessageReal> messages) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.segment = java.util.Objects.requireNonNull(segment, "segment");
            this.messages = java.util.Objects.requireNonNull(messages, "messages");
        }

        public V1StcUpdateText build() { return new V1StcUpdateText(roomId, segment, messages); }
    }
}