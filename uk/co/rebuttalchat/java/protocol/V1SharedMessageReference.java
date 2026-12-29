package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedMessageReference(@NonNull RoomId roomId, @NonNull Long idx) {
    public V1SharedMessageReference {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(idx, "idx");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(idx, "idx"); obj.put("idx", ProtocolJson.encodeAny(idx));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageReference fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "idx");
        if (obj.isNull("idx")) throw new ProtocolException("Unexpected null: idx");
        Long idx = ProtocolJson.requireLong(obj, "idx");
        return new V1SharedMessageReference(roomId, idx);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull Long idx) { return new Builder(roomId, idx); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull Long idx;
        private Builder(@NonNull RoomId roomId, @NonNull Long idx) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.idx = java.util.Objects.requireNonNull(idx, "idx");
        }

        public V1SharedMessageReference build() { return new V1SharedMessageReference(roomId, idx); }
    }
}