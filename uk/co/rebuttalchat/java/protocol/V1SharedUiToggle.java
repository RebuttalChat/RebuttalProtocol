package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiToggle(String id, String label, String description, Boolean value, V1SharedUiTrigger trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "toggle");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id);
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", label);
            if (description != null) obj.put("description", description);
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
            if (trigger != null) obj.put("trigger", trigger.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiToggle fromJson(JSONObject obj) {
        String id = ProtocolJson.requireString(obj, "id");
        String label = ProtocolJson.requireString(obj, "label");
        String description = ProtocolJson.isAbsentOrNull(obj, "description") ? null : ProtocolJson.requireString(obj, "description");
        Boolean value = ProtocolJson.requireBoolean(obj, "value");
        V1SharedUiTrigger trigger = ProtocolJson.isAbsentOrNull(obj, "trigger") ? null : V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger"));
        return new V1SharedUiToggle(id, label, description, value, trigger);
    }
    public static Builder builder(String id, String label, Boolean value) { return new Builder(id, label, value); }
    public static final class Builder {
        private String id;
        private String label;
        private String description;
        private Boolean value;
        private V1SharedUiTrigger trigger;
        private Builder(String id, String label, Boolean value) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.label = java.util.Objects.requireNonNull(label, "label");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }
        public Builder description(String description) { this.description = description; return this; }
        public Builder trigger(V1SharedUiTrigger trigger) { this.trigger = trigger; return this; }
        public V1SharedUiToggle build() { return new V1SharedUiToggle(id, label, description, value, trigger); }
    }
}