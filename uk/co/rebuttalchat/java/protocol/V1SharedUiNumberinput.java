package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiNumberinput(String id, String label, Integer value, Integer min, Integer max, Double step, V1SharedUiTrigger trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "numberinput");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id);
            if (label != null) obj.put("label", label);
            if (value != null) obj.put("value", value);
            if (min != null) obj.put("min", min);
            if (max != null) obj.put("max", max);
            if (step != null) obj.put("step", step);
            if (trigger != null) obj.put("trigger", trigger.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiNumberinput fromJson(JSONObject obj) {
        String id = ProtocolJson.requireString(obj, "id");
        String label = ProtocolJson.isAbsentOrNull(obj, "label") ? null : ProtocolJson.requireString(obj, "label");
        Integer value = ProtocolJson.isAbsentOrNull(obj, "value") ? null : ProtocolJson.requireInt(obj, "value");
        Integer min = ProtocolJson.isAbsentOrNull(obj, "min") ? null : ProtocolJson.requireInt(obj, "min");
        Integer max = ProtocolJson.isAbsentOrNull(obj, "max") ? null : ProtocolJson.requireInt(obj, "max");
        Double step = ProtocolJson.isAbsentOrNull(obj, "step") ? null : ProtocolJson.requireDouble(obj, "step");
        V1SharedUiTrigger trigger = ProtocolJson.isAbsentOrNull(obj, "trigger") ? null : V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger"));
        return new V1SharedUiNumberinput(id, label, value, min, max, step, trigger);
    }
    public static Builder builder(String id) { return new Builder(id); }
    public static final class Builder {
        private String id;
        private String label;
        private Integer value;
        private Integer min;
        private Integer max;
        private Double step;
        private V1SharedUiTrigger trigger;
        private Builder(String id) {
            this.id = java.util.Objects.requireNonNull(id, "id");
        }
        public Builder label(String label) { this.label = label; return this; }
        public Builder value(Integer value) { this.value = value; return this; }
        public Builder min(Integer min) { this.min = min; return this; }
        public Builder max(Integer max) { this.max = max; return this; }
        public Builder step(Double step) { this.step = step; return this; }
        public Builder trigger(V1SharedUiTrigger trigger) { this.trigger = trigger; return this; }
        public V1SharedUiNumberinput build() { return new V1SharedUiNumberinput(id, label, value, min, max, step, trigger); }
    }
}