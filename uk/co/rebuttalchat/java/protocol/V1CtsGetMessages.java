package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsGetMessages(Integer segment, RoomId roomId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "get_messages");
            if (segment != null) obj.put("segment", segment);
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsGetMessages fromJson(JSONObject obj) {
        Integer segment = ProtocolJson.isAbsentOrNull(obj, "segment") ? null : ProtocolJson.requireInt(obj, "segment");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        return new V1CtsGetMessages(segment, roomId);
    }
    public static Builder builder(RoomId roomId) { return new Builder(roomId); }
    public static final class Builder {
        private Integer segment;
        private RoomId roomId;
        private Builder(RoomId roomId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
        }
        public Builder segment(Integer segment) { this.segment = segment; return this; }
        public V1CtsGetMessages build() { return new V1CtsGetMessages(segment, roomId); }
    }
}