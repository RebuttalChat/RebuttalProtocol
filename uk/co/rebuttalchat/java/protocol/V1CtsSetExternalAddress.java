package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetExternalAddress(String externalDomain, Integer externalPort) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_external_address");
            obj.put("external_domain", externalDomain == null ? JSONObject.NULL : externalDomain);
            obj.put("external_port", externalPort == null ? JSONObject.NULL : externalPort);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetExternalAddress fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "external_domain"); String externalDomain = obj.isNull("external_domain") ? null : ProtocolJson.requireString(obj, "external_domain");
        ProtocolJson.requireKey(obj, "external_port"); Integer externalPort = obj.isNull("external_port") ? null : ProtocolJson.requireInt(obj, "external_port");
        return new V1CtsSetExternalAddress(externalDomain, externalPort);
    }
    public static Builder builder(String externalDomain, Integer externalPort) { return new Builder(externalDomain, externalPort); }
    public static final class Builder {
        private String externalDomain;
        private Integer externalPort;
        private Builder(String externalDomain, Integer externalPort) {
            this.externalDomain = externalDomain;
            this.externalPort = externalPort;
        }

        public V1CtsSetExternalAddress build() { return new V1CtsSetExternalAddress(externalDomain, externalPort); }
    }
}