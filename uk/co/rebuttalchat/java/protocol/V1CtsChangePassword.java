package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsChangePassword(String oldPassword, String newPassword, String code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "change_password");
            java.util.Objects.requireNonNull(oldPassword, "old_password"); obj.put("old_password", oldPassword);
            java.util.Objects.requireNonNull(newPassword, "new_password"); obj.put("new_password", newPassword);
            if (code != null) obj.put("code", code);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsChangePassword fromJson(JSONObject obj) {
        String oldPassword = ProtocolJson.requireString(obj, "old_password");
        String newPassword = ProtocolJson.requireString(obj, "new_password");
        String code = ProtocolJson.isAbsentOrNull(obj, "code") ? null : ProtocolJson.requireString(obj, "code");
        return new V1CtsChangePassword(oldPassword, newPassword, code);
    }
    public static Builder builder(String oldPassword, String newPassword) { return new Builder(oldPassword, newPassword); }
    public static final class Builder {
        private String oldPassword;
        private String newPassword;
        private String code;
        private Builder(String oldPassword, String newPassword) {
            this.oldPassword = java.util.Objects.requireNonNull(oldPassword, "old_password");
            this.newPassword = java.util.Objects.requireNonNull(newPassword, "new_password");
        }
        public Builder code(String code) { this.code = code; return this; }
        public V1CtsChangePassword build() { return new V1CtsChangePassword(oldPassword, newPassword, code); }
    }
}