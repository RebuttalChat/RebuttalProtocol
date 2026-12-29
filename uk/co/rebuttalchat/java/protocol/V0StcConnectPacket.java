package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V0StcConnectPacket(@NonNull String name, @NonNull String message, @NonNull String icon, java.util.@NonNull List<@NonNull String> protocols) implements uk.co.rebuttalchat.java.protocol.V0StcPacket {
    public V0StcConnectPacket {
        java.util.Objects.requireNonNull(name, "name");
        java.util.Objects.requireNonNull(message, "message");
        java.util.Objects.requireNonNull(icon, "icon");
        java.util.Objects.requireNonNull(protocols, "protocols");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "connect");
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", ProtocolJson.encodeAny(name));
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", ProtocolJson.encodeAny(message));
            java.util.Objects.requireNonNull(icon, "icon"); obj.put("icon", ProtocolJson.encodeAny(icon));
            java.util.Objects.requireNonNull(protocols, "protocols"); obj.put("protocols", ProtocolJson.toJsonArray(protocols, item -> ProtocolJson.encodeAny(item)));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0StcConnectPacket fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "name");
        if (obj.isNull("name")) throw new ProtocolException("Unexpected null: name");
        String name = ProtocolJson.requireString(obj, "name");
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        String message = ProtocolJson.requireString(obj, "message");
        ProtocolJson.requireKey(obj, "icon");
        if (obj.isNull("icon")) throw new ProtocolException("Unexpected null: icon");
        String icon = ProtocolJson.requireString(obj, "icon");
        ProtocolJson.requireKey(obj, "protocols");
        if (obj.isNull("protocols")) throw new ProtocolException("Unexpected null: protocols");
        java.util.List<@NonNull String> protocols = ProtocolJson.requireList(obj, "protocols", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        return new V0StcConnectPacket(name, message, icon, protocols);
    }
    public static Builder builder(@NonNull String name, @NonNull String message, @NonNull String icon, java.util.@NonNull List<@NonNull String> protocols) { return new Builder(name, message, icon, protocols); }
    public static final class Builder {
        private @NonNull String name;
        private @NonNull String message;
        private @NonNull String icon;
        private java.util.@NonNull List<@NonNull String> protocols;
        private Builder(@NonNull String name, @NonNull String message, @NonNull String icon, java.util.@NonNull List<@NonNull String> protocols) {
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.message = java.util.Objects.requireNonNull(message, "message");
            this.icon = java.util.Objects.requireNonNull(icon, "icon");
            this.protocols = java.util.Objects.requireNonNull(protocols, "protocols");
        }

        public V0StcConnectPacket build() { return new V0StcConnectPacket(name, message, icon, protocols); }
    }
}