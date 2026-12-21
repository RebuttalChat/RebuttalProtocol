package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcServerMute(UserId userId, Boolean message) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "server_mute");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcServerMute fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        Boolean message = ProtocolJson.requireBoolean(obj, "message");
        return new V1StcServerMute(userId, message);
    }
    public static Builder builder(UserId userId, Boolean message) { return new Builder(userId, message); }
    public static final class Builder {
        private UserId userId;
        private Boolean message;
        private Builder(UserId userId, Boolean message) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1StcServerMute build() { return new V1StcServerMute(userId, message); }
    }
}