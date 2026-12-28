package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUpload(@NonNull String path, @NonNull String fileName, @NonNull UserId userId, @NonNull Long uploadedAt, @NonNull Presence<@NonNull Long> size) {
    public V1SharedUpload {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(fileName, "file_name");
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(uploadedAt, "uploaded_at");
        java.util.Objects.requireNonNull(size, "size");
        if (size.isNull()) throw new IllegalArgumentException("size cannot be null");
    }
    public @Nullable Long sizeOrNull() { return size.orNull(); }
    public @NonNull Long requireSize() { return size.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(path, "path"); obj.put("path", path);
            java.util.Objects.requireNonNull(fileName, "file_name"); obj.put("file_name", fileName);
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(uploadedAt, "uploaded_at"); obj.put("uploaded_at", uploadedAt);
            if (size.isValue()) obj.put("size", size.value());
            else if (size.isNull()) throw new ProtocolException("Unexpected null: size");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUpload fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "path");
        if (obj.isNull("path")) throw new ProtocolException("Unexpected null: path");
        String path = ProtocolJson.requireString(obj, "path");
        ProtocolJson.requireKey(obj, "file_name");
        if (obj.isNull("file_name")) throw new ProtocolException("Unexpected null: file_name");
        String fileName = ProtocolJson.requireString(obj, "file_name");
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "uploaded_at");
        if (obj.isNull("uploaded_at")) throw new ProtocolException("Unexpected null: uploaded_at");
        Long uploadedAt = ProtocolJson.requireLong(obj, "uploaded_at");
        Presence<@NonNull Long> size;
        if (!obj.has("size")) {
            size = Presence.absent();
        } else if (obj.isNull("size")) {
            throw new ProtocolException("Unexpected null: size");
        } else {
            size = Presence.of(ProtocolJson.requireLong(obj, "size"));
        }
        return new V1SharedUpload(path, fileName, userId, uploadedAt, size);
    }
    public static Builder builder(@NonNull String path, @NonNull String fileName, @NonNull UserId userId, @NonNull Long uploadedAt) { return new Builder(path, fileName, userId, uploadedAt); }
    public static final class Builder {
        private @NonNull String path;
        private @NonNull String fileName;
        private @NonNull UserId userId;
        private @NonNull Long uploadedAt;
        private @NonNull Presence<@NonNull Long> size = Presence.absent();
        private Builder(@NonNull String path, @NonNull String fileName, @NonNull UserId userId, @NonNull Long uploadedAt) {
            this.path = java.util.Objects.requireNonNull(path, "path");
            this.fileName = java.util.Objects.requireNonNull(fileName, "file_name");
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.uploadedAt = java.util.Objects.requireNonNull(uploadedAt, "uploaded_at");
        }
        public Builder size(@NonNull Presence<@NonNull Long> size) {
            java.util.Objects.requireNonNull(size, "size");
            if (size.isNull()) throw new IllegalArgumentException("size cannot be null");
            this.size = size;
            return this;
        }
        public Builder size(@Nullable Long size) {
            this.size = size == null ? Presence.absent() : Presence.of(size);
            return this;
        }
        public V1SharedUpload build() { return new V1SharedUpload(path, fileName, userId, uploadedAt, size); }
    }
}