package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUpload(String path, String thumbnail, String mimeType, String fileName, UserId userId, Long uploadedAt, Long size, Integer duration) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(path, "path"); obj.put("path", path);
            if (thumbnail != null) obj.put("thumbnail", thumbnail);
            java.util.Objects.requireNonNull(mimeType, "mime_type"); obj.put("mime_type", mimeType);
            java.util.Objects.requireNonNull(fileName, "file_name"); obj.put("file_name", fileName);
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(uploadedAt, "uploaded_at"); obj.put("uploaded_at", uploadedAt);
            if (size != null) obj.put("size", size);
            if (duration != null) obj.put("duration", duration);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUpload fromJson(JSONObject obj) {
        String path = ProtocolJson.requireString(obj, "path");
        String thumbnail = ProtocolJson.isAbsentOrNull(obj, "thumbnail") ? null : ProtocolJson.requireString(obj, "thumbnail");
        String mimeType = ProtocolJson.requireString(obj, "mime_type");
        String fileName = ProtocolJson.requireString(obj, "file_name");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        Long uploadedAt = ProtocolJson.requireLong(obj, "uploaded_at");
        Long size = ProtocolJson.isAbsentOrNull(obj, "size") ? null : ProtocolJson.requireLong(obj, "size");
        Integer duration = ProtocolJson.isAbsentOrNull(obj, "duration") ? null : ProtocolJson.requireInt(obj, "duration");
        return new V1SharedUpload(path, thumbnail, mimeType, fileName, userId, uploadedAt, size, duration);
    }
    public static Builder builder(String path, String mimeType, String fileName, UserId userId, Long uploadedAt) { return new Builder(path, mimeType, fileName, userId, uploadedAt); }
    public static final class Builder {
        private String path;
        private String thumbnail;
        private String mimeType;
        private String fileName;
        private UserId userId;
        private Long uploadedAt;
        private Long size;
        private Integer duration;
        private Builder(String path, String mimeType, String fileName, UserId userId, Long uploadedAt) {
            this.path = java.util.Objects.requireNonNull(path, "path");
            this.mimeType = java.util.Objects.requireNonNull(mimeType, "mime_type");
            this.fileName = java.util.Objects.requireNonNull(fileName, "file_name");
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.uploadedAt = java.util.Objects.requireNonNull(uploadedAt, "uploaded_at");
        }
        public Builder thumbnail(String thumbnail) { this.thumbnail = thumbnail; return this; }
        public Builder size(Long size) { this.size = size; return this; }
        public Builder duration(Integer duration) { this.duration = duration; return this; }
        public V1SharedUpload build() { return new V1SharedUpload(path, thumbnail, mimeType, fileName, userId, uploadedAt, size, duration); }
    }
}