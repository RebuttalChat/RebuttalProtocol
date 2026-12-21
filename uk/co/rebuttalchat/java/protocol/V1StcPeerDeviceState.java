package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcPeerDeviceState(PeerId peerId, Boolean webcam, Boolean audio, String livestream, Boolean talking) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "peer_device_state");
            java.util.Objects.requireNonNull(peerId, "peer_id"); obj.put("peer_id", peerId.toString());
            java.util.Objects.requireNonNull(webcam, "webcam"); obj.put("webcam", webcam);
            java.util.Objects.requireNonNull(audio, "audio"); obj.put("audio", audio);
            obj.put("livestream", livestream == null ? JSONObject.NULL : livestream);
            java.util.Objects.requireNonNull(talking, "talking"); obj.put("talking", talking);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPeerDeviceState fromJson(JSONObject obj) {
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        Boolean webcam = ProtocolJson.requireBoolean(obj, "webcam");
        Boolean audio = ProtocolJson.requireBoolean(obj, "audio");
        ProtocolJson.requireKey(obj, "livestream"); String livestream = obj.isNull("livestream") ? null : ProtocolJson.requireString(obj, "livestream");
        Boolean talking = ProtocolJson.requireBoolean(obj, "talking");
        return new V1StcPeerDeviceState(peerId, webcam, audio, livestream, talking);
    }
    public static Builder builder(PeerId peerId, Boolean webcam, Boolean audio, String livestream, Boolean talking) { return new Builder(peerId, webcam, audio, livestream, talking); }
    public static final class Builder {
        private PeerId peerId;
        private Boolean webcam;
        private Boolean audio;
        private String livestream;
        private Boolean talking;
        private Builder(PeerId peerId, Boolean webcam, Boolean audio, String livestream, Boolean talking) {
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.webcam = java.util.Objects.requireNonNull(webcam, "webcam");
            this.audio = java.util.Objects.requireNonNull(audio, "audio");
            this.livestream = livestream;
            this.talking = java.util.Objects.requireNonNull(talking, "talking");
        }

        public V1StcPeerDeviceState build() { return new V1StcPeerDeviceState(peerId, webcam, audio, livestream, talking); }
    }
}