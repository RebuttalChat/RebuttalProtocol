package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsStageRaise(Boolean value) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "stage_raise");
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsStageRaise fromJson(JSONObject obj) {
        Boolean value = ProtocolJson.requireBoolean(obj, "value");
        return new V1CtsStageRaise(value);
    }
    public static Builder builder(Boolean value) { return new Builder(value); }
    public static final class Builder {
        private Boolean value;
        private Builder(Boolean value) {
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1CtsStageRaise build() { return new V1CtsStageRaise(value); }
    }
}