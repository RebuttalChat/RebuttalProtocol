package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V0SharedDevice(String os, String client, V0SharedDeviceType type) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(os, "os"); obj.put("os", os);
            java.util.Objects.requireNonNull(client, "client"); obj.put("client", client);
            java.util.Objects.requireNonNull(type, "type"); obj.put("type", type.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0SharedDevice fromJson(JSONObject obj) {
        String os = ProtocolJson.requireString(obj, "os");
        String client = ProtocolJson.requireString(obj, "client");
        V0SharedDeviceType type = V0SharedDeviceType.fromWire(ProtocolJson.requireString(obj, "type"));
        return new V0SharedDevice(os, client, type);
    }
    public static Builder builder(String os, String client, V0SharedDeviceType type) { return new Builder(os, client, type); }
    public static final class Builder {
        private String os;
        private String client;
        private V0SharedDeviceType type;
        private Builder(String os, String client, V0SharedDeviceType type) {
            this.os = java.util.Objects.requireNonNull(os, "os");
            this.client = java.util.Objects.requireNonNull(client, "client");
            this.type = java.util.Objects.requireNonNull(type, "type");
        }

        public V0SharedDevice build() { return new V0SharedDevice(os, client, type); }
    }
}