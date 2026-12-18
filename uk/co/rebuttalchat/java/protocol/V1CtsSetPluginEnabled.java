package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetPluginEnabled(String pluginName, Boolean enabled) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_plugin_enabled");
            java.util.Objects.requireNonNull(pluginName, "plugin_name"); obj.put("plugin_name", pluginName);
            java.util.Objects.requireNonNull(enabled, "enabled"); obj.put("enabled", enabled);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetPluginEnabled fromJson(JSONObject obj) {
        String pluginName = ProtocolJson.requireString(obj, "plugin_name");
        Boolean enabled = ProtocolJson.requireBoolean(obj, "enabled");
        return new V1CtsSetPluginEnabled(pluginName, enabled);
    }
    public static Builder builder(String pluginName, Boolean enabled) { return new Builder(pluginName, enabled); }
    public static final class Builder {
        private String pluginName;
        private Boolean enabled;
        private Builder(String pluginName, Boolean enabled) {
            this.pluginName = java.util.Objects.requireNonNull(pluginName, "plugin_name");
            this.enabled = java.util.Objects.requireNonNull(enabled, "enabled");
        }

        public V1CtsSetPluginEnabled build() { return new V1CtsSetPluginEnabled(pluginName, enabled); }
    }
}