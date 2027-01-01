package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsSetPluginEnabled(@NonNull String pluginName, @NonNull Boolean enabled) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsSetPluginEnabled {
        java.util.Objects.requireNonNull(pluginName, "plugin_name");
        java.util.Objects.requireNonNull(enabled, "enabled");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_plugin_enabled");
            java.util.Objects.requireNonNull(pluginName, "plugin_name"); obj.put("plugin_name", ProtocolJson.encodeAny(pluginName));
            java.util.Objects.requireNonNull(enabled, "enabled"); obj.put("enabled", ProtocolJson.encodeAny(enabled));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetPluginEnabled fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "plugin_name");
        if (obj.isNull("plugin_name")) throw new ProtocolException("Unexpected null: plugin_name");
        String pluginName = ProtocolJson.requireString(obj, "plugin_name");
        ProtocolJson.requireKey(obj, "enabled");
        if (obj.isNull("enabled")) throw new ProtocolException("Unexpected null: enabled");
        Boolean enabled = ProtocolJson.requireBoolean(obj, "enabled");
        return new V1CtsSetPluginEnabled(pluginName, enabled);
    }
    public static Builder builder(@NonNull String pluginName, @NonNull Boolean enabled) { return new Builder(pluginName, enabled); }
    public static final class Builder {
        private @NonNull String pluginName;
        private @NonNull Boolean enabled;
        private Builder(@NonNull String pluginName, @NonNull Boolean enabled) {
            this.pluginName = java.util.Objects.requireNonNull(pluginName, "plugin_name");
            this.enabled = java.util.Objects.requireNonNull(enabled, "enabled");
        }

        public V1CtsSetPluginEnabled build() { return new V1CtsSetPluginEnabled(pluginName, enabled); }
    }
}