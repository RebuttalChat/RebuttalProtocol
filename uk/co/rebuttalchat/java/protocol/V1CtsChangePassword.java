package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsChangePassword(@NonNull String oldPassword, @NonNull String newPassword, @NonNull Presence<@NonNull String> code) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsChangePassword {
        java.util.Objects.requireNonNull(oldPassword, "old_password");
        java.util.Objects.requireNonNull(newPassword, "new_password");
        java.util.Objects.requireNonNull(code, "code");
        if (code.isNull()) throw new IllegalArgumentException("code cannot be null");
    }
    public @Nullable String codeOrNull() { return code.orNull(); }
    public @NonNull String requireCode() { return code.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "change_password");
            java.util.Objects.requireNonNull(oldPassword, "old_password"); obj.put("old_password", ProtocolJson.encodeAny(oldPassword));
            java.util.Objects.requireNonNull(newPassword, "new_password"); obj.put("new_password", ProtocolJson.encodeAny(newPassword));
            if (code.isValue()) obj.put("code", ProtocolJson.encodeAny(code.value()));
            else if (code.isNull()) throw new ProtocolException("Unexpected null: code");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsChangePassword fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "old_password");
        if (obj.isNull("old_password")) throw new ProtocolException("Unexpected null: old_password");
        String oldPassword = ProtocolJson.requireString(obj, "old_password");
        ProtocolJson.requireKey(obj, "new_password");
        if (obj.isNull("new_password")) throw new ProtocolException("Unexpected null: new_password");
        String newPassword = ProtocolJson.requireString(obj, "new_password");
        Presence<@NonNull String> code;
        if (!obj.has("code")) {
            code = Presence.absent();
        } else if (obj.isNull("code")) {
            throw new ProtocolException("Unexpected null: code");
        } else {
            code = Presence.of(ProtocolJson.requireString(obj, "code"));
        }
        return new V1CtsChangePassword(oldPassword, newPassword, code);
    }
    public static Builder builder(@NonNull String oldPassword, @NonNull String newPassword) { return new Builder(oldPassword, newPassword); }
    public static final class Builder {
        private @NonNull String oldPassword;
        private @NonNull String newPassword;
        private @NonNull Presence<@NonNull String> code = Presence.absent();
        private Builder(@NonNull String oldPassword, @NonNull String newPassword) {
            this.oldPassword = java.util.Objects.requireNonNull(oldPassword, "old_password");
            this.newPassword = java.util.Objects.requireNonNull(newPassword, "new_password");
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
        public V1CtsChangePassword build() { return new V1CtsChangePassword(oldPassword, newPassword, code); }
    }
}