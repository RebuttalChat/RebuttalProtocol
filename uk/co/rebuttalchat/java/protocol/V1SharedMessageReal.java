package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageReal(V1SharedMessageReference ref, String text, java.util.List<String> url, UserId userId, java.util.List<UserId> tags, java.util.List<V1SharedMessageAttachment> attachment, java.util.List<V1SharedMessageReference> reply, V1Reacts reacts, String type, String userName, String img, Integer createdAt, Integer editedAt) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            java.util.Objects.requireNonNull(text, "text"); obj.put("text", text);
            java.util.Objects.requireNonNull(url, "url"); obj.put("url", ProtocolJson.toJsonArray(url, item -> item));
            obj.put("user_id", userId == null ? JSONObject.NULL : userId.toString());
            java.util.Objects.requireNonNull(tags, "tags"); obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
            java.util.Objects.requireNonNull(attachment, "attachment"); obj.put("attachment", ProtocolJson.toJsonArray(attachment, item -> item.toJson()));
            java.util.Objects.requireNonNull(reply, "reply"); obj.put("reply", ProtocolJson.toJsonArray(reply, item -> item.toJson()));
            java.util.Objects.requireNonNull(reacts, "reacts"); obj.put("reacts", reacts.toJson());
            obj.put("type", type == null ? JSONObject.NULL : type);
            java.util.Objects.requireNonNull(userName, "user_name"); obj.put("user_name", userName);
            java.util.Objects.requireNonNull(img, "img"); obj.put("img", img);
            java.util.Objects.requireNonNull(createdAt, "created_at"); obj.put("created_at", createdAt);
            obj.put("edited_at", editedAt == null ? JSONObject.NULL : editedAt);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageReal fromJson(JSONObject obj) {
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        String text = ProtocolJson.requireString(obj, "text");
        java.util.List<String> url = ProtocolJson.requireList(obj, "url", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        ProtocolJson.requireKey(obj, "user_id"); UserId userId = obj.isNull("user_id") ? null : UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        java.util.List<UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        java.util.List<V1SharedMessageAttachment> attachment = ProtocolJson.requireList(obj, "attachment", (arr, i) -> V1SharedMessageAttachment.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        java.util.List<V1SharedMessageReference> reply = ProtocolJson.requireList(obj, "reply", (arr, i) -> V1SharedMessageReference.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        V1Reacts reacts = V1Reacts.fromJson(ProtocolJson.requireObject(obj, "reacts"));
        ProtocolJson.requireKey(obj, "type"); String type = obj.isNull("type") ? null : ProtocolJson.requireString(obj, "type");
        String userName = ProtocolJson.requireString(obj, "user_name");
        String img = ProtocolJson.requireString(obj, "img");
        Integer createdAt = ProtocolJson.requireInt(obj, "created_at");
        ProtocolJson.requireKey(obj, "edited_at"); Integer editedAt = obj.isNull("edited_at") ? null : ProtocolJson.requireInt(obj, "edited_at");
        return new V1SharedMessageReal(ref, text, url, userId, tags, attachment, reply, reacts, type, userName, img, createdAt, editedAt);
    }
    public static Builder builder(V1SharedMessageReference ref, String text, java.util.List<String> url, UserId userId, java.util.List<UserId> tags, java.util.List<V1SharedMessageAttachment> attachment, java.util.List<V1SharedMessageReference> reply, V1Reacts reacts, String type, String userName, String img, Integer createdAt, Integer editedAt) { return new Builder(ref, text, url, userId, tags, attachment, reply, reacts, type, userName, img, createdAt, editedAt); }
    public static final class Builder {
        private V1SharedMessageReference ref;
        private String text;
        private java.util.List<String> url;
        private UserId userId;
        private java.util.List<UserId> tags;
        private java.util.List<V1SharedMessageAttachment> attachment;
        private java.util.List<V1SharedMessageReference> reply;
        private V1Reacts reacts;
        private String type;
        private String userName;
        private String img;
        private Integer createdAt;
        private Integer editedAt;
        private Builder(V1SharedMessageReference ref, String text, java.util.List<String> url, UserId userId, java.util.List<UserId> tags, java.util.List<V1SharedMessageAttachment> attachment, java.util.List<V1SharedMessageReference> reply, V1Reacts reacts, String type, String userName, String img, Integer createdAt, Integer editedAt) {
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