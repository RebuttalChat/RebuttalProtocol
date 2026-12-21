package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetStorage(String storage) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_storage");
            java.util.Objects.requireNonNull(storage, "storage"); obj.put("storage", storage);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetStorage fromJson(JSONObject obj) {
        String storage = ProtocolJson.requireString(obj, "storage");
        return new V1CtsSetStorage(storage);
    }
    public static Builder builder(String storage) { return new Builder(storage); }
    public static final class Builder {
        private String storage;
        private Builder(String storage) {
            this.storage = java.util.Objects.requireNonNull(storage, "storage");
        }

        public V1CtsSetStorage build() { return new V1CtsSetStorage(storage); }
    }
}