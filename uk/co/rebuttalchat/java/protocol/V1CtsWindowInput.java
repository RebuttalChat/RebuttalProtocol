package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsWindowInput(@NonNull String windowId, @NonNull String inputId, @NonNull String value, java.util.@NonNull Map<String, String> allInputs) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsWindowInput {
        java.util.Objects.requireNonNull(windowId, "window_id");
        java.util.Objects.requireNonNull(inputId, "input_id");
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(allInputs, "all_inputs");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "window_input");
            java.util.Objects.requireNonNull(windowId, "window_id"); obj.put("window_id", ProtocolJson.encodeAny(windowId));
            java.util.Objects.requireNonNull(inputId, "input_id"); obj.put("input_id", ProtocolJson.encodeAny(inputId));
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
            java.util.Objects.requireNonNull(allInputs, "all_inputs"); obj.put("all_inputs", ProtocolJson.toJsonObject(allInputs, k -> k, val -> ProtocolJson.encodeAny(val)));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsWindowInput fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "window_id");
        if (obj.isNull("window_id")) throw new ProtocolException("Unexpected null: window_id");
        String windowId = ProtocolJson.requireString(obj, "window_id");
        ProtocolJson.requireKey(obj, "input_id");
        if (obj.isNull("input_id")) throw new ProtocolException("Unexpected null: input_id");
        String inputId = ProtocolJson.requireString(obj, "input_id");
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        String value = ProtocolJson.requireString(obj, "value");
        ProtocolJson.requireKey(obj, "all_inputs");
        if (obj.isNull("all_inputs")) throw new ProtocolException("Unexpected null: all_inputs");
        java.util.Map<String, String> allInputs = ProtocolJson.requireMap(obj, "all_inputs", k -> k, (mapObj, k) -> ProtocolJson.requireString(mapObj, k));
        return new V1CtsWindowInput(windowId, inputId, value, allInputs);
    }
    public static Builder builder(@NonNull String windowId, @NonNull String inputId, @NonNull String value, java.util.@NonNull Map<String, String> allInputs) { return new Builder(windowId, inputId, value, allInputs); }
    public static final class Builder {
        private @NonNull String windowId;
        private @NonNull String inputId;
        private @NonNull String value;
        private java.util.@NonNull Map<String, String> allInputs;
        private Builder(@NonNull String windowId, @NonNull String inputId, @NonNull String value, java.util.@NonNull Map<String, String> allInputs) {
            this.windowId = java.util.Objects.requireNonNull(windowId, "window_id");
            this.inputId = java.util.Objects.requireNonNull(inputId, "input_id");
            this.value = java.util.Objects.requireNonNull(value, "value");
            this.allInputs = java.util.Objects.requireNonNull(allInputs, "all_inputs");
        }

        public V1CtsWindowInput build() { return new V1CtsWindowInput(windowId, inputId, value, allInputs); }
    }
}