package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsSetStorage(@NonNull String storage) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsSetStorage {
        java.util.Objects.requireNonNull(storage, "storage");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_storage");
            java.util.Objects.requireNonNull(storage, "storage"); obj.put("storage", ProtocolJson.encodeAny(storage));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetStorage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "storage");
        if (obj.isNull("storage")) throw new ProtocolException("Unexpected null: storage");
        String storage = ProtocolJson.requireString(obj, "storage");
        return new V1CtsSetStorage(storage);
    }
    public static Builder builder(@NonNull String storage) { return new Builder(storage); }
    public static final class Builder {
        private @NonNull String storage;
        private Builder(@NonNull String storage) {
            this.storage = java.util.Objects.requireNonNull(storage, "storage");
        }

        public V1CtsSetStorage build() { return new V1CtsSetStorage(storage); }
    }
}