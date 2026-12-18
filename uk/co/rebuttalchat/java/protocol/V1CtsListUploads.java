package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsListUploads(UserId userId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "list_uploads");
            if (userId != null) obj.put("user_id", userId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsListUploads fromJson(JSONObject obj) {
        UserId userId = ProtocolJson.isAbsentOrNull(obj, "user_id") ? null : UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        return new V1CtsListUploads(userId);
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {
        private UserId userId;
        private Builder() {

        }
        public Builder userId(UserId userId) { this.userId = userId; return this; }
        public V1CtsListUploads build() { return new V1CtsListUploads(userId); }
    }
}