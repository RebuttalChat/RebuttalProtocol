package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V0CtsLogin(String password, String protocol, String email, ConnId connId, V0SharedDevice device) implements uk.co.rebuttalchat.java.protocol.V0CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "login");
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", password);
            java.util.Objects.requireNonNull(protocol, "protocol"); obj.put("protocol", protocol);
            java.util.Objects.requireNonNull(email, "email"); obj.put("email", email);
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(device, "device"); obj.put("device", device.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0CtsLogin fromJson(JSONObject obj) {
        String password = ProtocolJson.requireString(obj, "password");
        String protocol = ProtocolJson.requireString(obj, "protocol");
        String email = ProtocolJson.requireString(obj, "email");
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        V0SharedDevice device = V0SharedDevice.fromJson(ProtocolJson.requireObject(obj, "device"));
        return new V0CtsLogin(password, protocol, email, connId, device);
    }
    public static Builder builder(String password, String protocol, String email, ConnId connId, V0SharedDevice device) { return new Builder(password, protocol, email, connId, device); }
    public static final class Builder {
        private String password;
        private String protocol;
        private String email;
        private ConnId connId;
        private V0SharedDevice device;
        private Builder(String password, String protocol, String email, ConnId connId, V0SharedDevice device) {
            this.password = java.util.Objects.requireNonNull(password, "password");
            this.protocol = java.util.Objects.requireNonNull(protocol, "protocol");
            this.email = java.util.Objects.requireNonNull(email, "email");
            this.connId = java.util.Objects.requireNonNull(connId, "conn_id");
            this.device = java.util.Objects.requireNonNull(device, "device");
        }

        public V0CtsLogin build() { return new V0CtsLogin(password, protocol, email, connId, device); }
    }
}