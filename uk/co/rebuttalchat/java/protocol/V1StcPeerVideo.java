package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcPeerVideo(Object payload, PeerId to, PeerId from) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "peer_video");
            java.util.Objects.requireNonNull(payload, "payload"); obj.put("payload", payload);
            java.util.Objects.requireNonNull(to, "to"); obj.put("to", to.toString());
            java.util.Objects.requireNonNull(from, "from"); obj.put("from", from.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPeerVideo fromJson(JSONObject obj) {
        Object payload = ProtocolJson.requireAny(obj, "payload");
        PeerId to = PeerId.of(ProtocolJson.requireUuid(obj, "to"));
        PeerId from = PeerId.of(ProtocolJson.requireUuid(obj, "from"));
        return new V1StcPeerVideo(payload, to, from);
    }
    public static Builder builder(Object payload, PeerId to, PeerId from) { return new Builder(payload, to, from); }
    public static final class Builder {
        private Object payload;
        private PeerId to;
        private PeerId from;
        private Builder(Object payload, PeerId to, PeerId from) {
            this.payload = java.util.Objects.requireNonNull(payload, "payload");
            this.to = java.util.Objects.requireNonNull(to, "to");
            this.from = java.util.Objects.requireNonNull(from, "from");
        }

        public V1StcPeerVideo build() { return new V1StcPeerVideo(payload, to, from); }
    }
}