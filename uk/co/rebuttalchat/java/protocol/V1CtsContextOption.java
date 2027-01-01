package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsContextOption(@NonNull V1SharedContextType context, @NonNull String option, @NonNull String value) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsContextOption {
        java.util.Objects.requireNonNull(context, "context");
        java.util.Objects.requireNonNull(option, "option");
        java.util.Objects.requireNonNull(value, "value");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "context_option");
            java.util.Objects.requireNonNull(context, "context"); obj.put("context", context.wireValue());
            java.util.Objects.requireNonNull(option, "option"); obj.put("option", ProtocolJson.encodeAny(option));
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsContextOption fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "context");
        if (obj.isNull("context")) throw new ProtocolException("Unexpected null: context");
        V1SharedContextType context = V1SharedContextType.fromWire(ProtocolJson.requireString(obj, "context"));
        ProtocolJson.requireKey(obj, "option");
        if (obj.isNull("option")) throw new ProtocolException("Unexpected null: option");
        String option = ProtocolJson.requireString(obj, "option");
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        String value = ProtocolJson.requireString(obj, "value");
        return new V1CtsContextOption(context, option, value);
    }
    public static Builder builder(@NonNull V1SharedContextType context, @NonNull String option, @NonNull String value) { return new Builder(context, option, value); }
    public static final class Builder {
        private @NonNull V1SharedContextType context;
        private @NonNull String option;
        private @NonNull String value;
        private Builder(@NonNull V1SharedContextType context, @NonNull String option, @NonNull String value) {
            this.context = java.util.Objects.requireNonNull(context, "context");
            this.option = java.util.Objects.requireNonNull(option, "option");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1CtsContextOption build() { return new V1CtsContextOption(context, option, value); }
    }
}