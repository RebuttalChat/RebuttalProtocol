package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiSection(String title, String description, java.util.List<V1SharedUiNode> children) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "section");
            if (title != null) obj.put("title", title);
            if (description != null) obj.put("description", description);
            java.util.Objects.requireNonNull(children, "children"); obj.put("children", ProtocolJson.toJsonArray(children, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSection fromJson(JSONObject obj) {
        String title = ProtocolJson.isAbsentOrNull(obj, "title") ? null : ProtocolJson.requireString(obj, "title");
        String description = ProtocolJson.isAbsentOrNull(obj, "description") ? null : ProtocolJson.requireString(obj, "description");
        java.util.List<V1SharedUiNode> children = ProtocolJson.requireList(obj, "children", (arr, i) -> V1SharedUiNode.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedUiSection(title, description, children);
    }
    public static Builder builder(java.util.List<V1SharedUiNode> children) { return new Builder(children); }
    public static final class Builder {
        private String title;
        private String description;
        private java.util.List<V1SharedUiNode> children;
        private Builder(java.util.List<V1SharedUiNode> children) {
            this.children = java.util.Objects.requireNonNull(children, "children");
        }
        public Builder title(String title) { this.title = title; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public V1SharedUiSection build() { return new V1SharedUiSection(title, description, children); }
    }
}