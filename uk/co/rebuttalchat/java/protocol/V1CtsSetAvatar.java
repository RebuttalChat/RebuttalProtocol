package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetAvatar(String path) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_avatar");
            obj.put("path", path == null ? JSONObject.NULL : path);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetAvatar fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "path"); String path = obj.isNull("path") ? null : ProtocolJson.requireString(obj, "path");
        return new V1CtsSetAvatar(path);
    }
    public static Builder builder(String path) { return new Builder(path); }
    public static final class Builder {
        private String path;
        private Builder(String path) {
            this.path = path;
        }

        public V1CtsSetAvatar build() { return new V1CtsSetAvatar(path); }
    }
}