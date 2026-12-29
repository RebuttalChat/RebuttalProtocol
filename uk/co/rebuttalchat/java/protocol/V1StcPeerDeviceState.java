package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcPeerDeviceState(@NonNull PeerId peerId, @NonNull Boolean webcam, @NonNull Boolean audio, @Nullable String livestream, @NonNull Boolean talking) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcPeerDeviceState {
        java.util.Objects.requireNonNull(peerId, "peer_id");
        java.util.Objects.requireNonNull(webcam, "webcam");
        java.util.Objects.requireNonNull(audio, "audio");
        java.util.Objects.requireNonNull(talking, "talking");
    }
    public @NonNull String requireLivestream() { return java.util.Objects.requireNonNull(livestream, "livestream"); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "peer_device_state");
            java.util.Objects.requireNonNull(peerId, "peer_id"); obj.put("peer_id", peerId.toString());
            java.util.Objects.requireNonNull(webcam, "webcam"); obj.put("webcam", ProtocolJson.encodeAny(webcam));
            java.util.Objects.requireNonNull(audio, "audio"); obj.put("audio", ProtocolJson.encodeAny(audio));
            obj.put("livestream", livestream == null ? JSONObject.NULL : ProtocolJson.encodeAny(livestream));
            java.util.Objects.requireNonNull(talking, "talking"); obj.put("talking", ProtocolJson.encodeAny(talking));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPeerDeviceState fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "peer_id");
        if (obj.isNull("peer_id")) throw new ProtocolException("Unexpected null: peer_id");
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        ProtocolJson.requireKey(obj, "webcam");
        if (obj.isNull("webcam")) throw new ProtocolException("Unexpected null: webcam");
        Boolean webcam = ProtocolJson.requireBoolean(obj, "webcam");
        ProtocolJson.requireKey(obj, "audio");
        if (obj.isNull("audio")) throw new ProtocolException("Unexpected null: audio");
        Boolean audio = ProtocolJson.requireBoolean(obj, "audio");
        ProtocolJson.requireKey(obj, "livestream"); String livestream = obj.isNull("livestream") ? null : ProtocolJson.requireString(obj, "livestream");
        ProtocolJson.requireKey(obj, "talking");
        if (obj.isNull("talking")) throw new ProtocolException("Unexpected null: talking");
        Boolean talking = ProtocolJson.requireBoolean(obj, "talking");
        return new V1StcPeerDeviceState(peerId, webcam, audio, livestream, talking);
    }
    public static Builder builder(@NonNull PeerId peerId, @NonNull Boolean webcam, @NonNull Boolean audio, @Nullable String livestream, @NonNull Boolean talking) { return new Builder(peerId, webcam, audio, livestream, talking); }
    public static final class Builder {
        private @NonNull PeerId peerId;
        private @NonNull Boolean webcam;
        private @NonNull Boolean audio;
        private @Nullable String livestream;
        private @NonNull Boolean talking;
        private Builder(@NonNull PeerId peerId, @NonNull Boolean webcam, @NonNull Boolean audio, @Nullable String livestream, @NonNull Boolean talking) {
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.webcam = java.util.Objects.requireNonNull(webcam, "webcam");
            this.audio = java.util.Objects.requireNonNull(audio, "audio");
            this.livestream = livestream;
            this.talking = java.util.Objects.requireNonNull(talking, "talking");
        }

        public V1StcPeerDeviceState build() { return new V1StcPeerDeviceState(peerId, webcam, audio, livestream, talking); }
    }
}