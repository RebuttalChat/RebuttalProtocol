package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiVstack(Double spacing, java.util.List<V1SharedUiNode> children) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "vstack");
            if (spacing != null) obj.put("spacing", spacing);
            java.util.Objects.requireNonNull(children, "children"); obj.put("children", ProtocolJson.toJsonArray(children, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiVstack fromJson(JSONObject obj) {
        Double spacing = ProtocolJson.isAbsentOrNull(obj, "spacing") ? null : ProtocolJson.requireDouble(obj, "spacing");
        java.util.List<V1SharedUiNode> children = ProtocolJson.requireList(obj, "children", (arr, i) -> V1SharedUiNode.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedUiVstack(spacing, children);
    }
    public static Builder builder(java.util.List<V1SharedUiNode> children) { return new Builder(children); }
    public static final class Builder {
        private Double spacing;
        private java.util.List<V1SharedUiNode> children;
        private Builder(java.util.List<V1SharedUiNode> children) {
            this.children = java.util.Objects.requireNonNull(children, "children");
        }
        public Builder spacing(Double spacing) { this.spacing = spacing; return this; }
        public V1SharedUiVstack build() { return new V1SharedUiVstack(spacing, children); }
    }
}