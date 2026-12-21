package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsDisableTwoFactor(String password, String code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "disable_two_factor");
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", password);
            java.util.Objects.requireNonNull(code, "code"); obj.put("code", code);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsDisableTwoFactor fromJson(JSONObject obj) {
        String password = ProtocolJson.requireString(obj, "password");
        String code = ProtocolJson.requireString(obj, "code");
        return new V1CtsDisableTwoFactor(password, code);
    }
    public static Builder builder(String password, String code) { return new Builder(password, code); }
    public static final class Builder {
        private String password;
        private String code;
        private Builder(String password, String code) {
            this.password = java.util.Objects.requireNonNull(password, "password");
            this.code = java.util.Objects.requireNonNull(code, "code");
        }

        public V1CtsDisableTwoFactor build() { return new V1CtsDisableTwoFactor(password, code); }
    }
}