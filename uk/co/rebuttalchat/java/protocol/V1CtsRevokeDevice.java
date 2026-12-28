package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsRevokeDevice(@NonNull ConnId connId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsRevokeDevice {
        java.util.Objects.requireNonNull(connId, "conn_id");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "revoke_device");
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsRevokeDevice fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "conn_id");
        if (obj.isNull("conn_id")) throw new ProtocolException("Unexpected null: conn_id");
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        return new V1CtsRevokeDevice(connId);
    }
    public static Builder builder(@NonNull ConnId connId) { return new Builder(connId); }
    public static final class Builder {
        private @NonNull ConnId connId;
        private Builder(@NonNull ConnId connId) {
            this.connId = java.util.Objects.requireNonNull(connId, "conn_id");
        }

        public V1CtsRevokeDevice build() { return new V1CtsRevokeDevice(connId); }
    }
}