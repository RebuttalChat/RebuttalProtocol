package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageEphemeral(String text, java.util.List<String> url, java.util.List<UserId> tags, java.util.List<V1SharedMessageAttachment> attachment, java.util.List<V1SharedMessageReference> reply) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(text, "text"); obj.put("text", text);
            java.util.Objects.requireNonNull(url, "url"); obj.put("url", ProtocolJson.toJsonArray(url, item -> item));
            java.util.Objects.requireNonNull(tags, "tags"); obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
            java.util.Objects.requireNonNull(attachment, "attachment"); obj.put("attachment", ProtocolJson.toJsonArray(attachment, item -> item.toJson()));
            java.util.Objects.requireNonNull(reply, "reply"); obj.put("reply", ProtocolJson.toJsonArray(reply, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageEphemeral fromJson(JSONObject obj) {
        String text = ProtocolJson.requireString(obj, "text");
        java.util.List<String> url = ProtocolJson.requireList(obj, "url", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        java.util.List<UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        java.util.List<V1SharedMessageAttachment> attachment = ProtocolJson.requireList(obj, "attachment", (arr, i) -> V1SharedMessageAttachment.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        java.util.List<V1SharedMessageReference> reply = ProtocolJson.requireList(obj, "reply", (arr, i) -> V1SharedMessageReference.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedMessageEphemeral(text, url, tags, attachment, reply);
    }
    public static Builder builder(String text, java.util.List<String> url, java.util.List<UserId> tags, java.util.List<V1SharedMessageAttachment> attachment, java.util.List<V1SharedMessageReference> reply) { return new Builder(text, url, tags, attachment, reply); }
    public static final class Builder {
        private String text;
        private java.util.List<String> url;
        private java.util.List<UserId> tags;
        private java.util.List<V1SharedMessageAttachment> attachment;
        private java.util.List<V1SharedMessageReference> reply;
        private Builder(String text, java.util.List<String> url, java.util.List<UserId> tags, java.util.List<V1SharedMessageAttachment> attachment, java.util.List<V1SharedMessageReference> reply) {
            this.text = java.util.Objects.requireNonNull(text, "text");
            this.url = java.util.Objects.requireNonNull(url, "url");
            this.tags = java.util.Objects.requireNonNull(tags, "tags");
            this.attachment = java.util.Objects.requireNonNull(attachment, "attachment");
            this.reply = java.util.Objects.requireNonNull(reply, "reply");
        }

        public V1SharedMessageEphemeral build() { return new V1SharedMessageEphemeral(text, url, tags, attachment, reply); }
    }
}