package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V0CtsLogin(@NonNull String password, @NonNull String protocol, @NonNull String email, @NonNull ConnId connId, @NonNull V0SharedDevice device) implements uk.co.rebuttalchat.java.protocol.V0CtsPacket {
    public V0CtsLogin {
        java.util.Objects.requireNonNull(password, "password");
        java.util.Objects.requireNonNull(protocol, "protocol");
        java.util.Objects.requireNonNull(email, "email");
        java.util.Objects.requireNonNull(connId, "conn_id");
        java.util.Objects.requireNonNull(device, "device");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "login");
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", ProtocolJson.encodeAny(password));
            java.util.Objects.requireNonNull(protocol, "protocol"); obj.put("protocol", ProtocolJson.encodeAny(protocol));
            java.util.Objects.requireNonNull(email, "email"); obj.put("email", ProtocolJson.encodeAny(email));
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(device, "device"); obj.put("device", device.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0CtsLogin fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "password");
        if (obj.isNull("password")) throw new ProtocolException("Unexpected null: password");
        String password = ProtocolJson.requireString(obj, "password");
        ProtocolJson.requireKey(obj, "protocol");
        if (obj.isNull("protocol")) throw new ProtocolException("Unexpected null: protocol");
        String protocol = ProtocolJson.requireString(obj, "protocol");
        ProtocolJson.requireKey(obj, "email");
        if (obj.isNull("email")) throw new ProtocolException("Unexpected null: email");
        String email = ProtocolJson.requireString(obj, "email");
        ProtocolJson.requireKey(obj, "conn_id");
        if (obj.isNull("conn_id")) throw new ProtocolException("Unexpected null: conn_id");
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        ProtocolJson.requireKey(obj, "device");
        if (obj.isNull("device")) throw new ProtocolException("Unexpected null: device");
        V0SharedDevice device = V0SharedDevice.fromJson(ProtocolJson.requireObject(obj, "device"));
        return new V0CtsLogin(password, protocol, email, connId, device);
    }
    public static Builder builder(@NonNull String password, @NonNull String protocol, @NonNull String email, @NonNull ConnId connId, @NonNull V0SharedDevice device) { return new Builder(password, protocol, email, connId, device); }
    public static final class Builder {
        private @NonNull String password;
        private @NonNull String protocol;
        private @NonNull String email;
        private @NonNull ConnId connId;
        private @NonNull V0SharedDevice device;
        private Builder(@NonNull String password, @NonNull String protocol, @NonNull String email, @NonNull ConnId connId, @NonNull V0SharedDevice device) {
            this.password = java.util.Objects.requireNonNull(password, "password");
            this.protocol = java.util.Objects.requireNonNull(protocol, "protocol");
            this.email = java.util.Objects.requireNonNull(email, "email");
            this.connId = java.util.Objects.requireNonNull(connId, "conn_id");
            this.device = java.util.Objects.requireNonNull(device, "device");
        }

        public V0CtsLogin build() { return new V0CtsLogin(password, protocol, email, connId, device); }
    }
}