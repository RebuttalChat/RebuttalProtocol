package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsPeerDeviceState(Boolean webcam, Boolean audio, String livestream, Boolean talking) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "peer_device_state");
            if (webcam != null) obj.put("webcam", webcam);
            if (audio != null) obj.put("audio", audio);
            if (livestream != null) obj.put("livestream", livestream);
            if (talking != null) obj.put("talking", talking);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsPeerDeviceState fromJson(JSONObject obj) {
        Boolean webcam = ProtocolJson.isAbsentOrNull(obj, "webcam") ? null : ProtocolJson.requireBoolean(obj, "webcam");
        Boolean audio = ProtocolJson.isAbsentOrNull(obj, "audio") ? null : ProtocolJson.requireBoolean(obj, "audio");
        String livestream = ProtocolJson.isAbsentOrNull(obj, "livestream") ? null : ProtocolJson.requireString(obj, "livestream");
        Boolean talking = ProtocolJson.isAbsentOrNull(obj, "talking") ? null : ProtocolJson.requireBoolean(obj, "talking");
        return new V1CtsPeerDeviceState(webcam, audio, livestream, talking);
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {
        private Boolean webcam;
        private Boolean audio;
        private String livestream;
        private Boolean talking;
        private Builder() {

        }
        public Builder webcam(Boolean webcam) { this.webcam = webcam; return this; }
        public Builder audio(Boolean audio) { this.audio = audio; return this; }
        public Builder livestream(String livestream) { this.livestream = livestream; return this; }
        public Builder talking(Boolean talking) { this.talking = talking; return this; }
        public V1CtsPeerDeviceState build() { return new V1CtsPeerDeviceState(webcam, audio, livestream, talking); }
    }
}