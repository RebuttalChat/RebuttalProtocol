package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V0SharedDevice(@NonNull String os, @NonNull String client, @NonNull V0SharedDeviceType type) {
    public V0SharedDevice {
        java.util.Objects.requireNonNull(os, "os");
        java.util.Objects.requireNonNull(client, "client");
        java.util.Objects.requireNonNull(type, "type");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(os, "os"); obj.put("os", ProtocolJson.encodeAny(os));
            java.util.Objects.requireNonNull(client, "client"); obj.put("client", ProtocolJson.encodeAny(client));
            java.util.Objects.requireNonNull(type, "type"); obj.put("type", type.wireValue());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0SharedDevice fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "os");
        if (obj.isNull("os")) throw new ProtocolException("Unexpected null: os");
        String os = ProtocolJson.requireString(obj, "os");
        ProtocolJson.requireKey(obj, "client");
        if (obj.isNull("client")) throw new ProtocolException("Unexpected null: client");
        String client = ProtocolJson.requireString(obj, "client");
        ProtocolJson.requireKey(obj, "type");
        if (obj.isNull("type")) throw new ProtocolException("Unexpected null: type");
        V0SharedDeviceType type = V0SharedDeviceType.fromWire(ProtocolJson.requireString(obj, "type"));
        return new V0SharedDevice(os, client, type);
    }
    public static Builder builder(@NonNull String os, @NonNull String client, @NonNull V0SharedDeviceType type) { return new Builder(os, client, type); }
    public static final class Builder {
        private @NonNull String os;
        private @NonNull String client;
        private @NonNull V0SharedDeviceType type;
        private Builder(@NonNull String os, @NonNull String client, @NonNull V0SharedDeviceType type) {
            this.os = java.util.Objects.requireNonNull(os, "os");
            this.client = java.util.Objects.requireNonNull(client, "client");
            this.type = java.util.Objects.requireNonNull(type, "type");
        }

        public V0SharedDevice build() { return new V0SharedDevice(os, client, type); }
    }
}