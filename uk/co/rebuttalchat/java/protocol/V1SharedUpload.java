package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUpload(String path, String fileName, UserId userId, Long uploadedAt, Long size) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(path, "path"); obj.put("path", path);
            java.util.Objects.requireNonNull(fileName, "file_name"); obj.put("file_name", fileName);
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(uploadedAt, "uploaded_at"); obj.put("uploaded_at", uploadedAt);
            if (size != null) obj.put("size", size);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUpload fromJson(JSONObject obj) {
        String path = ProtocolJson.requireString(obj, "path");
        String fileName = ProtocolJson.requireString(obj, "file_name");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        Long uploadedAt = ProtocolJson.requireLong(obj, "uploaded_at");
        Long size = ProtocolJson.isAbsentOrNull(obj, "size") ? null : ProtocolJson.requireLong(obj, "size");
        return new V1SharedUpload(path, fileName, userId, uploadedAt, size);
    }
    public static Builder builder(String path, String fileName, UserId userId, Long uploadedAt) { return new Builder(path, fileName, userId, uploadedAt); }
    public static final class Builder {
        private String path;
        private String fileName;
        private UserId userId;
        private Long uploadedAt;
        private Long size;
        private Builder(String path, String fileName, UserId userId, Long uploadedAt) {
            this.path = java.util.Objects.requireNonNull(path, "path");
            this.fileName = java.util.Objects.requireNonNull(fileName, "file_name");
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.uploadedAt = java.util.Objects.requireNonNull(uploadedAt, "uploaded_at");
        }
        public Builder size(Long size) { this.size = size; return this; }
        public V1SharedUpload build() { return new V1SharedUpload(path, fileName, userId, uploadedAt, size); }
    }
}