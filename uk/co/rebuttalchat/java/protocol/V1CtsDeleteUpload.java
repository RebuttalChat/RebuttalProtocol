package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsDeleteUpload(String path, UserId userId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "delete_upload");
            java.util.Objects.requireNonNull(path, "path"); obj.put("path", path);
            if (userId != null) obj.put("user_id", userId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsDeleteUpload fromJson(JSONObject obj) {
        String path = ProtocolJson.requireString(obj, "path");
        UserId userId = ProtocolJson.isAbsentOrNull(obj, "user_id") ? null : UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        return new V1CtsDeleteUpload(path, userId);
    }
    public static Builder builder(String path) { return new Builder(path); }
    public static final class Builder {
        private String path;
        private UserId userId;
        private Builder(String path) {
            this.path = java.util.Objects.requireNonNull(path, "path");
        }
        public Builder userId(UserId userId) { this.userId = userId; return this; }
        public V1CtsDeleteUpload build() { return new V1CtsDeleteUpload(path, userId); }
    }
}