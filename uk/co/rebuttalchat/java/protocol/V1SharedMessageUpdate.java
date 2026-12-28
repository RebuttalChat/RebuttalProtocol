package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedMessageUpdate(@NonNull RoomId roomId, @NonNull Long idx, @NonNull Presence<@NonNull String> text, @NonNull Presence<@NonNull String> img, @NonNull Presence<@NonNull String> url, @NonNull Presence<@NonNull Integer> width, @NonNull Presence<@NonNull Integer> height, @NonNull Presence<@NonNull UserId> userId, @NonNull Presence<java.util.@NonNull List<@NonNull UserId>> tags, @NonNull Presence<@NonNull String> type, @NonNull Presence<@NonNull String> userName) {
    public V1SharedMessageUpdate {
        java.util.Objects.requireNonNull(roomId, "room_id");
        java.util.Objects.requireNonNull(idx, "idx");
        java.util.Objects.requireNonNull(text, "text");
        if (text.isNull()) throw new IllegalArgumentException("text cannot be null");
        java.util.Objects.requireNonNull(img, "img");
        if (img.isNull()) throw new IllegalArgumentException("img cannot be null");
        java.util.Objects.requireNonNull(url, "url");
        if (url.isNull()) throw new IllegalArgumentException("url cannot be null");
        java.util.Objects.requireNonNull(width, "width");
        if (width.isNull()) throw new IllegalArgumentException("width cannot be null");
        java.util.Objects.requireNonNull(height, "height");
        if (height.isNull()) throw new IllegalArgumentException("height cannot be null");
        java.util.Objects.requireNonNull(userId, "user_id");
        if (userId.isNull()) throw new IllegalArgumentException("user_id cannot be null");
        java.util.Objects.requireNonNull(tags, "tags");
        if (tags.isNull()) throw new IllegalArgumentException("tags cannot be null");
        java.util.Objects.requireNonNull(type, "type");
        if (type.isNull()) throw new IllegalArgumentException("type cannot be null");
        java.util.Objects.requireNonNull(userName, "user_name");
        if (userName.isNull()) throw new IllegalArgumentException("user_name cannot be null");
    }
    public @Nullable String textOrNull() { return text.orNull(); }
    public @NonNull String requireText() { return text.requireValue(); }
    public @Nullable String imgOrNull() { return img.orNull(); }
    public @NonNull String requireImg() { return img.requireValue(); }
    public @Nullable String urlOrNull() { return url.orNull(); }
    public @NonNull String requireUrl() { return url.requireValue(); }
    public @Nullable Integer widthOrNull() { return width.orNull(); }
    public @NonNull Integer requireWidth() { return width.requireValue(); }
    public @Nullable Integer heightOrNull() { return height.orNull(); }
    public @NonNull Integer requireHeight() { return height.requireValue(); }
    public @Nullable UserId userIdOrNull() { return userId.orNull(); }
    public @NonNull UserId requireUserId() { return userId.requireValue(); }
    public java.util.@Nullable List<@NonNull UserId> tagsOrNull() { return tags.orNull(); }
    public java.util.@NonNull List<@NonNull UserId> requireTags() { return tags.requireValue(); }
    public @Nullable String typeOrNull() { return type.orNull(); }
    public @NonNull String requireType() { return type.requireValue(); }
    public @Nullable String userNameOrNull() { return userName.orNull(); }
    public @NonNull String requireUserName() { return userName.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(idx, "idx"); obj.put("idx", idx);
            if (text.isValue()) obj.put("text", text.value());
            else if (text.isNull()) throw new ProtocolException("Unexpected null: text");
            if (img.isValue()) obj.put("img", img.value());
            else if (img.isNull()) throw new ProtocolException("Unexpected null: img");
            if (url.isValue()) obj.put("url", url.value());
            else if (url.isNull()) throw new ProtocolException("Unexpected null: url");
            if (width.isValue()) obj.put("width", width.value());
            else if (width.isNull()) throw new ProtocolException("Unexpected null: width");
            if (height.isValue()) obj.put("height", height.value());
            else if (height.isNull()) throw new ProtocolException("Unexpected null: height");
            if (userId.isValue()) obj.put("user_id", userId.value().toString());
            else if (userId.isNull()) throw new ProtocolException("Unexpected null: user_id");
            if (tags.isValue()) obj.put("tags", ProtocolJson.toJsonArray(tags.value(), item -> item.toString()));
            else if (tags.isNull()) throw new ProtocolException("Unexpected null: tags");
            if (type.isValue()) obj.put("type", type.value());
            else if (type.isNull()) throw new ProtocolException("Unexpected null: type");
            if (userName.isValue()) obj.put("user_name", userName.value());
            else if (userName.isNull()) throw new ProtocolException("Unexpected null: user_name");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageUpdate fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "room_id");
        if (obj.isNull("room_id")) throw new ProtocolException("Unexpected null: room_id");
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "idx");
        if (obj.isNull("idx")) throw new ProtocolException("Unexpected null: idx");
        Long idx = ProtocolJson.requireLong(obj, "idx");
        Presence<@NonNull String> text;
        if (!obj.has("text")) {
            text = Presence.absent();
        } else if (obj.isNull("text")) {
            throw new ProtocolException("Unexpected null: text");
        } else {
            text = Presence.of(ProtocolJson.requireString(obj, "text"));
        }
        Presence<@NonNull String> img;
        if (!obj.has("img")) {
            img = Presence.absent();
        } else if (obj.isNull("img")) {
            throw new ProtocolException("Unexpected null: img");
        } else {
            img = Presence.of(ProtocolJson.requireString(obj, "img"));
        }
        Presence<@NonNull String> url;
        if (!obj.has("url")) {
            url = Presence.absent();
        } else if (obj.isNull("url")) {
            throw new ProtocolException("Unexpected null: url");
        } else {
            url = Presence.of(ProtocolJson.requireString(obj, "url"));
        }
        Presence<@NonNull Integer> width;
        if (!obj.has("width")) {
            width = Presence.absent();
        } else if (obj.isNull("width")) {
            throw new ProtocolException("Unexpected null: width");
        } else {
            width = Presence.of(ProtocolJson.requireInt(obj, "width"));
        }
        Presence<@NonNull Integer> height;
        if (!obj.has("height")) {
            height = Presence.absent();
        } else if (obj.isNull("height")) {
            throw new ProtocolException("Unexpected null: height");
        } else {
            height = Presence.of(ProtocolJson.requireInt(obj, "height"));
        }
        Presence<@NonNull UserId> userId;
        if (!obj.has("user_id")) {
            userId = Presence.absent();
        } else if (obj.isNull("user_id")) {
            throw new ProtocolException("Unexpected null: user_id");
        } else {
            userId = Presence.of(UserId.of(ProtocolJson.requireUuid(obj, "user_id")));
        }
        Presence<java.util.@NonNull List<@NonNull UserId>> tags;
        if (!obj.has("tags")) {
            tags = Presence.absent();
        } else if (obj.isNull("tags")) {
            throw new ProtocolException("Unexpected null: tags");
        } else {
            tags = Presence.of(ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i))));
        }
        Presence<@NonNull String> type;
        if (!obj.has("type")) {
            type = Presence.absent();
        } else if (obj.isNull("type")) {
            throw new ProtocolException("Unexpected null: type");
        } else {
            type = Presence.of(ProtocolJson.requireString(obj, "type"));
        }
        Presence<@NonNull String> userName;
        if (!obj.has("user_name")) {
            userName = Presence.absent();
        } else if (obj.isNull("user_name")) {
            throw new ProtocolException("Unexpected null: user_name");
        } else {
            userName = Presence.of(ProtocolJson.requireString(obj, "user_name"));
        }
        return new V1SharedMessageUpdate(roomId, idx, text, img, url, width, height, userId, tags, type, userName);
    }
    public static Builder builder(@NonNull RoomId roomId, @NonNull Long idx) { return new Builder(roomId, idx); }
    public static final class Builder {
        private @NonNull RoomId roomId;
        private @NonNull Long idx;
        private @NonNull Presence<@NonNull String> text = Presence.absent();
        private @NonNull Presence<@NonNull String> img = Presence.absent();
        private @NonNull Presence<@NonNull String> url = Presence.absent();
        private @NonNull Presence<@NonNull Integer> width = Presence.absent();
        private @NonNull Presence<@NonNull Integer> height = Presence.absent();
        private @NonNull Presence<@NonNull UserId> userId = Presence.absent();
        private @NonNull Presence<java.util.@NonNull List<@NonNull UserId>> tags = Presence.absent();
        private @NonNull Presence<@NonNull String> type = Presence.absent();
        private @NonNull Presence<@NonNull String> userName = Presence.absent();
        private Builder(@NonNull RoomId roomId, @NonNull Long idx) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.idx = java.util.Objects.requireNonNull(idx, "idx");
        }
        public Builder text(@NonNull Presence<@NonNull String> text) {
            java.util.Objects.requireNonNull(text, "text");
            if (text.isNull()) throw new IllegalArgumentException("text cannot be null");
            this.text = text;
            return this;
        }
        public Builder text(@Nullable String text) {
            this.text = text == null ? Presence.absent() : Presence.of(text);
            return this;
        }
        public Builder img(@NonNull Presence<@NonNull String> img) {
            java.util.Objects.requireNonNull(img, "img");
            if (img.isNull()) throw new IllegalArgumentException("img cannot be null");
            this.img = img;
            return this;
        }
        public Builder img(@Nullable String img) {
            this.img = img == null ? Presence.absent() : Presence.of(img);
            return this;
        }
        public Builder url(@NonNull Presence<@NonNull String> url) {
            java.util.Objects.requireNonNull(url, "url");
            if (url.isNull()) throw new IllegalArgumentException("url cannot be null");
            this.url = url;
            return this;
        }
        public Builder url(@Nullable String url) {
            this.url = url == null ? Presence.absent() : Presence.of(url);
            return this;
        }
        public Builder width(@NonNull Presence<@NonNull Integer> width) {
            java.util.Objects.requireNonNull(width, "width");
            if (width.isNull()) throw new IllegalArgumentException("width cannot be null");
            this.width = width;
            return this;
        }
        public Builder width(@Nullable Integer width) {
            this.width = width == null ? Presence.absent() : Presence.of(width);
            return this;
        }
        public Builder height(@NonNull Presence<@NonNull Integer> height) {
            java.util.Objects.requireNonNull(height, "height");
            if (height.isNull()) throw new IllegalArgumentException("height cannot be null");
            this.height = height;
            return this;
        }
        public Builder height(@Nullable Integer height) {
            this.height = height == null ? Presence.absent() : Presence.of(height);
            return this;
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
        public Builder tags(@NonNull Presence<java.util.@NonNull List<@NonNull UserId>> tags) {
            java.util.Objects.requireNonNull(tags, "tags");
            if (tags.isNull()) throw new IllegalArgumentException("tags cannot be null");
            this.tags = tags;
            return this;
        }
        public Builder tags(java.util.@Nullable List<@NonNull UserId> tags) {
            this.tags = tags == null ? Presence.absent() : Presence.of(tags);
            return this;
        }
        public Builder type(@NonNull Presence<@NonNull String> type) {
            java.util.Objects.requireNonNull(type, "type");
            if (type.isNull()) throw new IllegalArgumentException("type cannot be null");
            this.type = type;
            return this;
        }
        public Builder type(@Nullable String type) {
            this.type = type == null ? Presence.absent() : Presence.of(type);
            return this;
        }
        public Builder userName(@NonNull Presence<@NonNull String> userName) {
            java.util.Objects.requireNonNull(userName, "user_name");
            if (userName.isNull()) throw new IllegalArgumentException("user_name cannot be null");
            this.userName = userName;
            return this;
        }
        public Builder userName(@Nullable String userName) {
            this.userName = userName == null ? Presence.absent() : Presence.of(userName);
            return this;
        }
        public V1SharedMessageUpdate build() { return new V1SharedMessageUpdate(roomId, idx, text, img, url, width, height, userId, tags, type, userName); }
    }
}