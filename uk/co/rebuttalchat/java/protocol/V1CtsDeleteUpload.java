package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsDeleteUpload(@NonNull String path, @NonNull Presence<@NonNull UserId> userId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsDeleteUpload {
        java.util.Objects.requireNonNull(path, "path");
        java.util.Objects.requireNonNull(userId, "user_id");
        if (userId.isNull()) throw new IllegalArgumentException("user_id cannot be null");
    }
    public @Nullable UserId userIdOrNull() { return userId.orNull(); }
    public @NonNull UserId requireUserId() { return userId.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "delete_upload");
            java.util.Objects.requireNonNull(path, "path"); obj.put("path", ProtocolJson.encodeAny(path));
            if (userId.isValue()) obj.put("user_id", userId.value().toString());
            else if (userId.isNull()) throw new ProtocolException("Unexpected null: user_id");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsDeleteUpload fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "path");
        if (obj.isNull("path")) throw new ProtocolException("Unexpected null: path");
        String path = ProtocolJson.requireString(obj, "path");
        Presence<@NonNull UserId> userId;
        if (!obj.has("user_id")) {
            userId = Presence.absent();
        } else if (obj.isNull("user_id")) {
            throw new ProtocolException("Unexpected null: user_id");
        } else {
            userId = Presence.of(UserId.of(ProtocolJson.requireUuid(obj, "user_id")));
        }
        return new V1CtsDeleteUpload(path, userId);
    }
    public static Builder builder(@NonNull String path) { return new Builder(path); }
    public static final class Builder {
        private @NonNull String path;
        private @NonNull Presence<@NonNull UserId> userId = Presence.absent();
        private Builder(@NonNull String path) {
            this.path = java.util.Objects.requireNonNull(path, "path");
        }
        public Builder userId(@NonNull Presence<@NonNull UserId> userId) {
            java.util.Objects.requireNonNull(userId, "user_id");
            if (userId.isNull()) throw new IllegalArgumentException("user_id cannot be null");
            this.userId = userId;
            return this;
        }
        public Builder userId(@Nullable UserId userId) {
            this.userId = userId == null ? Presence.absent() : Presence.of(userId);
            return this;
        }
        public V1CtsDeleteUpload build() { return new V1CtsDeleteUpload(path, userId); }
    }
}