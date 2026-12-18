package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiImage(String url, Integer width, Integer height) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "image");
            java.util.Objects.requireNonNull(url, "url"); obj.put("url", url);
            if (width != null) obj.put("width", width);
            if (height != null) obj.put("height", height);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiImage fromJson(JSONObject obj) {
        String url = ProtocolJson.requireString(obj, "url");
        Integer width = ProtocolJson.isAbsentOrNull(obj, "width") ? null : ProtocolJson.requireInt(obj, "width");
        Integer height = ProtocolJson.isAbsentOrNull(obj, "height") ? null : ProtocolJson.requireInt(obj, "height");
        return new V1SharedUiImage(url, width, height);
    }
    public static Builder builder(String url) { return new Builder(url); }
    public static final class Builder {
        private String url;
        private Integer width;
        private Integer height;
        private Builder(String url) {
            this.url = java.util.Objects.requireNonNull(url, "url");
        }
        public Builder width(Integer width) { this.width = width; return this; }
        public Builder height(Integer height) { this.height = height; return this; }
        public V1SharedUiImage build() { return new V1SharedUiImage(url, width, height); }
    }
}