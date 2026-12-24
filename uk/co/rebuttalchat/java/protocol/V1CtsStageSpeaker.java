package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsStageSpeaker(PeerId peerId, Boolean value) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "stage_speaker");
            java.util.Objects.requireNonNull(peerId, "peer_id"); obj.put("peer_id", peerId.toString());
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsStageSpeaker fromJson(JSONObject obj) {
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        Boolean value = ProtocolJson.requireBoolean(obj, "value");
        return new V1CtsStageSpeaker(peerId, value);
    }
    public static Builder builder(PeerId peerId, Boolean value) { return new Builder(peerId, value); }
    public static final class Builder {
        private PeerId peerId;
        private Boolean value;
        private Builder(PeerId peerId, Boolean value) {
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1CtsStageSpeaker build() { return new V1CtsStageSpeaker(peerId, value); }
    }
}