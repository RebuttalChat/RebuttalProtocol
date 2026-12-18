package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcServerConfig(V1SharedServerConfig config) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "server_config");
            java.util.Objects.requireNonNull(config, "config"); obj.put("config", config.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcServerConfig fromJson(JSONObject obj) {
        V1SharedServerConfig config = V1SharedServerConfig.fromJson(ProtocolJson.requireObject(obj, "config"));
        return new V1StcServerConfig(config);
    }
    public static Builder builder(V1SharedServerConfig config) { return new Builder(config); }
    public static final class Builder {
        private V1SharedServerConfig config;
        private Builder(V1SharedServerConfig config) {
            this.config = java.util.Objects.requireNonNull(config, "config");
        }

        public V1StcServerConfig build() { return new V1StcServerConfig(config); }
    }
}