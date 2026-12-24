package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsUpdateUser(UserId userId, String userName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_user");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(userName, "user_name"); obj.put("user_name", userName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpdateUser fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        String userName = ProtocolJson.requireString(obj, "user_name");
        return new V1CtsUpdateUser(userId, userName);
    }
    public static Builder builder(UserId userId, String userName) { return new Builder(userId, userName); }
    public static final class Builder {
        private UserId userId;
        private String userName;
        private Builder(UserId userId, String userName) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.userName = java.util.Objects.requireNonNull(userName, "user_name");
        }

        public V1CtsUpdateUser build() { return new V1CtsUpdateUser(userId, userName); }
    }
}