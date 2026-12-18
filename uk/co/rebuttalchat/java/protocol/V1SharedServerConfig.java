package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedServerConfig(String gravatarFallback, String infiniteSignup, String externalDomain, Integer externalPort, java.util.List<String> plugins, String storage, java.util.List<String> availablePlugins, java.util.List<String> availableStorage, Boolean restartRequired) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("gravatar_fallback", gravatarFallback == null ? JSONObject.NULL : gravatarFallback);
            obj.put("infinite_signup", infiniteSignup == null ? JSONObject.NULL : infiniteSignup);
            obj.put("external_domain", externalDomain == null ? JSONObject.NULL : externalDomain);
            obj.put("external_port", externalPort == null ? JSONObject.NULL : externalPort);
            java.util.Objects.requireNonNull(plugins, "plugins"); obj.put("plugins", ProtocolJson.toJsonArray(plugins, item -> item));
            java.util.Objects.requireNonNull(storage, "storage"); obj.put("storage", storage);
            if (availablePlugins != null) obj.put("available_plugins", ProtocolJson.toJsonArray(availablePlugins, item -> item));
            if (availableStorage != null) obj.put("available_storage", ProtocolJson.toJsonArray(availableStorage, item -> item));
            java.util.Objects.requireNonNull(restartRequired, "restart_required"); obj.put("restart_required", restartRequired);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedServerConfig fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "gravatar_fallback"); String gravatarFallback = obj.isNull("gravatar_fallback") ? null : ProtocolJson.requireString(obj, "gravatar_fallback");
        ProtocolJson.requireKey(obj, "infinite_signup"); String infiniteSignup = obj.isNull("infinite_signup") ? null : ProtocolJson.requireString(obj, "infinite_signup");
        ProtocolJson.requireKey(obj, "external_domain"); String externalDomain = obj.isNull("external_domain") ? null : ProtocolJson.requireString(obj, "external_domain");
        ProtocolJson.requireKey(obj, "external_port"); Integer externalPort = obj.isNull("external_port") ? null : ProtocolJson.requireInt(obj, "external_port");
        java.util.List<String> plugins = ProtocolJson.requireList(obj, "plugins", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        String storage = ProtocolJson.requireString(obj, "storage");
        java.util.List<String> availablePlugins = ProtocolJson.isAbsentOrNull(obj, "available_plugins") ? null : ProtocolJson.requireList(obj, "available_plugins", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        java.util.List<String> availableStorage = ProtocolJson.isAbsentOrNull(obj, "available_storage") ? null : ProtocolJson.requireList(obj, "available_storage", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        Boolean restartRequired = ProtocolJson.requireBoolean(obj, "restart_required");
        return new V1SharedServerConfig(gravatarFallback, infiniteSignup, externalDomain, externalPort, plugins, storage, availablePlugins, availableStorage, restartRequired);
    }
    public static Builder builder(String gravatarFallback, String infiniteSignup, String externalDomain, Integer externalPort, java.util.List<String> plugins, String storage, Boolean restartRequired) { return new Builder(gravatarFallback, infiniteSignup, externalDomain, externalPort, plugins, storage, restartRequired); }
    public static final class Builder {
        private String gravatarFallback;
        private String infiniteSignup;
        private String externalDomain;
        private Integer externalPort;
        private java.util.List<String> plugins;
        private String storage;
        private java.util.List<String> availablePlugins;
        private java.util.List<String> availableStorage;
        private Boolean restartRequired;
        private Builder(String gravatarFallback, String infiniteSignup, String externalDomain, Integer externalPort, java.util.List<String> plugins, String storage, Boolean restartRequired) {
            this.gravatarFallback = gravatarFallback;
            this.infiniteSignup = infiniteSignup;
            this.externalDomain = externalDomain;
            this.externalPort = externalPort;
            this.plugins = java.util.Objects.requireNonNull(plugins, "plugins");
            this.storage = java.util.Objects.requireNonNull(storage, "storage");
            this.restartRequired = java.util.Objects.requireNonNull(restartRequired, "restart_required");
        }
        public Builder availablePlugins(java.util.List<String> availablePlugins) { this.availablePlugins = availablePlugins; return this; }
        public Builder availableStorage(java.util.List<String> availableStorage) { this.availableStorage = availableStorage; return this; }
        public V1SharedServerConfig build() { return new V1SharedServerConfig(gravatarFallback, infiniteSignup, externalDomain, externalPort, plugins, storage, availablePlugins, availableStorage, restartRequired); }
    }
}