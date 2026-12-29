package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsSetServerImage(@Nullable String path) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public @NonNull String requirePath() { return java.util.Objects.requireNonNull(path, "path"); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_server_image");
            obj.put("path", path == null ? JSONObject.NULL : ProtocolJson.encodeAny(path));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetServerImage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "path"); String path = obj.isNull("path") ? null : ProtocolJson.requireString(obj, "path");
        return new V1CtsSetServerImage(path);
    }
    public static Builder builder(@Nullable String path) { return new Builder(path); }
    public static final class Builder {
        private @Nullable String path;
        private Builder(@Nullable String path) {
            this.path = path;
        }

        public V1CtsSetServerImage build() { return new V1CtsSetServerImage(path); }
    }
}