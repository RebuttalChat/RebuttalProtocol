package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageReal(RoomId roomId, Integer idx, String text, String img, String url, Integer height, Integer width, UserId userId, java.util.List<UserId> tags, String type, String userName) {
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
        RoomId roomId = RoomId.of(ProtocolJson.requireUuid(obj, "room_id"));
        ProtocolJson.requireKey(obj, "idx"); Integer idx = obj.isNull("idx") ? null : ProtocolJson.requireInt(obj, "idx");
        String text = ProtocolJson.requireString(obj, "text");
        ProtocolJson.requireKey(obj, "img"); String img = obj.isNull("img") ? null : ProtocolJson.requireString(obj, "img");
        ProtocolJson.requireKey(obj, "url"); String url = obj.isNull("url") ? null : ProtocolJson.requireString(obj, "url");
        ProtocolJson.requireKey(obj, "height"); Integer height = obj.isNull("height") ? null : ProtocolJson.requireInt(obj, "height");
        ProtocolJson.requireKey(obj, "width"); Integer width = obj.isNull("width") ? null : ProtocolJson.requireInt(obj, "width");
        ProtocolJson.requireKey(obj, "user_id"); UserId userId = obj.isNull("user_id") ? null : UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        java.util.List<UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "type"); String type = obj.isNull("type") ? null : ProtocolJson.requireString(obj, "type");
        String userName = ProtocolJson.requireString(obj, "user_name");
        return new V1SharedMessageReal(roomId, idx, text, img, url, height, width, userId, tags, type, userName);
    }
    public static Builder builder(RoomId roomId, Integer idx, String text, String img, String url, Integer height, Integer width, UserId userId, java.util.List<UserId> tags, String type, String userName) { return new Builder(roomId, idx, text, img, url, height, width, userId, tags, type, userName); }
    public static final class Builder {
        private RoomId roomId;
        private Integer idx;
        private String text;
        private String img;
        private String url;
        private Integer height;
        private Integer width;
        private UserId userId;
        private java.util.List<UserId> tags;
        private String type;
        private String userName;
        private Builder(RoomId roomId, Integer idx, String text, String img, String url, Integer height, Integer width, UserId userId, java.util.List<UserId> tags, String type, String userName) {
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