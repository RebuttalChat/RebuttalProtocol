package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsGetMessages(@NonNull Presence<@NonNull Long> segment, @NonNull RoomId roomId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsGetMessages {
        java.util.Objects.requireNonNull(segment, "segment");
        if (segment.isNull()) throw new IllegalArgumentException("segment cannot be null");
        java.util.Objects.requireNonNull(roomId, "room_id");
    }
    public @Nullable Long segmentOrNull() { return segment.orNull(); }
    public @NonNull Long requireSegment() { return segment.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "get_messages");
            if (segment.isValue()) obj.put("segment", ProtocolJson.encodeAny(segment.value()));
            else if (segment.isNull()) throw new ProtocolException("Unexpected null: segment");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsGetMessages fromJson(JSONObject obj) {
        Presence<@NonNull Long> segment;
        if (!obj.has("segment")) {
            segment = Presence.absent();
        } else if (obj.isNull("segment")) {
            throw new ProtocolException("Unexpected null: segment");
        } else {
            segment = Presence.of(ProtocolJson.requireLong(obj, "segment"));
        }
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        return new V1CtsGetMessages(segment, roomId);
    }
    public static Builder builder(@NonNull RoomId roomId) { return new Builder(roomId); }
    public static final class Builder {
        private @NonNull Presence<@NonNull Long> segment = Presence.absent();
        private @NonNull RoomId roomId;
        private Builder(@NonNull RoomId roomId) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
        }
        public Builder segment(@NonNull Presence<@NonNull Long> segment) {
            java.util.Objects.requireNonNull(segment, "segment");
            if (segment.isNull()) throw new IllegalArgumentException("segment cannot be null");
            this.segment = segment;
            return this;
        }
        public Builder segment(@Nullable Long segment) {
            this.segment = segment == null ? Presence.absent() : Presence.of(segment);
            return this;
        }
        public V1CtsGetMessages build() { return new V1CtsGetMessages(segment, roomId); }
    }
}