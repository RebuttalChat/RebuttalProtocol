package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcUpdateServer(String name, String img, String message) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_server");
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", name);
            java.util.Objects.requireNonNull(img, "img"); obj.put("img", img);
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateServer fromJson(JSONObject obj) {
        String name = ProtocolJson.requireString(obj, "name");
        String img = ProtocolJson.requireString(obj, "img");
        String message = ProtocolJson.requireString(obj, "message");
        return new V1StcUpdateServer(name, img, message);
    }
    public static Builder builder(String name, String img, String message) { return new Builder(name, img, message); }
    public static final class Builder {
        private String name;
        private String img;
        private String message;
        private Builder(String name, String img, String message) {
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.img = java.util.Objects.requireNonNull(img, "img");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1StcUpdateServer build() { return new V1StcUpdateServer(name, img, message); }
    }
}