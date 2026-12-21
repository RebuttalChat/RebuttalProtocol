package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcUpdateUploads(UserId userId, java.util.List<V1SharedUpload> uploads) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_uploads");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(uploads, "uploads"); obj.put("uploads", ProtocolJson.toJsonArray(uploads, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateUploads fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        java.util.List<V1SharedUpload> uploads = ProtocolJson.requireList(obj, "uploads", (arr, i) -> V1SharedUpload.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcUpdateUploads(userId, uploads);
    }
    public static Builder builder(UserId userId, java.util.List<V1SharedUpload> uploads) { return new Builder(userId, uploads); }
    public static final class Builder {
        private UserId userId;
        private java.util.List<V1SharedUpload> uploads;
        private Builder(UserId userId, java.util.List<V1SharedUpload> uploads) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.uploads = java.util.Objects.requireNonNull(uploads, "uploads");
        }

        public V1StcUpdateUploads build() { return new V1StcUpdateUploads(userId, uploads); }
    }
}