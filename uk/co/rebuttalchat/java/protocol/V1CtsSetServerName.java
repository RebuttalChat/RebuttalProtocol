package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetServerName(String name) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_server_name");
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", name);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetServerName fromJson(JSONObject obj) {
        String name = ProtocolJson.requireString(obj, "name");
        return new V1CtsSetServerName(name);
    }
    public static Builder builder(String name) { return new Builder(name); }
    public static final class Builder {
        private String name;
        private Builder(String name) {
            this.name = java.util.Objects.requireNonNull(name, "name");
        }

        public V1CtsSetServerName build() { return new V1CtsSetServerName(name); }
    }
}