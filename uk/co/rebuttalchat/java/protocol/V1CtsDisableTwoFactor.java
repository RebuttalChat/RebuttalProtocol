package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsDisableTwoFactor(@NonNull String password, @NonNull String code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsDisableTwoFactor {
        java.util.Objects.requireNonNull(password, "password");
        java.util.Objects.requireNonNull(code, "code");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "disable_two_factor");
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", ProtocolJson.encodeAny(password));
            java.util.Objects.requireNonNull(code, "code"); obj.put("code", ProtocolJson.encodeAny(code));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsDisableTwoFactor fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "password");
        if (obj.isNull("password")) throw new ProtocolException("Unexpected null: password");
        String password = ProtocolJson.requireString(obj, "password");
        ProtocolJson.requireKey(obj, "code");
        if (obj.isNull("code")) throw new ProtocolException("Unexpected null: code");
        String code = ProtocolJson.requireString(obj, "code");
        return new V1CtsDisableTwoFactor(password, code);
    }
    public static Builder builder(@NonNull String password, @NonNull String code) { return new Builder(password, code); }
    public static final class Builder {
        private @NonNull String password;
        private @NonNull String code;
        private Builder(@NonNull String password, @NonNull String code) {
            this.password = java.util.Objects.requireNonNull(password, "password");
            this.code = java.util.Objects.requireNonNull(code, "code");
        }

        public V1CtsDisableTwoFactor build() { return new V1CtsDisableTwoFactor(password, code); }
    }
}