package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiText(String content, V1SharedUiTextStyle style) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "text");
            java.util.Objects.requireNonNull(content, "content"); obj.put("content", content);
            if (style != null) obj.put("style", style.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiText fromJson(JSONObject obj) {
        String content = ProtocolJson.requireString(obj, "content");
        V1SharedUiTextStyle style = ProtocolJson.isAbsentOrNull(obj, "style") ? null : V1SharedUiTextStyle.fromWire(ProtocolJson.requireString(obj, "style"));
        return new V1SharedUiText(content, style);
    }
    public static Builder builder(String content) { return new Builder(content); }
    public static final class Builder {
        private String content;
        private V1SharedUiTextStyle style;
        private Builder(String content) {
            this.content = java.util.Objects.requireNonNull(content, "content");
        }
        public Builder style(V1SharedUiTextStyle style) { this.style = style; return this; }
        public V1SharedUiText build() { return new V1SharedUiText(content, style); }
    }
}