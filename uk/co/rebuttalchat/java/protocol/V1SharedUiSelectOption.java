package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiSelectOption(String label, String value) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", label);
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSelectOption fromJson(JSONObject obj) {
        String label = ProtocolJson.requireString(obj, "label");
        String value = ProtocolJson.requireString(obj, "value");
        return new V1SharedUiSelectOption(label, value);
    }
    public static Builder builder(String label, String value) { return new Builder(label, value); }
    public static final class Builder {
        private String label;
        private String value;
        private Builder(String label, String value) {
            this.label = java.util.Objects.requireNonNull(label, "label");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1SharedUiSelectOption build() { return new V1SharedUiSelectOption(label, value); }
    }
}