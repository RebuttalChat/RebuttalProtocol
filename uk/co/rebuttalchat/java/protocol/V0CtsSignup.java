package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V0CtsSignup(String userName, String password, String signUp, String email, ConnId connId, V0SharedDevice device) implements uk.co.rebuttalchat.java.protocol.V0CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "signup");
            java.util.Objects.requireNonNull(userName, "user_name"); obj.put("user_name", userName);
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", password);
            java.util.Objects.requireNonNull(signUp, "sign_up"); obj.put("sign_up", signUp);
            java.util.Objects.requireNonNull(email, "email"); obj.put("email", email);
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(device, "device"); obj.put("device", device.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0CtsSignup fromJson(JSONObject obj) {
        String userName = ProtocolJson.requireString(obj, "user_name");
        String password = ProtocolJson.requireString(obj, "password");
        String signUp = ProtocolJson.requireString(obj, "sign_up");
        String email = ProtocolJson.requireString(obj, "email");
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        V0SharedDevice device = V0SharedDevice.fromJson(ProtocolJson.requireObject(obj, "device"));
        return new V0CtsSignup(userName, password, signUp, email, connId, device);
    }
    public static Builder builder(String userName, String password, String signUp, String email, ConnId connId, V0SharedDevice device) { return new Builder(userName, password, signUp, email, connId, device); }
    public static final class Builder {
        private String userName;
        private String password;
        private String signUp;
        private String email;
        private ConnId connId;
        private V0SharedDevice device;
        private Builder(String userName, String password, String signUp, String email, ConnId connId, V0SharedDevice device) {
            this.userName = java.util.Objects.requireNonNull(userName, "user_name");
            this.password = java.util.Objects.requireNonNull(password, "password");
            this.signUp = java.util.Objects.requireNonNull(signUp, "sign_up");
            this.email = java.util.Objects.requireNonNull(email, "email");
            this.connId = java.util.Objects.requireNonNull(connId, "conn_id");
            this.device = java.util.Objects.requireNonNull(device, "device");
        }

        public V0CtsSignup build() { return new V0CtsSignup(userName, password, signUp, email, connId, device); }
    }
}