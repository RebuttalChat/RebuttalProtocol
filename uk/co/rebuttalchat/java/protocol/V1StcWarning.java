package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcWarning(String reason, String reqId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "warning");
            java.util.Objects.requireNonNull(reason, "reason"); obj.put("reason", reason);
            if (reqId != null) obj.put("req_id", reqId);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcWarning fromJson(JSONObject obj) {
        String reason = ProtocolJson.requireString(obj, "reason");
        String reqId = ProtocolJson.isAbsentOrNull(obj, "req_id") ? null : ProtocolJson.requireString(obj, "req_id");
        return new V1StcWarning(reason, reqId);
    }
    public static Builder builder(String reason) { return new Builder(reason); }
    public static final class Builder {
        private String reason;
        private String reqId;
        private Builder(String reason) {
            this.reason = java.util.Objects.requireNonNull(reason, "reason");
        }
        public Builder reqId(String reqId) { this.reqId = reqId; return this; }
        public V1StcWarning build() { return new V1StcWarning(reason, reqId); }
    }
}