package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUiUserselect(String id, String label, UserId value, Boolean allowNone, V1SharedUiTrigger trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "userselect");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id);
            if (label != null) obj.put("label", label);
            if (value != null) obj.put("value", value.toString());
            if (allowNone != null) obj.put("allow_none", allowNone);
            if (trigger != null) obj.put("trigger", trigger.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiUserselect fromJson(JSONObject obj) {
        String id = ProtocolJson.requireString(obj, "id");
        String label = ProtocolJson.isAbsentOrNull(obj, "label") ? null : ProtocolJson.requireString(obj, "label");
        UserId value = ProtocolJson.isAbsentOrNull(obj, "value") ? null : UserId.of(ProtocolJson.requireUuid(obj, "value"));
        Boolean allowNone = ProtocolJson.isAbsentOrNull(obj, "allow_none") ? null : ProtocolJson.requireBoolean(obj, "allow_none");
        V1SharedUiTrigger trigger = ProtocolJson.isAbsentOrNull(obj, "trigger") ? null : V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger"));
        return new V1SharedUiUserselect(id, label, value, allowNone, trigger);
    }
    public static Builder builder(String id) { return new Builder(id); }
    public static final class Builder {
        private String id;
        private String label;
        private UserId value;
        private Boolean allowNone;
        private V1SharedUiTrigger trigger;
        private Builder(String id) {
            this.id = java.util.Objects.requireNonNull(id, "id");
        }
        public Builder label(String label) { this.label = label; return this; }
        public Builder value(UserId value) { this.value = value; return this; }
        public Builder allowNone(Boolean allowNone) { this.allowNone = allowNone; return this; }
        public Builder trigger(V1SharedUiTrigger trigger) { this.trigger = trigger; return this; }
        public V1SharedUiUserselect build() { return new V1SharedUiUserselect(id, label, value, allowNone, trigger); }
    }
}