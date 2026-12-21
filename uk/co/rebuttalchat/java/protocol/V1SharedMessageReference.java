package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageReference(RoomId roomId, Integer idx) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(idx, "idx"); obj.put("idx", idx);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageReference fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        Integer idx = ProtocolJson.requireInt(obj, "idx");
        return new V1SharedMessageReference(roomId, idx);
    }
    public static Builder builder(RoomId roomId, Integer idx) { return new Builder(roomId, idx); }
    public static final class Builder {
        private RoomId roomId;
        private Integer idx;
        private Builder(RoomId roomId, Integer idx) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.idx = java.util.Objects.requireNonNull(idx, "idx");
        }

        public V1SharedMessageReference build() { return new V1SharedMessageReference(roomId, idx); }
    }
}