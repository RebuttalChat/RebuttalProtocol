package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcDisconnect(UserId userId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "disconnect");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcDisconnect fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        return new V1StcDisconnect(userId);
    }
    public static Builder builder(UserId userId) { return new Builder(userId); }
    public static final class Builder {
        private UserId userId;
        private Builder(UserId userId) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
        }

        public V1StcDisconnect build() { return new V1StcDisconnect(userId); }
    }
}