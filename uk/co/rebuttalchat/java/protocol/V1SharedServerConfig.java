package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedServerConfig(@Nullable String gravatarFallback, @Nullable String infiniteSignup, @Nullable String externalDomain, @Nullable Integer externalPort, java.util.@NonNull List<@NonNull String> plugins, @NonNull String storage, @NonNull Presence<java.util.@NonNull List<@NonNull String>> availablePlugins, @NonNull Presence<java.util.@NonNull List<@NonNull String>> availableStorage, @NonNull Boolean restartRequired) {
    public V1SharedServerConfig {
        java.util.Objects.requireNonNull(plugins, "plugins");
        java.util.Objects.requireNonNull(storage, "storage");
        java.util.Objects.requireNonNull(availablePlugins, "available_plugins");
        if (availablePlugins.isNull()) throw new IllegalArgumentException("available_plugins cannot be null");
        java.util.Objects.requireNonNull(availableStorage, "available_storage");
        if (availableStorage.isNull()) throw new IllegalArgumentException("available_storage cannot be null");
        java.util.Objects.requireNonNull(restartRequired, "restart_required");
    }
    public @NonNull String requireGravatarFallback() { return java.util.Objects.requireNonNull(gravatarFallback, "gravatar_fallback"); }
    public @NonNull String requireInfiniteSignup() { return java.util.Objects.requireNonNull(infiniteSignup, "infinite_signup"); }
    public @NonNull String requireExternalDomain() { return java.util.Objects.requireNonNull(externalDomain, "external_domain"); }
    public @NonNull Integer requireExternalPort() { return java.util.Objects.requireNonNull(externalPort, "external_port"); }
    public java.util.@Nullable List<@NonNull String> availablePluginsOrNull() { return availablePlugins.orNull(); }
    public java.util.@NonNull List<@NonNull String> requireAvailablePlugins() { return availablePlugins.requireValue(); }
    public java.util.@Nullable List<@NonNull String> availableStorageOrNull() { return availableStorage.orNull(); }
    public java.util.@NonNull List<@NonNull String> requireAvailableStorage() { return availableStorage.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("gravatar_fallback", gravatarFallback == null ? JSONObject.NULL : ProtocolJson.encodeAny(gravatarFallback));
            obj.put("infinite_signup", infiniteSignup == null ? JSONObject.NULL : ProtocolJson.encodeAny(infiniteSignup));
            obj.put("external_domain", externalDomain == null ? JSONObject.NULL : ProtocolJson.encodeAny(externalDomain));
            obj.put("external_port", externalPort == null ? JSONObject.NULL : ProtocolJson.encodeAny(externalPort));
            java.util.Objects.requireNonNull(plugins, "plugins"); obj.put("plugins", ProtocolJson.toJsonArray(plugins, item -> ProtocolJson.encodeAny(item)));
            java.util.Objects.requireNonNull(storage, "storage"); obj.put("storage", ProtocolJson.encodeAny(storage));
            if (availablePlugins.isValue()) obj.put("available_plugins", ProtocolJson.toJsonArray(availablePlugins.value(), item -> ProtocolJson.encodeAny(item)));
            else if (availablePlugins.isNull()) throw new ProtocolException("Unexpected null: available_plugins");
            if (availableStorage.isValue()) obj.put("available_storage", ProtocolJson.toJsonArray(availableStorage.value(), item -> ProtocolJson.encodeAny(item)));
            else if (availableStorage.isNull()) throw new ProtocolException("Unexpected null: available_storage");
            java.util.Objects.requireNonNull(restartRequired, "restart_required"); obj.put("restart_required", ProtocolJson.encodeAny(restartRequired));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedServerConfig fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "gravatar_fallback"); String gravatarFallback = obj.isNull("gravatar_fallback") ? null : ProtocolJson.requireString(obj, "gravatar_fallback");
        ProtocolJson.requireKey(obj, "infinite_signup"); String infiniteSignup = obj.isNull("infinite_signup") ? null : ProtocolJson.requireString(obj, "infinite_signup");
        ProtocolJson.requireKey(obj, "external_domain"); String externalDomain = obj.isNull("external_domain") ? null : ProtocolJson.requireString(obj, "external_domain");
        ProtocolJson.requireKey(obj, "external_port"); Integer externalPort = obj.isNull("external_port") ? null : ProtocolJson.requireInt(obj, "external_port");
        ProtocolJson.requireKey(obj, "plugins");
        if (obj.isNull("plugins")) throw new ProtocolException("Unexpected null: plugins");
        java.util.List<@NonNull String> plugins = ProtocolJson.requireList(obj, "plugins", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        ProtocolJson.requireKey(obj, "storage");
        if (obj.isNull("storage")) throw new ProtocolException("Unexpected null: storage");
        String storage = ProtocolJson.requireString(obj, "storage");
        Presence<java.util.@NonNull List<@NonNull String>> availablePlugins;
        if (!obj.has("available_plugins")) {
            availablePlugins = Presence.absent();
        } else if (obj.isNull("available_plugins")) {
            throw new ProtocolException("Unexpected null: available_plugins");
        } else {
            availablePlugins = Presence.of(ProtocolJson.requireList(obj, "available_plugins", (arr, i) -> ProtocolJson.requireArrayString(arr, i)));
        }
        Presence<java.util.@NonNull List<@NonNull String>> availableStorage;
        if (!obj.has("available_storage")) {
            availableStorage = Presence.absent();
        } else if (obj.isNull("available_storage")) {
            throw new ProtocolException("Unexpected null: available_storage");
        } else {
            availableStorage = Presence.of(ProtocolJson.requireList(obj, "available_storage", (arr, i) -> ProtocolJson.requireArrayString(arr, i)));
        }
        ProtocolJson.requireKey(obj, "restart_required");
        if (obj.isNull("restart_required")) throw new ProtocolException("Unexpected null: restart_required");
        Boolean restartRequired = ProtocolJson.requireBoolean(obj, "restart_required");
        return new V1SharedServerConfig(gravatarFallback, infiniteSignup, externalDomain, externalPort, plugins, storage, availablePlugins, availableStorage, restartRequired);
    }
    public static Builder builder(@Nullable String gravatarFallback, @Nullable String infiniteSignup, @Nullable String externalDomain, @Nullable Integer externalPort, java.util.@NonNull List<@NonNull String> plugins, @NonNull String storage, @NonNull Boolean restartRequired) { return new Builder(gravatarFallback, infiniteSignup, externalDomain, externalPort, plugins, storage, restartRequired); }
    public static final class Builder {
        private @Nullable String gravatarFallback;
        private @Nullable String infiniteSignup;
        private @Nullable String externalDomain;
        private @Nullable Integer externalPort;
        private java.util.@NonNull List<@NonNull String> plugins;
        private @NonNull String storage;
        private @NonNull Presence<java.util.@NonNull List<@NonNull String>> availablePlugins = Presence.absent();
        private @NonNull Presence<java.util.@NonNull List<@NonNull String>> availableStorage = Presence.absent();
        private @NonNull Boolean restartRequired;
        private Builder(@Nullable String gravatarFallback, @Nullable String infiniteSignup, @Nullable String externalDomain, @Nullable Integer externalPort, java.util.@NonNull List<@NonNull String> plugins, @NonNull String storage, @NonNull Boolean restartRequired) {
            this.gravatarFallback = gravatarFallback;
            this.infiniteSignup = infiniteSignup;
            this.externalDomain = externalDomain;
            this.externalPort = externalPort;
            this.plugins = java.util.Objects.requireNonNull(plugins, "plugins");
            this.storage = java.util.Objects.requireNonNull(storage, "storage");
            this.restartRequired = java.util.Objects.requireNonNull(restartRequired, "restart_required");
        }
        public Builder availablePlugins(@NonNull Presence<java.util.@NonNull List<@NonNull String>> availablePlugins) {
            java.util.Objects.requireNonNull(availablePlugins, "available_plugins");
            if (availablePlugins.isNull()) throw new IllegalArgumentException("available_plugins cannot be null");
            this.availablePlugins = availablePlugins;
            return this;
        }
        public Builder availablePlugins(java.util.@Nullable List<@NonNull String> availablePlugins) {
            this.availablePlugins = availablePlugins == null ? Presence.absent() : Presence.of(availablePlugins);
            return this;
        }
        public Builder availableStorage(@NonNull Presence<java.util.@NonNull List<@NonNull String>> availableStorage) {
            java.util.Objects.requireNonNull(availableStorage, "available_storage");
            if (availableStorage.isNull()) throw new IllegalArgumentException("available_storage cannot be null");
            this.availableStorage = availableStorage;
            return this;
        }
        public Builder availableStorage(java.util.@Nullable List<@NonNull String> availableStorage) {
            this.availableStorage = availableStorage == null ? Presence.absent() : Presence.of(availableStorage);
            return this;
        }
        public V1SharedServerConfig build() { return new V1SharedServerConfig(gravatarFallback, infiniteSignup, externalDomain, externalPort, plugins, storage, availablePlugins, availableStorage, restartRequired); }
    }
}