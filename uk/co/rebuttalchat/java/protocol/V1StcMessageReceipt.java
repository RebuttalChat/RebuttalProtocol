package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcMessageReceipt(String reqId, V1SharedMessageReference ref) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message_receipt");
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", reqId);
            if (ref != null) obj.put("ref", ref.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcMessageReceipt fromJson(JSONObject obj) {
        String reqId = ProtocolJson.requireString(obj, "req_id");
        V1SharedMessageReference ref = ProtocolJson.isAbsentOrNull(obj, "ref") ? null : V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        return new V1StcMessageReceipt(reqId, ref);
    }
    public static Builder builder(String reqId) { return new Builder(reqId); }
    public static final class Builder {
        private String reqId;
        private V1SharedMessageReference ref;
        private Builder(String reqId) {
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }
        public Builder ref(V1SharedMessageReference ref) { this.ref = ref; return this; }
        public V1StcMessageReceipt build() { return new V1StcMessageReceipt(reqId, ref); }
    }
}