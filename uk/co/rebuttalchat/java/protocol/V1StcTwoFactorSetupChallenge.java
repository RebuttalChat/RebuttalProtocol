package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcTwoFactorSetupChallenge(String secret, String otpauthUri) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "two_factor_setup_challenge");
            java.util.Objects.requireNonNull(secret, "secret"); obj.put("secret", secret);
            java.util.Objects.requireNonNull(otpauthUri, "otpauth_uri"); obj.put("otpauth_uri", otpauthUri);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcTwoFactorSetupChallenge fromJson(JSONObject obj) {
        String secret = ProtocolJson.requireString(obj, "secret");
        String otpauthUri = ProtocolJson.requireString(obj, "otpauth_uri");
        return new V1StcTwoFactorSetupChallenge(secret, otpauthUri);
    }
    public static Builder builder(String secret, String otpauthUri) { return new Builder(secret, otpauthUri); }
    public static final class Builder {
        private String secret;
        private String otpauthUri;
        private Builder(String secret, String otpauthUri) {
            this.secret = java.util.Objects.requireNonNull(secret, "secret");
            this.otpauthUri = java.util.Objects.requireNonNull(otpauthUri, "otpauth_uri");
        }

        public V1StcTwoFactorSetupChallenge build() { return new V1StcTwoFactorSetupChallenge(secret, otpauthUri); }
    }
}