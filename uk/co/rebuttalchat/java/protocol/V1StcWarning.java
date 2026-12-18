package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcWarning(String reason) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "warning");
            java.util.Objects.requireNonNull(reason, "reason"); obj.put("reason", reason);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcWarning fromJson(JSONObject obj) {
        String reason = ProtocolJson.requireString(obj, "reason");
        return new V1StcWarning(reason);
    }
    public static Builder builder(String reason) { return new Builder(reason); }
    public static final class Builder {
        private String reason;
        private Builder(String reason) {
            this.reason = java.util.Objects.requireNonNull(reason, "reason");
        }

        public V1StcWarning build() { return new V1StcWarning(reason); }
    }
}