package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiTextinput(String id, String label, String placeholder, String value, Boolean multiline, Boolean secret, V1SharedUiTrigger trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "textinput");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id);
            if (label != null) obj.put("label", label);
            if (placeholder != null) obj.put("placeholder", placeholder);
            if (value != null) obj.put("value", value);
            if (multiline != null) obj.put("multiline", multiline);
            if (secret != null) obj.put("secret", secret);
            if (trigger != null) obj.put("trigger", trigger.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiTextinput fromJson(JSONObject obj) {
        String id = ProtocolJson.requireString(obj, "id");
        String label = ProtocolJson.isAbsentOrNull(obj, "label") ? null : ProtocolJson.requireString(obj, "label");
        String placeholder = ProtocolJson.isAbsentOrNull(obj, "placeholder") ? null : ProtocolJson.requireString(obj, "placeholder");
        String value = ProtocolJson.isAbsentOrNull(obj, "value") ? null : ProtocolJson.requireString(obj, "value");
        Boolean multiline = ProtocolJson.isAbsentOrNull(obj, "multiline") ? null : ProtocolJson.requireBoolean(obj, "multiline");
        Boolean secret = ProtocolJson.isAbsentOrNull(obj, "secret") ? null : ProtocolJson.requireBoolean(obj, "secret");
        V1SharedUiTrigger trigger = ProtocolJson.isAbsentOrNull(obj, "trigger") ? null : V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger"));
        return new V1SharedUiTextinput(id, label, placeholder, value, multiline, secret, trigger);
    }
    public static Builder builder(String id) { return new Builder(id); }
    public static final class Builder {
        private String id;
        private String label;
        private String placeholder;
        private String value;
        private Boolean multiline;
        private Boolean secret;
        private V1SharedUiTrigger trigger;
        private Builder(String id) {
            this.id = java.util.Objects.requireNonNull(id, "id");
        }
        public Builder label(String label) { this.label = label; return this; }
        public Builder placeholder(String placeholder) { this.placeholder = placeholder; return this; }
        public Builder value(String value) { this.value = value; return this; }
        public Builder multiline(Boolean multiline) { this.multiline = multiline; return this; }
        public Builder secret(Boolean secret) { this.secret = secret; return this; }
        public Builder trigger(V1SharedUiTrigger trigger) { this.trigger = trigger; return this; }
        public V1SharedUiTextinput build() { return new V1SharedUiTextinput(id, label, placeholder, value, multiline, secret, trigger); }
    }
}