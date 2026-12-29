package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcTwoFactorStatus(@NonNull Boolean enabled) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcTwoFactorStatus {
        java.util.Objects.requireNonNull(enabled, "enabled");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "two_factor_status");
            java.util.Objects.requireNonNull(enabled, "enabled"); obj.put("enabled", ProtocolJson.encodeAny(enabled));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcTwoFactorStatus fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "enabled");
        if (obj.isNull("enabled")) throw new ProtocolException("Unexpected null: enabled");
        Boolean enabled = ProtocolJson.requireBoolean(obj, "enabled");
        return new V1StcTwoFactorStatus(enabled);
    }
    public static Builder builder(@NonNull Boolean enabled) { return new Builder(enabled); }
    public static final class Builder {
        private @NonNull Boolean enabled;
        private Builder(@NonNull Boolean enabled) {
            this.enabled = java.util.Objects.requireNonNull(enabled, "enabled");
        }

        public V1StcTwoFactorStatus build() { return new V1StcTwoFactorStatus(enabled); }
    }
}