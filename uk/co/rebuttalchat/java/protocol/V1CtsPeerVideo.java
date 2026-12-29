package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsPeerVideo(@NonNull PeerId to, @NonNull Object payload) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsPeerVideo {
        java.util.Objects.requireNonNull(to, "to");
        java.util.Objects.requireNonNull(payload, "payload");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "peer_video");
            java.util.Objects.requireNonNull(to, "to"); obj.put("to", to.toString());
            java.util.Objects.requireNonNull(payload, "payload"); obj.put("payload", ProtocolJson.encodeAny(payload));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsPeerVideo fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "to");
        if (obj.isNull("to")) throw new ProtocolException("Unexpected null: to");
        PeerId to = PeerId.of(ProtocolJson.requireUuid(obj, "to"));
        ProtocolJson.requireKey(obj, "payload");
        if (obj.isNull("payload")) throw new ProtocolException("Unexpected null: payload");
        Object payload = ProtocolJson.requireAny(obj, "payload");
        return new V1CtsPeerVideo(to, payload);
    }
    public static Builder builder(@NonNull PeerId to, @NonNull Object payload) { return new Builder(to, payload); }
    public static final class Builder {
        private @NonNull PeerId to;
        private @NonNull Object payload;
        private Builder(@NonNull PeerId to, @NonNull Object payload) {
            this.to = java.util.Objects.requireNonNull(to, "to");
            this.payload = java.util.Objects.requireNonNull(payload, "payload");
        }

        public V1CtsPeerVideo build() { return new V1CtsPeerVideo(to, payload); }
    }
}