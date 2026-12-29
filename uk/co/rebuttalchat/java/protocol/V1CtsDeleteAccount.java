package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsDeleteAccount(@NonNull String password, @NonNull Presence<@NonNull String> code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsDeleteAccount {
        java.util.Objects.requireNonNull(password, "password");
        java.util.Objects.requireNonNull(code, "code");
        if (code.isNull()) throw new IllegalArgumentException("code cannot be null");
    }
    public @Nullable String codeOrNull() { return code.orNull(); }
    public @NonNull String requireCode() { return code.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "delete_account");
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", ProtocolJson.encodeAny(password));
            if (code.isValue()) obj.put("code", ProtocolJson.encodeAny(code.value()));
            else if (code.isNull()) throw new ProtocolException("Unexpected null: code");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsDeleteAccount fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "password");
        if (obj.isNull("password")) throw new ProtocolException("Unexpected null: password");
        String password = ProtocolJson.requireString(obj, "password");
        Presence<@NonNull String> code;
        if (!obj.has("code")) {
            code = Presence.absent();
        } else if (obj.isNull("code")) {
            throw new ProtocolException("Unexpected null: code");
        } else {
            code = Presence.of(ProtocolJson.requireString(obj, "code"));
        }
        return new V1CtsDeleteAccount(password, code);
    }
    public static Builder builder(@NonNull String password) { return new Builder(password); }
    public static final class Builder {
        private @NonNull String password;
        private @NonNull Presence<@NonNull String> code = Presence.absent();
        private Builder(@NonNull String password) {
            this.password = java.util.Objects.requireNonNull(password, "password");
        }
        public Builder code(@NonNull Presence<@NonNull String> code) {
            java.util.Objects.requireNonNull(code, "code");
            if (code.isNull()) throw new IllegalArgumentException("code cannot be null");
            this.code = code;
            return this;
        }
        public Builder code(@Nullable String code) {
            this.code = code == null ? Presence.absent() : Presence.of(code);
            return this;
        }
        public V1CtsDeleteAccount build() { return new V1CtsDeleteAccount(password, code); }
    }
}