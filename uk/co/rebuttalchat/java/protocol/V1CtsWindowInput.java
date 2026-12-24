package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsWindowInput(String windowId, String inputId, String value, java.util.Map<String, String> allInputs) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "window_input");
            java.util.Objects.requireNonNull(windowId, "window_id"); obj.put("window_id", windowId);
            java.util.Objects.requireNonNull(inputId, "input_id"); obj.put("input_id", inputId);
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
            java.util.Objects.requireNonNull(allInputs, "all_inputs"); obj.put("all_inputs", ProtocolJson.toJsonObject(allInputs, k -> k, val -> val));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsWindowInput fromJson(JSONObject obj) {
        String windowId = ProtocolJson.requireString(obj, "window_id");
        String inputId = ProtocolJson.requireString(obj, "input_id");
        String value = ProtocolJson.requireString(obj, "value");
        java.util.Map<String, String> allInputs = ProtocolJson.requireMap(obj, "all_inputs", k -> k, (mapObj, k) -> ProtocolJson.requireString(mapObj, k));
        return new V1CtsWindowInput(windowId, inputId, value, allInputs);
    }
    public static Builder builder(String windowId, String inputId, String value, java.util.Map<String, String> allInputs) { return new Builder(windowId, inputId, value, allInputs); }
    public static final class Builder {
        private String windowId;
        private String inputId;
        private String value;
        private java.util.Map<String, String> allInputs;
        private Builder(String windowId, String inputId, String value, java.util.Map<String, String> allInputs) {
            this.windowId = java.util.Objects.requireNonNull(windowId, "window_id");
            this.inputId = java.util.Objects.requireNonNull(inputId, "input_id");
            this.value = java.util.Objects.requireNonNull(value, "value");
            this.allInputs = java.util.Objects.requireNonNull(allInputs, "all_inputs");
        }

        public V1CtsWindowInput build() { return new V1CtsWindowInput(windowId, inputId, value, allInputs); }
    }
}