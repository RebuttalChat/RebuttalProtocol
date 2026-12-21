package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetServerMotd(String message) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_server_motd");
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetServerMotd fromJson(JSONObject obj) {
        String message = ProtocolJson.requireString(obj, "message");
        return new V1CtsSetServerMotd(message);
    }
    public static Builder builder(String message) { return new Builder(message); }
    public static final class Builder {
        private String message;
        private Builder(String message) {
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1CtsSetServerMotd build() { return new V1CtsSetServerMotd(message); }
    }
}