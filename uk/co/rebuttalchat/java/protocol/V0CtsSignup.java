package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V0CtsSignup(@NonNull String userName, @NonNull String password, @NonNull String signUp, @NonNull String email, @NonNull ConnId connId, @NonNull V0SharedDevice device) implements uk.co.rebuttalchat.java.protocol.V0CtsPacket {
    public V0CtsSignup {
        java.util.Objects.requireNonNull(userName, "user_name");
        java.util.Objects.requireNonNull(password, "password");
        java.util.Objects.requireNonNull(signUp, "sign_up");
        java.util.Objects.requireNonNull(email, "email");
        java.util.Objects.requireNonNull(connId, "conn_id");
        java.util.Objects.requireNonNull(device, "device");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "signup");
            java.util.Objects.requireNonNull(userName, "user_name"); obj.put("user_name", ProtocolJson.encodeAny(userName));
            java.util.Objects.requireNonNull(password, "password"); obj.put("password", ProtocolJson.encodeAny(password));
            java.util.Objects.requireNonNull(signUp, "sign_up"); obj.put("sign_up", ProtocolJson.encodeAny(signUp));
            java.util.Objects.requireNonNull(email, "email"); obj.put("email", ProtocolJson.encodeAny(email));
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(device, "device"); obj.put("device", device.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0CtsSignup fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_name");
        if (obj.isNull("user_name")) throw new ProtocolException("Unexpected null: user_name");
        String userName = ProtocolJson.requireString(obj, "user_name");
        ProtocolJson.requireKey(obj, "password");
        if (obj.isNull("password")) throw new ProtocolException("Unexpected null: password");
        String password = ProtocolJson.requireString(obj, "password");
        ProtocolJson.requireKey(obj, "sign_up");
        if (obj.isNull("sign_up")) throw new ProtocolException("Unexpected null: sign_up");
        String signUp = ProtocolJson.requireString(obj, "sign_up");
        ProtocolJson.requireKey(obj, "email");
        if (obj.isNull("email")) throw new ProtocolException("Unexpected null: email");
        String email = ProtocolJson.requireString(obj, "email");
        ProtocolJson.requireKey(obj, "conn_id");
        if (obj.isNull("conn_id")) throw new ProtocolException("Unexpected null: conn_id");
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        ProtocolJson.requireKey(obj, "device");
        if (obj.isNull("device")) throw new ProtocolException("Unexpected null: device");
        V0SharedDevice device = V0SharedDevice.fromJson(ProtocolJson.requireObject(obj, "device"));
        return new V0CtsSignup(userName, password, signUp, email, connId, device);
    }
    public static Builder builder(@NonNull String userName, @NonNull String password, @NonNull String signUp, @NonNull String email, @NonNull ConnId connId, @NonNull V0SharedDevice device) { return new Builder(userName, password, signUp, email, connId, device); }
    public static final class Builder {
        private @NonNull String userName;
        private @NonNull String password;
        private @NonNull String signUp;
        private @NonNull String email;
        private @NonNull ConnId connId;
        private @NonNull V0SharedDevice device;
        private Builder(@NonNull String userName, @NonNull String password, @NonNull String signUp, @NonNull String email, @NonNull ConnId connId, @NonNull V0SharedDevice device) {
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