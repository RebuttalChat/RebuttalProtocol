package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedDeviceMetadata(ConnId connId, Long trustedAt, Long lastSeen, Boolean online, Boolean isCurrent, V0SharedDevice device) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(trustedAt, "trusted_at"); obj.put("trusted_at", trustedAt);
            java.util.Objects.requireNonNull(lastSeen, "last_seen"); obj.put("last_seen", lastSeen);
            java.util.Objects.requireNonNull(online, "online"); obj.put("online", online);
            java.util.Objects.requireNonNull(isCurrent, "is_current"); obj.put("is_current", isCurrent);
            java.util.Objects.requireNonNull(device, "device"); obj.put("device", device.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedDeviceMetadata fromJson(JSONObject obj) {
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        Long trustedAt = ProtocolJson.requireLong(obj, "trusted_at");
        Long lastSeen = ProtocolJson.requireLong(obj, "last_seen");
        Boolean online = ProtocolJson.requireBoolean(obj, "online");
        Boolean isCurrent = ProtocolJson.requireBoolean(obj, "is_current");
        V0SharedDevice device = V0SharedDevice.fromJson(ProtocolJson.requireObject(obj, "device"));
        return new V1SharedDeviceMetadata(connId, trustedAt, lastSeen, online, isCurrent, device);
    }
    public static Builder builder(ConnId connId, Long trustedAt, Long lastSeen, Boolean online, Boolean isCurrent, V0SharedDevice device) { return new Builder(connId, trustedAt, lastSeen, online, isCurrent, device); }
    public static final class Builder {
        private ConnId connId;
        private Long trustedAt;
        private Long lastSeen;
        private Boolean online;
        private Boolean isCurrent;
        private V0SharedDevice device;
        private Builder(ConnId connId, Long trustedAt, Long lastSeen, Boolean online, Boolean isCurrent, V0SharedDevice device) {
            this.connId = java.util.Objects.requireNonNull(connId, "conn_id");
            this.trustedAt = java.util.Objects.requireNonNull(trustedAt, "trusted_at");
            this.lastSeen = java.util.Objects.requireNonNull(lastSeen, "last_seen");
            this.online = java.util.Objects.requireNonNull(online, "online");
            this.isCurrent = java.util.Objects.requireNonNull(isCurrent, "is_current");
            this.device = java.util.Objects.requireNonNull(device, "device");
        }

        public V1SharedDeviceMetadata build() { return new V1SharedDeviceMetadata(connId, trustedAt, lastSeen, online, isCurrent, device); }
    }
}