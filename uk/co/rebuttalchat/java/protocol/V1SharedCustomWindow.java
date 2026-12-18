package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedCustomWindow(String windowId, String title, Integer width, V1SharedUiNode body, java.util.List<V1SharedUiButton> actions) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(windowId, "window_id"); obj.put("window_id", windowId);
            java.util.Objects.requireNonNull(title, "title"); obj.put("title", title);
            if (width != null) obj.put("width", width);
            java.util.Objects.requireNonNull(body, "body"); obj.put("body", body.toJson());
            if (actions != null) obj.put("actions", ProtocolJson.toJsonArray(actions, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedCustomWindow fromJson(JSONObject obj) {
        String windowId = ProtocolJson.requireString(obj, "window_id");
        String title = ProtocolJson.requireString(obj, "title");
        Integer width = ProtocolJson.isAbsentOrNull(obj, "width") ? null : ProtocolJson.requireInt(obj, "width");
        V1SharedUiNode body = V1SharedUiNode.fromJson(ProtocolJson.requireObject(obj, "body"));
        java.util.List<V1SharedUiButton> actions = ProtocolJson.isAbsentOrNull(obj, "actions") ? null : ProtocolJson.requireList(obj, "actions", (arr, i) -> V1SharedUiButton.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedCustomWindow(windowId, title, width, body, actions);
    }
    public static Builder builder(String windowId, String title, V1SharedUiNode body) { return new Builder(windowId, title, body); }
    public static final class Builder {
        private String windowId;
        private String title;
        private Integer width;
        private V1SharedUiNode body;
        private java.util.List<V1SharedUiButton> actions;
        private Builder(String windowId, String title, V1SharedUiNode body) {
            this.windowId = java.util.Objects.requireNonNull(windowId, "window_id");
            this.title = java.util.Objects.requireNonNull(title, "title");
            this.body = java.util.Objects.requireNonNull(body, "body");
        }
        public Builder width(Integer width) { this.width = width; return this; }
        public Builder actions(java.util.List<V1SharedUiButton> actions) { this.actions = actions; return this; }
        public V1SharedCustomWindow build() { return new V1SharedCustomWindow(windowId, title, width, body, actions); }
    }
}