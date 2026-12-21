package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiSlider(String id, String label, Integer value, Integer min, Integer max, Double step, Boolean showValue, V1SharedUiTrigger trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "slider");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id);
            if (label != null) obj.put("label", label);
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
            java.util.Objects.requireNonNull(min, "min"); obj.put("min", min);
            java.util.Objects.requireNonNull(max, "max"); obj.put("max", max);
            if (step != null) obj.put("step", step);
            if (showValue != null) obj.put("show_value", showValue);
            if (trigger != null) obj.put("trigger", trigger.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSlider fromJson(JSONObject obj) {
        String id = ProtocolJson.requireString(obj, "id");
        String label = ProtocolJson.isAbsentOrNull(obj, "label") ? null : ProtocolJson.requireString(obj, "label");
        Integer value = ProtocolJson.requireInt(obj, "value");
        Integer min = ProtocolJson.requireInt(obj, "min");
        Integer max = ProtocolJson.requireInt(obj, "max");
        Double step = ProtocolJson.isAbsentOrNull(obj, "step") ? null : ProtocolJson.requireDouble(obj, "step");
        Boolean showValue = ProtocolJson.isAbsentOrNull(obj, "show_value") ? null : ProtocolJson.requireBoolean(obj, "show_value");
        V1SharedUiTrigger trigger = ProtocolJson.isAbsentOrNull(obj, "trigger") ? null : V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger"));
        return new V1SharedUiSlider(id, label, value, min, max, step, showValue, trigger);
    }
    public static Builder builder(String id, Integer value, Integer min, Integer max) { return new Builder(id, value, min, max); }
    public static final class Builder {
        private String id;
        private String label;
        private Integer value;
        private Integer min;
        private Integer max;
        private Double step;
        private Boolean showValue;
        private V1SharedUiTrigger trigger;
        private Builder(String id, Integer value, Integer min, Integer max) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.value = java.util.Objects.requireNonNull(value, "value");
            this.min = java.util.Objects.requireNonNull(min, "min");
            this.max = java.util.Objects.requireNonNull(max, "max");
        }
        public Builder label(String label) { this.label = label; return this; }
        public Builder step(Double step) { this.step = step; return this; }
        public Builder showValue(Boolean showValue) { this.showValue = showValue; return this; }
        public Builder trigger(V1SharedUiTrigger trigger) { this.trigger = trigger; return this; }
        public V1SharedUiSlider build() { return new V1SharedUiSlider(id, label, value, min, max, step, showValue, trigger); }
    }
}