package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V0StcLoginChallenge(@NonNull V0SharedLoginChallengeReason reason, @NonNull Presence<@NonNull String> message) implements uk.co.rebuttalchat.java.protocol.V0StcPacket {
    public V0StcLoginChallenge {
        java.util.Objects.requireNonNull(reason, "reason");
        java.util.Objects.requireNonNull(message, "message");
        if (message.isNull()) throw new IllegalArgumentException("message cannot be null");
    }
    public @Nullable String messageOrNull() { return message.orNull(); }
    public @NonNull String requireMessage() { return message.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "login_challenge");
            java.util.Objects.requireNonNull(reason, "reason"); obj.put("reason", reason.wireValue());
            if (message.isValue()) obj.put("message", ProtocolJson.encodeAny(message.value()));
            else if (message.isNull()) throw new ProtocolException("Unexpected null: message");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0StcLoginChallenge fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "reason");
        if (obj.isNull("reason")) throw new ProtocolException("Unexpected null: reason");
        V0SharedLoginChallengeReason reason = V0SharedLoginChallengeReason.fromWire(ProtocolJson.requireString(obj, "reason"));
        Presence<@NonNull String> message;
        if (!obj.has("message")) {
            message = Presence.absent();
        } else if (obj.isNull("message")) {
            throw new ProtocolException("Unexpected null: message");
        } else {
            message = Presence.of(ProtocolJson.requireString(obj, "message"));
        }
        return new V0StcLoginChallenge(reason, message);
    }
    public static Builder builder(@NonNull V0SharedLoginChallengeReason reason) { return new Builder(reason); }
    public static final class Builder {
        private @NonNull V0SharedLoginChallengeReason reason;
        private @NonNull Presence<@NonNull String> message = Presence.absent();
        private Builder(@NonNull V0SharedLoginChallengeReason reason) {
            this.reason = java.util.Objects.requireNonNull(reason, "reason");
        }
        public Builder message(@NonNull Presence<@NonNull String> message) {
            java.util.Objects.requireNonNull(message, "message");
            if (message.isNull()) throw new IllegalArgumentException("message cannot be null");
            this.message = message;
            return this;
        }
        public Builder message(@Nullable String message) {
            this.message = message == null ? Presence.absent() : Presence.of(message);
            return this;
        }
        public V0StcLoginChallenge build() { return new V0StcLoginChallenge(reason, message); }
    }
}