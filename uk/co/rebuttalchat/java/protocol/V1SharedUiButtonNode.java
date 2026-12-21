package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiButtonNode(String id, String label, V1SharedUiButtonStyle style, Boolean closeWindow) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "button");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id);
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", label);
            if (style != null) obj.put("style", style.wireValue());
            if (closeWindow != null) obj.put("close_window", closeWindow);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiButtonNode fromJson(JSONObject obj) {
        String id = ProtocolJson.requireString(obj, "id");
        String label = ProtocolJson.requireString(obj, "label");
        V1SharedUiButtonStyle style = ProtocolJson.isAbsentOrNull(obj, "style") ? null : V1SharedUiButtonStyle.fromWire(ProtocolJson.requireString(obj, "style"));
        Boolean closeWindow = ProtocolJson.isAbsentOrNull(obj, "close_window") ? null : ProtocolJson.requireBoolean(obj, "close_window");
        return new V1SharedUiButtonNode(id, label, style, closeWindow);
    }
    public static Builder builder(String id, String label) { return new Builder(id, label); }
    public static final class Builder {
        private String id;
        private String label;
        private V1SharedUiButtonStyle style;
        private Boolean closeWindow;
        private Builder(String id, String label) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.label = java.util.Objects.requireNonNull(label, "label");
        }
        public Builder style(V1SharedUiButtonStyle style) { this.style = style; return this; }
        public Builder closeWindow(Boolean closeWindow) { this.closeWindow = closeWindow; return this; }
        public V1SharedUiButtonNode build() { return new V1SharedUiButtonNode(id, label, style, closeWindow); }
    }
}