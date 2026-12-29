package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsConfirmTwoFactorSetup(@NonNull String code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsConfirmTwoFactorSetup {
        java.util.Objects.requireNonNull(code, "code");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "confirm_two_factor_setup");
            java.util.Objects.requireNonNull(code, "code"); obj.put("code", ProtocolJson.encodeAny(code));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsConfirmTwoFactorSetup fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "code");
        if (obj.isNull("code")) throw new ProtocolException("Unexpected null: code");
        String code = ProtocolJson.requireString(obj, "code");
        return new V1CtsConfirmTwoFactorSetup(code);
    }
    public static Builder builder(@NonNull String code) { return new Builder(code); }
    public static final class Builder {
        private @NonNull String code;
        private Builder(@NonNull String code) {
            this.code = java.util.Objects.requireNonNull(code, "code");
        }

        public V1CtsConfirmTwoFactorSetup build() { return new V1CtsConfirmTwoFactorSetup(code); }
    }
}