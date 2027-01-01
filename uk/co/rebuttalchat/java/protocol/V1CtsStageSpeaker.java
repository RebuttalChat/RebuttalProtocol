package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsStageSpeaker(@NonNull PeerId peerId, @NonNull Boolean value) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsStageSpeaker {
        java.util.Objects.requireNonNull(peerId, "peer_id");
        java.util.Objects.requireNonNull(value, "value");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "stage_speaker");
            java.util.Objects.requireNonNull(peerId, "peer_id"); obj.put("peer_id", peerId.toString());
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsStageSpeaker fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "peer_id");
        if (obj.isNull("peer_id")) throw new ProtocolException("Unexpected null: peer_id");
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        Boolean value = ProtocolJson.requireBoolean(obj, "value");
        return new V1CtsStageSpeaker(peerId, value);
    }
    public static Builder builder(@NonNull PeerId peerId, @NonNull Boolean value) { return new Builder(peerId, value); }
    public static final class Builder {
        private @NonNull PeerId peerId;
        private @NonNull Boolean value;
        private Builder(@NonNull PeerId peerId, @NonNull Boolean value) {
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1CtsStageSpeaker build() { return new V1CtsStageSpeaker(peerId, value); }
    }
}