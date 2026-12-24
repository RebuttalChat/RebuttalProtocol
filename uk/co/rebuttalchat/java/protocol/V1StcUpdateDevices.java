package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcUpdateDevices(java.util.List<V1SharedDeviceMetadata> devices) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_devices");
            java.util.Objects.requireNonNull(devices, "devices"); obj.put("devices", ProtocolJson.toJsonArray(devices, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateDevices fromJson(JSONObject obj) {
        java.util.List<V1SharedDeviceMetadata> devices = ProtocolJson.requireList(obj, "devices", (arr, i) -> V1SharedDeviceMetadata.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcUpdateDevices(devices);
    }
    public static Builder builder(java.util.List<V1SharedDeviceMetadata> devices) { return new Builder(devices); }
    public static final class Builder {
        private java.util.List<V1SharedDeviceMetadata> devices;
        private Builder(java.util.List<V1SharedDeviceMetadata> devices) {
            this.devices = java.util.Objects.requireNonNull(devices, "devices");
        }

        public V1StcUpdateDevices build() { return new V1StcUpdateDevices(devices); }
    }
}