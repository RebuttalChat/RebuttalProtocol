package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageUpdate(RoomId roomId, Integer idx, String text, String img, String url, Integer width, Integer height, UserId userId, java.util.List<UserId> tags, String type, String userName) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(roomId, "room_id"); obj.put("room_id", roomId.toString());
            java.util.Objects.requireNonNull(idx, "idx"); obj.put("idx", idx);
            if (text != null) obj.put("text", text);
            if (img != null) obj.put("img", img);
            if (url != null) obj.put("url", url);
            if (width != null) obj.put("width", width);
            if (height != null) obj.put("height", height);
            if (userId != null) obj.put("user_id", userId.toString());
            if (tags != null) obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
            if (type != null) obj.put("type", type);
            if (userName != null) obj.put("user_name", userName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageUpdate fromJson(JSONObject obj) {
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        Integer idx = ProtocolJson.requireInt(obj, "idx");
        String text = ProtocolJson.isAbsentOrNull(obj, "text") ? null : ProtocolJson.requireString(obj, "text");
        String img = ProtocolJson.isAbsentOrNull(obj, "img") ? null : ProtocolJson.requireString(obj, "img");
        String url = ProtocolJson.isAbsentOrNull(obj, "url") ? null : ProtocolJson.requireString(obj, "url");
        Integer width = ProtocolJson.isAbsentOrNull(obj, "width") ? null : ProtocolJson.requireInt(obj, "width");
        Integer height = ProtocolJson.isAbsentOrNull(obj, "height") ? null : ProtocolJson.requireInt(obj, "height");
        UserId userId = ProtocolJson.isAbsentOrNull(obj, "user_id") ? null : UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        java.util.List<UserId> tags = ProtocolJson.isAbsentOrNull(obj, "tags") ? null : ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        String type = ProtocolJson.isAbsentOrNull(obj, "type") ? null : ProtocolJson.requireString(obj, "type");
        String userName = ProtocolJson.isAbsentOrNull(obj, "user_name") ? null : ProtocolJson.requireString(obj, "user_name");
        return new V1SharedMessageUpdate(roomId, idx, text, img, url, width, height, userId, tags, type, userName);
    }
    public static Builder builder(RoomId roomId, Integer idx) { return new Builder(roomId, idx); }
    public static final class Builder {
        private RoomId roomId;
        private Integer idx;
        private String text;
        private String img;
        private String url;
        private Integer width;
        private Integer height;
        private UserId userId;
        private java.util.List<UserId> tags;
        private String type;
        private String userName;
        private Builder(RoomId roomId, Integer idx) {
            this.roomId = java.util.Objects.requireNonNull(roomId, "room_id");
            this.idx = java.util.Objects.requireNonNull(idx, "idx");
        }
        public Builder text(String text) { this.text = text; return this; }
        public Builder img(String img) { this.img = img; return this; }
        public Builder url(String url) { this.url = url; return this; }
        public Builder width(Integer width) { this.width = width; return this; }
        public Builder height(Integer height) { this.height = height; return this; }
        public Builder userId(UserId userId) { this.userId = userId; return this; }
        public Builder tags(java.util.List<UserId> tags) { this.tags = tags; return this; }
        public Builder type(String type) { this.type = type; return this; }
        public Builder userName(String userName) { this.userName = userName; return this; }
        public V1SharedMessageUpdate build() { return new V1SharedMessageUpdate(roomId, idx, text, img, url, width, height, userId, tags, type, userName); }
    }
}