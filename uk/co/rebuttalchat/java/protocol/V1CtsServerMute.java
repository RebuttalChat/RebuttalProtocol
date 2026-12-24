package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsServerMute(UserId userId, Boolean suppress) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "server_mute");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(suppress, "suppress"); obj.put("suppress", suppress);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsServerMute fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        Boolean suppress = ProtocolJson.requireBoolean(obj, "suppress");
        return new V1CtsServerMute(userId, suppress);
    }
    public static Builder builder(UserId userId, Boolean suppress) { return new Builder(userId, suppress); }
    public static final class Builder {
        private UserId userId;
        private Boolean suppress;
        private Builder(UserId userId, Boolean suppress) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.suppress = java.util.Objects.requireNonNull(suppress, "suppress");
        }

        public V1CtsServerMute build() { return new V1CtsServerMute(userId, suppress); }
    }
}