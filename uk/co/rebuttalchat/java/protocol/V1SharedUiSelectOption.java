package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiSelectOption(@NonNull String label, @NonNull String value) {
    public V1SharedUiSelectOption {
        java.util.Objects.requireNonNull(label, "label");
        java.util.Objects.requireNonNull(value, "value");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", ProtocolJson.encodeAny(label));
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSelectOption fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "label");
        if (obj.isNull("label")) throw new ProtocolException("Unexpected null: label");
        String label = ProtocolJson.requireString(obj, "label");
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        String value = ProtocolJson.requireString(obj, "value");
        return new V1SharedUiSelectOption(label, value);
    }
    public static Builder builder(@NonNull String label, @NonNull String value) { return new Builder(label, value); }
    public static final class Builder {
        private @NonNull String label;
        private @NonNull String value;
        private Builder(@NonNull String label, @NonNull String value) {
            this.label = java.util.Objects.requireNonNull(label, "label");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1SharedUiSelectOption build() { return new V1SharedUiSelectOption(label, value); }
    }
}