package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcPeerVideo(@NonNull Object payload, @NonNull PeerId to, @NonNull PeerId from) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcPeerVideo {
        java.util.Objects.requireNonNull(payload, "payload");
        java.util.Objects.requireNonNull(to, "to");
        java.util.Objects.requireNonNull(from, "from");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "peer_video");
            java.util.Objects.requireNonNull(payload, "payload"); obj.put("payload", ProtocolJson.encodeAny(payload));
            java.util.Objects.requireNonNull(to, "to"); obj.put("to", to.toString());
            java.util.Objects.requireNonNull(from, "from"); obj.put("from", from.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPeerVideo fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "payload");
        if (obj.isNull("payload")) throw new ProtocolException("Unexpected null: payload");
        Object payload = ProtocolJson.requireAny(obj, "payload");
        ProtocolJson.requireKey(obj, "to");
        if (obj.isNull("to")) throw new ProtocolException("Unexpected null: to");
        PeerId to = PeerId.of(ProtocolJson.requireUuid(obj, "to"));
        ProtocolJson.requireKey(obj, "from");
        if (obj.isNull("from")) throw new ProtocolException("Unexpected null: from");
        PeerId from = PeerId.of(ProtocolJson.requireUuid(obj, "from"));
        return new V1StcPeerVideo(payload, to, from);
    }
    public static Builder builder(@NonNull Object payload, @NonNull PeerId to, @NonNull PeerId from) { return new Builder(payload, to, from); }
    public static final class Builder {
        private @NonNull Object payload;
        private @NonNull PeerId to;
        private @NonNull PeerId from;
        private Builder(@NonNull Object payload, @NonNull PeerId to, @NonNull PeerId from) {
            this.payload = java.util.Objects.requireNonNull(payload, "payload");
            this.to = java.util.Objects.requireNonNull(to, "to");
            this.from = java.util.Objects.requireNonNull(from, "from");
        }

        public V1StcPeerVideo build() { return new V1StcPeerVideo(payload, to, from); }
    }
}