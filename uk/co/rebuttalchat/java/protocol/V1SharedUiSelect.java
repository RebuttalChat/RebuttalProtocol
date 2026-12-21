package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiSelect(String id, String label, String value, java.util.List<V1SharedUiSelectOption> options, V1SharedUiTrigger trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "select");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id);
            if (label != null) obj.put("label", label);
            if (value != null) obj.put("value", value);
            java.util.Objects.requireNonNull(options, "options"); obj.put("options", ProtocolJson.toJsonArray(options, item -> item.toJson()));
            if (trigger != null) obj.put("trigger", trigger.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSelect fromJson(JSONObject obj) {
        String id = ProtocolJson.requireString(obj, "id");
        String label = ProtocolJson.isAbsentOrNull(obj, "label") ? null : ProtocolJson.requireString(obj, "label");
        String value = ProtocolJson.isAbsentOrNull(obj, "value") ? null : ProtocolJson.requireString(obj, "value");
        java.util.List<V1SharedUiSelectOption> options = ProtocolJson.requireList(obj, "options", (arr, i) -> V1SharedUiSelectOption.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        V1SharedUiTrigger trigger = ProtocolJson.isAbsentOrNull(obj, "trigger") ? null : V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger"));
        return new V1SharedUiSelect(id, label, value, options, trigger);
    }
    public static Builder builder(String id, java.util.List<V1SharedUiSelectOption> options) { return new Builder(id, options); }
    public static final class Builder {
        private String id;
        private String label;
        private String value;
        private java.util.List<V1SharedUiSelectOption> options;
        private V1SharedUiTrigger trigger;
        private Builder(String id, java.util.List<V1SharedUiSelectOption> options) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.options = java.util.Objects.requireNonNull(options, "options");
        }
        public Builder label(String label) { this.label = label; return this; }
        public Builder value(String value) { this.value = value; return this; }
        public Builder trigger(V1SharedUiTrigger trigger) { this.trigger = trigger; return this; }
        public V1SharedUiSelect build() { return new V1SharedUiSelect(id, label, value, options, trigger); }
    }
}