package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsPeerDeviceState(@NonNull Presence<@NonNull Boolean> webcam, @NonNull Presence<@NonNull Boolean> audio, @NonNull Presence<@Nullable String> livestream, @NonNull Presence<@NonNull Boolean> talking) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsPeerDeviceState {
        java.util.Objects.requireNonNull(webcam, "webcam");
        if (webcam.isNull()) throw new IllegalArgumentException("webcam cannot be null");
        java.util.Objects.requireNonNull(audio, "audio");
        if (audio.isNull()) throw new IllegalArgumentException("audio cannot be null");
        java.util.Objects.requireNonNull(livestream, "livestream");
        java.util.Objects.requireNonNull(talking, "talking");
        if (talking.isNull()) throw new IllegalArgumentException("talking cannot be null");
    }
    public @Nullable Boolean webcamOrNull() { return webcam.orNull(); }
    public @NonNull Boolean requireWebcam() { return webcam.requireValue(); }
    public @Nullable Boolean audioOrNull() { return audio.orNull(); }
    public @NonNull Boolean requireAudio() { return audio.requireValue(); }
    public @Nullable String livestreamOrNull() { return livestream.orNull(); }
    public @NonNull String requireLivestream() { return livestream.requireValue(); }
    public @Nullable Boolean talkingOrNull() { return talking.orNull(); }
    public @NonNull Boolean requireTalking() { return talking.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "peer_device_state");
            if (webcam.isValue()) obj.put("webcam", ProtocolJson.encodeAny(webcam.value()));
            else if (webcam.isNull()) throw new ProtocolException("Unexpected null: webcam");
            if (audio.isValue()) obj.put("audio", ProtocolJson.encodeAny(audio.value()));
            else if (audio.isNull()) throw new ProtocolException("Unexpected null: audio");
            if (livestream.isValue()) obj.put("livestream", ProtocolJson.encodeAny(livestream.value()));
            else if (livestream.isNull()) obj.put("livestream", JSONObject.NULL);
            if (talking.isValue()) obj.put("talking", ProtocolJson.encodeAny(talking.value()));
            else if (talking.isNull()) throw new ProtocolException("Unexpected null: talking");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsPeerDeviceState fromJson(JSONObject obj) {
        Presence<@NonNull Boolean> webcam;
        if (!obj.has("webcam")) {
            webcam = Presence.absent();
        } else if (obj.isNull("webcam")) {
            throw new ProtocolException("Unexpected null: webcam");
        } else {
            webcam = Presence.of(ProtocolJson.requireBoolean(obj, "webcam"));
        }
        Presence<@NonNull Boolean> audio;
        if (!obj.has("audio")) {
            audio = Presence.absent();
        } else if (obj.isNull("audio")) {
            throw new ProtocolException("Unexpected null: audio");
        } else {
            audio = Presence.of(ProtocolJson.requireBoolean(obj, "audio"));
        }
        Presence<@Nullable String> livestream;
        if (!obj.has("livestream")) {
            livestream = Presence.absent();
        } else if (obj.isNull("livestream")) {
            livestream = Presence.nullValue();
        } else {
            livestream = Presence.of(ProtocolJson.requireString(obj, "livestream"));
        }
        Presence<@NonNull Boolean> talking;
        if (!obj.has("talking")) {
            talking = Presence.absent();
        } else if (obj.isNull("talking")) {
            throw new ProtocolException("Unexpected null: talking");
        } else {
            talking = Presence.of(ProtocolJson.requireBoolean(obj, "talking"));
        }
        return new V1CtsPeerDeviceState(webcam, audio, livestream, talking);
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {
        private @NonNull Presence<@NonNull Boolean> webcam = Presence.absent();
        private @NonNull Presence<@NonNull Boolean> audio = Presence.absent();
        private @NonNull Presence<@Nullable String> livestream = Presence.absent();
        private @NonNull Presence<@NonNull Boolean> talking = Presence.absent();
        private Builder() {

        }
        public Builder webcam(@NonNull Presence<@NonNull Boolean> webcam) {
            java.util.Objects.requireNonNull(webcam, "webcam");
            if (webcam.isNull()) throw new IllegalArgumentException("webcam cannot be null");
            this.webcam = webcam;
            return this;
        }
        public Builder webcam(@Nullable Boolean webcam) {
            this.webcam = webcam == null ? Presence.absent() : Presence.of(webcam);
            return this;
        }
        public Builder audio(@NonNull Presence<@NonNull Boolean> audio) {
            java.util.Objects.requireNonNull(audio, "audio");
            if (audio.isNull()) throw new IllegalArgumentException("audio cannot be null");
            this.audio = audio;
            return this;
        }
        public Builder audio(@Nullable Boolean audio) {
            this.audio = audio == null ? Presence.absent() : Presence.of(audio);
            return this;
        }
        public Builder livestream(@NonNull Presence<@Nullable String> livestream) {
            java.util.Objects.requireNonNull(livestream, "livestream");
            this.livestream = livestream;
            return this;
        }
        public Builder livestream(@Nullable String livestream) {
            this.livestream = livestream == null ? Presence.nullValue() : Presence.of(livestream);
            return this;
        }
        public Builder talking(@NonNull Presence<@NonNull Boolean> talking) {
            java.util.Objects.requireNonNull(talking, "talking");
            if (talking.isNull()) throw new IllegalArgumentException("talking cannot be null");
            this.talking = talking;
            return this;
        }
        public Builder talking(@Nullable Boolean talking) {
            this.talking = talking == null ? Presence.absent() : Presence.of(talking);
            return this;
        }
        public V1CtsPeerDeviceState build() { return new V1CtsPeerDeviceState(webcam, audio, livestream, talking); }
    }
}