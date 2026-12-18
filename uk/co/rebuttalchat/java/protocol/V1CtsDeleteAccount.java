package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsDeleteAccount(String password, String code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "delete_account");
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", password);
            if (code != null) obj.put("code", code);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsDeleteAccount fromJson(JSONObject obj) {
        String password = ProtocolJson.requireString(obj, "password");
        String code = ProtocolJson.isAbsentOrNull(obj, "code") ? null : ProtocolJson.requireString(obj, "code");
        return new V1CtsDeleteAccount(password, code);
    }
    public static Builder builder(String password) { return new Builder(password); }
    public static final class Builder {
        private String password;
        private String code;
        private Builder(String password) {
            this.password = java.util.Objects.requireNonNull(password, "password");
        }
        public Builder code(String code) { this.code = code; return this; }
        public V1CtsDeleteAccount build() { return new V1CtsDeleteAccount(password, code); }
    }
}