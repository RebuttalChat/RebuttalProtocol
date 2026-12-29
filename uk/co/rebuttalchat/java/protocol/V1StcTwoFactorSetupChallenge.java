package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcTwoFactorSetupChallenge(@NonNull String secret, @NonNull String otpauthUri) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcTwoFactorSetupChallenge {
        java.util.Objects.requireNonNull(secret, "secret");
        java.util.Objects.requireNonNull(otpauthUri, "otpauth_uri");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "two_factor_setup_challenge");
            java.util.Objects.requireNonNull(secret, "secret"); obj.put("secret", ProtocolJson.encodeAny(secret));
            java.util.Objects.requireNonNull(otpauthUri, "otpauth_uri"); obj.put("otpauth_uri", ProtocolJson.encodeAny(otpauthUri));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcTwoFactorSetupChallenge fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "secret");
        if (obj.isNull("secret")) throw new ProtocolException("Unexpected null: secret");
        String secret = ProtocolJson.requireString(obj, "secret");
        ProtocolJson.requireKey(obj, "otpauth_uri");
        if (obj.isNull("otpauth_uri")) throw new ProtocolException("Unexpected null: otpauth_uri");
        String otpauthUri = ProtocolJson.requireString(obj, "otpauth_uri");
        return new V1StcTwoFactorSetupChallenge(secret, otpauthUri);
    }
    public static Builder builder(@NonNull String secret, @NonNull String otpauthUri) { return new Builder(secret, otpauthUri); }
    public static final class Builder {
        private @NonNull String secret;
        private @NonNull String otpauthUri;
        private Builder(@NonNull String secret, @NonNull String otpauthUri) {
            this.secret = java.util.Objects.requireNonNull(secret, "secret");
            this.otpauthUri = java.util.Objects.requireNonNull(otpauthUri, "otpauth_uri");
        }

        public V1StcTwoFactorSetupChallenge build() { return new V1StcTwoFactorSetupChallenge(secret, otpauthUri); }
    }
}