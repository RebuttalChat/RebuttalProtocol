package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageUpdate(V1SharedMessageReference ref, String text, java.util.List<String> url, java.util.List<UserId> tags, java.util.List<V1SharedMessageAttachment> attachment, java.util.List<V1SharedMessageReference> reply) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            if (text != null) obj.put("text", text);
            if (url != null) obj.put("url", ProtocolJson.toJsonArray(url, item -> item));
            if (tags != null) obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
            if (attachment != null) obj.put("attachment", ProtocolJson.toJsonArray(attachment, item -> item.toJson()));
            if (reply != null) obj.put("reply", ProtocolJson.toJsonArray(reply, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageUpdate fromJson(JSONObject obj) {
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        String text = ProtocolJson.isAbsentOrNull(obj, "text") ? null : ProtocolJson.requireString(obj, "text");
        java.util.List<String> url = ProtocolJson.isAbsentOrNull(obj, "url") ? null : ProtocolJson.requireList(obj, "url", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        java.util.List<UserId> tags = ProtocolJson.isAbsentOrNull(obj, "tags") ? null : ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        java.util.List<V1SharedMessageAttachment> attachment = ProtocolJson.isAbsentOrNull(obj, "attachment") ? null : ProtocolJson.requireList(obj, "attachment", (arr, i) -> V1SharedMessageAttachment.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        java.util.List<V1SharedMessageReference> reply = ProtocolJson.isAbsentOrNull(obj, "reply") ? null : ProtocolJson.requireList(obj, "reply", (arr, i) -> V1SharedMessageReference.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedMessageUpdate(ref, text, url, tags, attachment, reply);
    }
    public static Builder builder(V1SharedMessageReference ref) { return new Builder(ref); }
    public static final class Builder {
        private V1SharedMessageReference ref;
        private String text;
        private java.util.List<String> url;
        private java.util.List<UserId> tags;
        private java.util.List<V1SharedMessageAttachment> attachment;
        private java.util.List<V1SharedMessageReference> reply;
        private Builder(V1SharedMessageReference ref) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
        }
        public Builder text(String text) { this.text = text; return this; }
        public Builder url(java.util.List<String> url) { this.url = url; return this; }
        public Builder tags(java.util.List<UserId> tags) { this.tags = tags; return this; }
        public Builder attachment(java.util.List<V1SharedMessageAttachment> attachment) { this.attachment = attachment; return this; }
        public Builder reply(java.util.List<V1SharedMessageReference> reply) { this.reply = reply; return this; }
        public V1SharedMessageUpdate build() { return new V1SharedMessageUpdate(ref, text, url, tags, attachment, reply); }
    }
}