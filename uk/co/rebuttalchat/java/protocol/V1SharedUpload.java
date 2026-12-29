package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUpload(@NonNull String path, @NonNull Presence<@NonNull String> thumbnail, @NonNull String mimeType, @NonNull String fileName, @NonNull UserId userId, @NonNull Long uploadedAt, @NonNull Presence<@NonNull Long> size, @NonNull Presence<@NonNull Double> duration) {
    public V1SharedUpload {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(thumbnail, "thumbnail");
        if (thumbnail.isNull()) throw new IllegalArgumentException("thumbnail cannot be null");
        java.util.Objects.requireNonNull(mimeType, "mime_type");
        java.util.Objects.requireNonNull(fileName, "file_name");
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(uploadedAt, "uploaded_at");
        java.util.Objects.requireNonNull(size, "size");
        if (size.isNull()) throw new IllegalArgumentException("size cannot be null");
        java.util.Objects.requireNonNull(duration, "duration");
        if (duration.isNull()) throw new IllegalArgumentException("duration cannot be null");
    }
    public @Nullable String thumbnailOrNull() { return thumbnail.orNull(); }
    public @NonNull String requireThumbnail() { return thumbnail.requireValue(); }
    public @Nullable Long sizeOrNull() { return size.orNull(); }
    public @NonNull Long requireSize() { return size.requireValue(); }
    public @Nullable Double durationOrNull() { return duration.orNull(); }
    public @NonNull Double requireDuration() { return duration.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(path, "path"); obj.put("path", ProtocolJson.encodeAny(path));
            if (thumbnail.isValue()) obj.put("thumbnail", ProtocolJson.encodeAny(thumbnail.value()));
            else if (thumbnail.isNull()) throw new ProtocolException("Unexpected null: thumbnail");
            java.util.Objects.requireNonNull(mimeType, "mime_type"); obj.put("mime_type", ProtocolJson.encodeAny(mimeType));
            java.util.Objects.requireNonNull(fileName, "file_name"); obj.put("file_name", ProtocolJson.encodeAny(fileName));
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(uploadedAt, "uploaded_at"); obj.put("uploaded_at", ProtocolJson.encodeAny(uploadedAt));
            if (size.isValue()) obj.put("size", ProtocolJson.encodeAny(size.value()));
            else if (size.isNull()) throw new ProtocolException("Unexpected null: size");
            if (duration.isValue()) obj.put("duration", ProtocolJson.encodeAny(duration.value()));
            else if (duration.isNull()) throw new ProtocolException("Unexpected null: duration");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUpload fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "path");
        if (obj.isNull("path")) throw new ProtocolException("Unexpected null: path");
        String path = ProtocolJson.requireString(obj, "path");
        Presence<@NonNull String> thumbnail;
        if (!obj.has("thumbnail")) {
            thumbnail = Presence.absent();
        } else if (obj.isNull("thumbnail")) {
            throw new ProtocolException("Unexpected null: thumbnail");
        } else {
            thumbnail = Presence.of(ProtocolJson.requireString(obj, "thumbnail"));
        }
        ProtocolJson.requireKey(obj, "mime_type");
        if (obj.isNull("mime_type")) throw new ProtocolException("Unexpected null: mime_type");
        String mimeType = ProtocolJson.requireString(obj, "mime_type");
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
        Presence<@NonNull Double> duration;
        if (!obj.has("duration")) {
            duration = Presence.absent();
        } else if (obj.isNull("duration")) {
            throw new ProtocolException("Unexpected null: duration");
        } else {
            duration = Presence.of(ProtocolJson.requireDouble(obj, "duration"));
        }
        return new V1SharedUpload(path, thumbnail, mimeType, fileName, userId, uploadedAt, size, duration);
    }
    public static Builder builder(@NonNull String path, @NonNull String mimeType, @NonNull String fileName, @NonNull UserId userId, @NonNull Long uploadedAt) { return new Builder(path, mimeType, fileName, userId, uploadedAt); }
    public static final class Builder {
        private @NonNull String path;
        private @NonNull Presence<@NonNull String> thumbnail = Presence.absent();
        private @NonNull String mimeType;
        private @NonNull String fileName;
        private @NonNull UserId userId;
        private @NonNull Long uploadedAt;
        private @NonNull Presence<@NonNull Long> size = Presence.absent();
        private @NonNull Presence<@NonNull Double> duration = Presence.absent();
        private Builder(@NonNull String path, @NonNull String mimeType, @NonNull String fileName, @NonNull UserId userId, @NonNull Long uploadedAt) {
            this.path = java.util.Objects.requireNonNull(path, "path");
            this.mimeType = java.util.Objects.requireNonNull(mimeType, "mime_type");
            this.fileName = java.util.Objects.requireNonNull(fileName, "file_name");
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.uploadedAt = java.util.Objects.requireNonNull(uploadedAt, "uploaded_at");
        }
        public Builder thumbnail(@NonNull Presence<@NonNull String> thumbnail) {
            java.util.Objects.requireNonNull(thumbnail, "thumbnail");
            if (thumbnail.isNull()) throw new IllegalArgumentException("thumbnail cannot be null");
            this.thumbnail = thumbnail;
            return this;
        }
        public Builder thumbnail(@Nullable String thumbnail) {
            this.thumbnail = thumbnail == null ? Presence.absent() : Presence.of(thumbnail);
            return this;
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
        public Builder duration(@NonNull Presence<@NonNull Double> duration) {
            java.util.Objects.requireNonNull(duration, "duration");
            if (duration.isNull()) throw new IllegalArgumentException("duration cannot be null");
            this.duration = duration;
            return this;
        }
        public Builder duration(@Nullable Double duration) {
            this.duration = duration == null ? Presence.absent() : Presence.of(duration);
            return this;
        }
        public V1SharedUpload build() { return new V1SharedUpload(path, thumbnail, mimeType, fileName, userId, uploadedAt, size, duration); }
    }
}