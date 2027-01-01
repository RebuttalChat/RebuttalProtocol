package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedMessageReal(@NonNull V1SharedMessageReference ref, @NonNull String text, java.util.@NonNull List<@NonNull String> url, @Nullable UserId userId, java.util.@NonNull List<@NonNull UserId> tags, java.util.@NonNull List<@NonNull V1SharedUpload> attachment, java.util.@NonNull List<@NonNull V1SharedMessageReference> reply, @NonNull V1SharedReacts reacts, @Nullable String type, @NonNull String userName, @NonNull String img, @NonNull Long createdAt, @Nullable Long editedAt) {
    public V1SharedMessageReal {
        java.util.Objects.requireNonNull(ref, "ref");
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(url, "url");
        java.util.Objects.requireNonNull(tags, "tags");
        java.util.Objects.requireNonNull(attachment, "attachment");
        java.util.Objects.requireNonNull(reply, "reply");
        java.util.Objects.requireNonNull(reacts, "reacts");
        java.util.Objects.requireNonNull(userName, "user_name");
        java.util.Objects.requireNonNull(img, "img");
        java.util.Objects.requireNonNull(createdAt, "created_at");
    }
    public @NonNull UserId requireUserId() { return java.util.Objects.requireNonNull(userId, "user_id"); }
    public @NonNull String requireType() { return java.util.Objects.requireNonNull(type, "type"); }
    public @NonNull Long requireEditedAt() { return java.util.Objects.requireNonNull(editedAt, "edited_at"); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            java.util.Objects.requireNonNull(text, "text"); obj.put("text", ProtocolJson.encodeAny(text));
            java.util.Objects.requireNonNull(url, "url"); obj.put("url", ProtocolJson.toJsonArray(url, item -> ProtocolJson.encodeAny(item)));
            obj.put("user_id", userId == null ? JSONObject.NULL : userId.toString());
            java.util.Objects.requireNonNull(tags, "tags"); obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
            java.util.Objects.requireNonNull(attachment, "attachment"); obj.put("attachment", ProtocolJson.toJsonArray(attachment, item -> item.toJson()));
            java.util.Objects.requireNonNull(reply, "reply"); obj.put("reply", ProtocolJson.toJsonArray(reply, item -> item.toJson()));
            java.util.Objects.requireNonNull(reacts, "reacts"); obj.put("reacts", reacts.toJson());
            obj.put("type", type == null ? JSONObject.NULL : ProtocolJson.encodeAny(type));
            java.util.Objects.requireNonNull(userName, "user_name"); obj.put("user_name", ProtocolJson.encodeAny(userName));
            java.util.Objects.requireNonNull(img, "img"); obj.put("img", ProtocolJson.encodeAny(img));
            java.util.Objects.requireNonNull(createdAt, "created_at"); obj.put("created_at", ProtocolJson.encodeAny(createdAt));
            obj.put("edited_at", editedAt == null ? JSONObject.NULL : ProtocolJson.encodeAny(editedAt));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageReal fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "ref");
        if (obj.isNull("ref")) throw new ProtocolException("Unexpected null: ref");
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        ProtocolJson.requireKey(obj, "text");
        if (obj.isNull("text")) throw new ProtocolException("Unexpected null: text");
        String text = ProtocolJson.requireString(obj, "text");
        ProtocolJson.requireKey(obj, "url");
        if (obj.isNull("url")) throw new ProtocolException("Unexpected null: url");
        java.util.List<@NonNull String> url = ProtocolJson.requireList(obj, "url", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        ProtocolJson.requireKey(obj, "user_id"); UserId userId = obj.isNull("user_id") ? null : UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "tags");
        if (obj.isNull("tags")) throw new ProtocolException("Unexpected null: tags");
        java.util.List<@NonNull UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "attachment");
        if (obj.isNull("attachment")) throw new ProtocolException("Unexpected null: attachment");
        java.util.List<@NonNull V1SharedUpload> attachment = ProtocolJson.requireList(obj, "attachment", (arr, i) -> V1SharedUpload.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "reply");
        if (obj.isNull("reply")) throw new ProtocolException("Unexpected null: reply");
        java.util.List<@NonNull V1SharedMessageReference> reply = ProtocolJson.requireList(obj, "reply", (arr, i) -> V1SharedMessageReference.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        ProtocolJson.requireKey(obj, "reacts");
        if (obj.isNull("reacts")) throw new ProtocolException("Unexpected null: reacts");
        V1SharedReacts reacts = V1SharedReacts.fromJson(ProtocolJson.requireObject(obj, "reacts"));
        ProtocolJson.requireKey(obj, "type"); String type = obj.isNull("type") ? null : ProtocolJson.requireString(obj, "type");
        ProtocolJson.requireKey(obj, "user_name");
        if (obj.isNull("user_name")) throw new ProtocolException("Unexpected null: user_name");
        String userName = ProtocolJson.requireString(obj, "user_name");
        ProtocolJson.requireKey(obj, "img");
        if (obj.isNull("img")) throw new ProtocolException("Unexpected null: img");
        String img = ProtocolJson.requireString(obj, "img");
        ProtocolJson.requireKey(obj, "created_at");
        if (obj.isNull("created_at")) throw new ProtocolException("Unexpected null: created_at");
        Long createdAt = ProtocolJson.requireLong(obj, "created_at");
        ProtocolJson.requireKey(obj, "edited_at"); Long editedAt = obj.isNull("edited_at") ? null : ProtocolJson.requireLong(obj, "edited_at");
        return new V1SharedMessageReal(ref, text, url, userId, tags, attachment, reply, reacts, type, userName, img, createdAt, editedAt);
    }
    public static Builder builder(@NonNull V1SharedMessageReference ref, @NonNull String text, java.util.@NonNull List<@NonNull String> url, @Nullable UserId userId, java.util.@NonNull List<@NonNull UserId> tags, java.util.@NonNull List<@NonNull V1SharedUpload> attachment, java.util.@NonNull List<@NonNull V1SharedMessageReference> reply, @NonNull V1SharedReacts reacts, @Nullable String type, @NonNull String userName, @NonNull String img, @NonNull Long createdAt, @Nullable Long editedAt) { return new Builder(ref, text, url, userId, tags, attachment, reply, reacts, type, userName, img, createdAt, editedAt); }
    public static final class Builder {
        private @NonNull V1SharedMessageReference ref;
        private @NonNull String text;
        private java.util.@NonNull List<@NonNull String> url;
        private @Nullable UserId userId;
        private java.util.@NonNull List<@NonNull UserId> tags;
        private java.util.@NonNull List<@NonNull V1SharedUpload> attachment;
        private java.util.@NonNull List<@NonNull V1SharedMessageReference> reply;
        private @NonNull V1SharedReacts reacts;
        private @Nullable String type;
        private @NonNull String userName;
        private @NonNull String img;
        private @NonNull Long createdAt;
        private @Nullable Long editedAt;
        private Builder(@NonNull V1SharedMessageReference ref, @NonNull String text, java.util.@NonNull List<@NonNull String> url, @Nullable UserId userId, java.util.@NonNull List<@NonNull UserId> tags, java.util.@NonNull List<@NonNull V1SharedUpload> attachment, java.util.@NonNull List<@NonNull V1SharedMessageReference> reply, @NonNull V1SharedReacts reacts, @Nullable String type, @NonNull String userName, @NonNull String img, @NonNull Long createdAt, @Nullable Long editedAt) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
            this.text = java.util.Objects.requireNonNull(text, "text");
            this.url = java.util.Objects.requireNonNull(url, "url");
            this.userId = userId;
            this.tags = java.util.Objects.requireNonNull(tags, "tags");
            this.attachment = java.util.Objects.requireNonNull(attachment, "attachment");
            this.reply = java.util.Objects.requireNonNull(reply, "reply");
            this.reacts = java.util.Objects.requireNonNull(reacts, "reacts");
            this.type = type;
            this.userName = java.util.Objects.requireNonNull(userName, "user_name");
            this.img = java.util.Objects.requireNonNull(img, "img");
            this.createdAt = java.util.Objects.requireNonNull(createdAt, "created_at");
            this.editedAt = editedAt;
        }

        public V1SharedMessageReal build() { return new V1SharedMessageReal(ref, text, url, userId, tags, attachment, reply, reacts, type, userName, img, createdAt, editedAt); }
    }
}