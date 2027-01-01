package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedDeviceMetadata(@NonNull ConnId connId, @NonNull Long trustedAt, @NonNull Long lastSeen, @NonNull Boolean online, @NonNull Boolean isCurrent, @NonNull V0SharedDevice device) {
    public V1SharedDeviceMetadata {
        java.util.Objects.requireNonNull(connId, "conn_id");
        java.util.Objects.requireNonNull(trustedAt, "trusted_at");
        java.util.Objects.requireNonNull(lastSeen, "last_seen");
        java.util.Objects.requireNonNull(online, "online");
        java.util.Objects.requireNonNull(isCurrent, "is_current");
        java.util.Objects.requireNonNull(device, "device");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(trustedAt, "trusted_at"); obj.put("trusted_at", ProtocolJson.encodeAny(trustedAt));
            java.util.Objects.requireNonNull(lastSeen, "last_seen"); obj.put("last_seen", ProtocolJson.encodeAny(lastSeen));
            java.util.Objects.requireNonNull(online, "online"); obj.put("online", ProtocolJson.encodeAny(online));
            java.util.Objects.requireNonNull(isCurrent, "is_current"); obj.put("is_current", ProtocolJson.encodeAny(isCurrent));
            java.util.Objects.requireNonNull(device, "device"); obj.put("device", device.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedDeviceMetadata fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "conn_id");
        if (obj.isNull("conn_id")) throw new ProtocolException("Unexpected null: conn_id");
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        ProtocolJson.requireKey(obj, "trusted_at");
        if (obj.isNull("trusted_at")) throw new ProtocolException("Unexpected null: trusted_at");
        Long trustedAt = ProtocolJson.requireLong(obj, "trusted_at");
        ProtocolJson.requireKey(obj, "last_seen");
        if (obj.isNull("last_seen")) throw new ProtocolException("Unexpected null: last_seen");
        Long lastSeen = ProtocolJson.requireLong(obj, "last_seen");
        ProtocolJson.requireKey(obj, "online");
        if (obj.isNull("online")) throw new ProtocolException("Unexpected null: online");
        Boolean online = ProtocolJson.requireBoolean(obj, "online");
        ProtocolJson.requireKey(obj, "is_current");
        if (obj.isNull("is_current")) throw new ProtocolException("Unexpected null: is_current");
        Boolean isCurrent = ProtocolJson.requireBoolean(obj, "is_current");
        ProtocolJson.requireKey(obj, "device");
        if (obj.isNull("device")) throw new ProtocolException("Unexpected null: device");
        V0SharedDevice device = V0SharedDevice.fromJson(ProtocolJson.requireObject(obj, "device"));
        return new V1SharedDeviceMetadata(connId, trustedAt, lastSeen, online, isCurrent, device);
    }
    public static Builder builder(@NonNull ConnId connId, @NonNull Long trustedAt, @NonNull Long lastSeen, @NonNull Boolean online, @NonNull Boolean isCurrent, @NonNull V0SharedDevice device) { return new Builder(connId, trustedAt, lastSeen, online, isCurrent, device); }
    public static final class Builder {
        private @NonNull ConnId connId;
        private @NonNull Long trustedAt;
        private @NonNull Long lastSeen;
        private @NonNull Boolean online;
        private @NonNull Boolean isCurrent;
        private @NonNull V0SharedDevice device;
        private Builder(@NonNull ConnId connId, @NonNull Long trustedAt, @NonNull Long lastSeen, @NonNull Boolean online, @NonNull Boolean isCurrent, @NonNull V0SharedDevice device) {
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