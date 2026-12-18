package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageEphemeral(String url, String text, java.util.List<UserId> tags) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("url", url == null ? JSONObject.NULL : url);
            java.util.Objects.requireNonNull(text, "text"); obj.put("text", text);
            java.util.Objects.requireNonNull(tags, "tags"); obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageEphemeral fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "url"); String url = obj.isNull("url") ? null : ProtocolJson.requireString(obj, "url");
        String text = ProtocolJson.requireString(obj, "text");
        java.util.List<UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        return new V1SharedMessageEphemeral(url, text, tags);
    }
    public static Builder builder(String url, String text, java.util.List<UserId> tags) { return new Builder(url, text, tags); }
    public static final class Builder {
        private String url;
        private String text;
        private java.util.List<UserId> tags;
        private Builder(String url, String text, java.util.List<UserId> tags) {
            this.url = url;
            this.text = java.util.Objects.requireNonNull(text, "text");
            this.tags = java.util.Objects.requireNonNull(tags, "tags");
        }

        public V1SharedMessageEphemeral build() { return new V1SharedMessageEphemeral(url, text, tags); }
    }
}