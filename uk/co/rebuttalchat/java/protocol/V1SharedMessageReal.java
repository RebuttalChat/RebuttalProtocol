package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedMessageReal(@NonNull RoomId roomId, @Nullable Long idx, @NonNull String text, @Nullable String img, @Nullable String url, @Nullable Integer height, @Nullable Integer width, @Nullable UserId userId, java.util.@NonNull List<@NonNull UserId> tags, @Nullable String type, @NonNull String userName) {
    public V1SharedMessageReal {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(tags, "tags");
        java.util.Objects.requireNonNull(userName, "user_name");
    }
    public @NonNull Long requireIdx() { return java.util.Objects.requireNonNull(idx, "idx"); }
    public @NonNull String requireImg() { return java.util.Objects.requireNonNull(img, "img"); }
    public @NonNull String requireUrl() { return java.util.Objects.requireNonNull(url, "url"); }
    public @NonNull Integer requireHeight() { return java.util.Objects.requireNonNull(height, "height"); }
    public @NonNull Integer requireWidth() { return java.util.Objects.requireNonNull(width, "width"); }
    public @NonNull UserId requireUserId() { return java.util.Objects.requireNonNull(userId, "user_id"); }
    public @NonNull String requireType() { return java.util.Objects.requireNonNull(type, "type"); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            obj.put("idx", idx == null ? JSONObject.NULL : idx);
            java.util.Objects.requireNonNull(text, "text"); obj.put("text", text);
            obj.put("img", img == null ? JSONObject.NULL : img);
            obj.put("url", url == null ? JSONObject.NULL : url);
            obj.put("height", height == null ? JSONObject.NULL : height);
            obj.put("width", width == null ? JSONObject.NULL : width);
            obj.put("user_id", userId == null ? JSONObject.NULL : userId.toString());
            java.util.Objects.requireNonNull(tags, "tags"); obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
            obj.put("type", type == null ? JSONObject.NULL : type);
            java.util.Objects.requireNonNull(userName, "user_name"); obj.put("user_name", userName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageReal fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "idx"); Long idx = obj.isNull("idx") ? null : ProtocolJson.requireLong(obj, "idx");
        ProtocolJson.requireKey(obj, "text");
        if (obj.isNull("text")) throw new ProtocolException("Unexpected null: text");
        String text = ProtocolJson.requireString(obj, "text");
        ProtocolJson.requireKey(obj, "img"); String img = obj.isNull("img") ? null : ProtocolJson.requireString(obj, "img");
        ProtocolJson.requireKey(obj, "url"); String url = obj.isNull("url") ? null : ProtocolJson.requireString(obj, "url");
        ProtocolJson.requireKey(obj, "height"); Integer height = obj.isNull("height") ? null : ProtocolJson.requireInt(obj, "height");
        ProtocolJson.requireKey(obj, "width"); Integer width = obj.isNull("width") ? null : ProtocolJson.requireInt(obj, "width");
        ProtocolJson.requireKey(obj, "user_id"); UserId userId = obj.isNull("user_id") ? null : UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "tags");
        if (obj.isNull("tags")) throw new ProtocolException("Unexpected null: tags");
        java.util.List<@NonNull UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "type"); String type = obj.isNull("type") ? null : ProtocolJson.requireString(obj, "type");
        ProtocolJson.requireKey(obj, "user_name");
        if (obj.isNull("user_name")) throw new ProtocolException("Unexpected null: user_name");
        String userName = ProtocolJson.requireString(obj, "user_name");
        return new V1SharedMessageReal(roomId, idx, text, img, url, height, width, userId, tags, type, userName);
    }
    public static Builder builder(@NonNull RoomId roomId, @Nullable Long idx, @NonNull String text, @Nullable String img, @Nullable String url, @Nullable Integer height, @Nullable Integer width, @Nullable UserId userId, java.util.@NonNull List<@NonNull UserId> tags, @Nullable String type, @NonNull String userName) { return new Builder(roomId, idx, text, img, url, height, width, userId, tags, type, userName); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @Nullable Long idx;
        private @NonNull String text;
        private @Nullable String img;
        private @Nullable String url;
        private @Nullable Integer height;
        private @Nullable Integer width;
        private @Nullable UserId userId;
        private java.util.@NonNull List<@NonNull UserId> tags;
        private @Nullable String type;
        private @NonNull String userName;
        private Builder(@NonNull RoomId roomId, @Nullable Long idx, @NonNull String text, @Nullable String img, @Nullable String url, @Nullable Integer height, @Nullable Integer width, @Nullable UserId userId, java.util.@NonNull List<@NonNull UserId> tags, @Nullable String type, @NonNull String userName) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.idx = idx;
            this.text = java.util.Objects.requireNonNull(text, "text");
            this.img = img;
            this.url = url;
            this.height = height;
            this.width = width;
            this.userId = userId;
            this.tags = java.util.Objects.requireNonNull(tags, "tags");
            this.type = type;
            this.userName = java.util.Objects.requireNonNull(userName, "user_name");
        }

        public V1SharedMessageReal build() { return new V1SharedMessageReal(roomId, idx, text, img, url, height, width, userId, tags, type, userName); }
    }
}