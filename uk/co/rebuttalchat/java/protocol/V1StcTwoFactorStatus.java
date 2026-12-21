package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcTwoFactorStatus(Boolean enabled) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "two_factor_status");
            java.util.Objects.requireNonNull(enabled, "enabled"); obj.put("enabled", enabled);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcTwoFactorStatus fromJson(JSONObject obj) {
        Boolean enabled = ProtocolJson.requireBoolean(obj, "enabled");
        return new V1StcTwoFactorStatus(enabled);
    }
    public static Builder builder(Boolean enabled) { return new Builder(enabled); }
    public static final class Builder {
        private Boolean enabled;
        private Builder(Boolean enabled) {
            this.enabled = java.util.Objects.requireNonNull(enabled, "enabled");
        }

        public V1StcTwoFactorStatus build() { return new V1StcTwoFactorStatus(enabled); }
    }
}