package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedMessageAttachment(String type, String url) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(type, "type"); obj.put("type", type);
            java.util.Objects.requireNonNull(url, "url"); obj.put("url", url);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageAttachment fromJson(JSONObject obj) {
        String type = ProtocolJson.requireString(obj, "type");
        String url = ProtocolJson.requireString(obj, "url");
        return new V1SharedMessageAttachment(type, url);
    }
    public static Builder builder(String type, String url) { return new Builder(type, url); }
    public static final class Builder {
        private String type;
        private String url;
        private Builder(String type, String url) {
            this.type = java.util.Objects.requireNonNull(type, "type");
            this.url = java.util.Objects.requireNonNull(url, "url");
        }

        public V1SharedMessageAttachment build() { return new V1SharedMessageAttachment(type, url); }
    }
}