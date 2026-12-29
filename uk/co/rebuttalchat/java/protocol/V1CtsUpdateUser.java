package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsUpdateUser(@NonNull UserId userId, @NonNull String userName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsUpdateUser {
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(userName, "user_name");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_user");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(userName, "user_name"); obj.put("user_name", ProtocolJson.encodeAny(userName));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpdateUser fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "user_name");
        if (obj.isNull("user_name")) throw new ProtocolException("Unexpected null: user_name");
        String userName = ProtocolJson.requireString(obj, "user_name");
        return new V1CtsUpdateUser(userId, userName);
    }
    public static Builder builder(@NonNull UserId userId, @NonNull String userName) { return new Builder(userId, userName); }
    public static final class Builder {
        private @NonNull UserId userId;
        private @NonNull String userName;
        private Builder(@NonNull UserId userId, @NonNull String userName) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.userName = java.util.Objects.requireNonNull(userName, "user_name");
        }

        public V1CtsUpdateUser build() { return new V1CtsUpdateUser(userId, userName); }
    }
}