package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V0StcConnectPacket(String name, String message, String icon, java.util.List<String> protocols) implements uk.co.rebuttalchat.java.protocol.V0StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "connect");
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", name);
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message);
            java.util.Objects.requireNonNull(icon, "icon"); obj.put("icon", icon);
            java.util.Objects.requireNonNull(protocols, "protocols"); obj.put("protocols", ProtocolJson.toJsonArray(protocols, item -> item));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0StcConnectPacket fromJson(JSONObject obj) {
        String name = ProtocolJson.requireString(obj, "name");
        String message = ProtocolJson.requireString(obj, "message");
        String icon = ProtocolJson.requireString(obj, "icon");
        java.util.List<String> protocols = ProtocolJson.requireList(obj, "protocols", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        return new V0StcConnectPacket(name, message, icon, protocols);
    }
    public static Builder builder(String name, String message, String icon, java.util.List<String> protocols) { return new Builder(name, message, icon, protocols); }
    public static final class Builder {
        private String name;
        private String message;
        private String icon;
        private java.util.List<String> protocols;
        private Builder(String name, String message, String icon, java.util.List<String> protocols) {
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.message = java.util.Objects.requireNonNull(message, "message");
            this.icon = java.util.Objects.requireNonNull(icon, "icon");
            this.protocols = java.util.Objects.requireNonNull(protocols, "protocols");
        }

        public V0StcConnectPacket build() { return new V0StcConnectPacket(name, message, icon, protocols); }
    }
}