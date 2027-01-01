package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcUpdateText(@NonNull RoomId roomId, @NonNull Long segment, java.util.@NonNull List<@NonNull V1SharedMessageReal> messages) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcUpdateText {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(segment, "segment");
        java.util.Objects.requireNonNull(messages, "messages");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_text");
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(segment, "segment"); obj.put("segment", ProtocolJson.encodeAny(segment));
            java.util.Objects.requireNonNull(messages, "messages"); obj.put("messages", ProtocolJson.toJsonArray(messages, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateText fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "segment");
        if (obj.isNull("segment")) throw new ProtocolException("Unexpected null: segment");
        Long segment = ProtocolJson.requireLong(obj, "segment");
        ProtocolJson.requireKey(obj, "messages");
        if (obj.isNull("messages")) throw new ProtocolException("Unexpected null: messages");
        java.util.List<@NonNull V1SharedMessageReal> messages = ProtocolJson.requireList(obj, "messages", (arr, i) -> V1SharedMessageReal.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcUpdateText(roomId, segment, messages);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull Long segment, java.util.@NonNull List<@NonNull V1SharedMessageReal> messages) { return new Builder(roomId, segment, messages); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull Long segment;
        private java.util.@NonNull List<@NonNull V1SharedMessageReal> messages;
        private Builder(@NonNull RoomId roomId, @NonNull Long segment, java.util.@NonNull List<@NonNull V1SharedMessageReal> messages) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.segment = java.util.Objects.requireNonNull(segment, "segment");
            this.messages = java.util.Objects.requireNonNull(messages, "messages");
        }

        public V1StcUpdateText build() { return new V1StcUpdateText(roomId, segment, messages); }
    }
}