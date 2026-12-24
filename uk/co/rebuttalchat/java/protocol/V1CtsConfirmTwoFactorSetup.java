package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsConfirmTwoFactorSetup(String code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "confirm_two_factor_setup");
            java.util.Objects.requireNonNull(code, "code"); obj.put("code", code);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsConfirmTwoFactorSetup fromJson(JSONObject obj) {
        String code = ProtocolJson.requireString(obj, "code");
        return new V1CtsConfirmTwoFactorSetup(code);
    }
    public static Builder builder(String code) { return new Builder(code); }
    public static final class Builder {
        private String code;
        private Builder(String code) {
            this.code = java.util.Objects.requireNonNull(code, "code");
        }

        public V1CtsConfirmTwoFactorSetup build() { return new V1CtsConfirmTwoFactorSetup(code); }
    }
}