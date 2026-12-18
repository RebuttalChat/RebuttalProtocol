package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsContextOption(V1SharedContextType context, String option, String value) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "context_option");
            java.util.Objects.requireNonNull(context, "context"); obj.put("context", context.wireValue());
            java.util.Objects.requireNonNull(option, "option"); obj.put("option", option);
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsContextOption fromJson(JSONObject obj) {
        V1SharedContextType context = V1SharedContextType.fromWire(ProtocolJson.requireString(obj, "context"));
        String option = ProtocolJson.requireString(obj, "option");
        String value = ProtocolJson.requireString(obj, "value");
        return new V1CtsContextOption(context, option, value);
    }
    public static Builder builder(V1SharedContextType context, String option, String value) { return new Builder(context, option, value); }
    public static final class Builder {
        private V1SharedContextType context;
        private String option;
        private String value;
        private Builder(V1SharedContextType context, String option, String value) {
            this.context = java.util.Objects.requireNonNull(context, "context");
            this.option = java.util.Objects.requireNonNull(option, "option");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1CtsContextOption build() { return new V1CtsContextOption(context, option, value); }
    }
}