package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcMessageReacts(V1SharedMessageReference ref, Object value) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message_react");
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcMessageReacts fromJson(JSONObject obj) {
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        Object value = ProtocolJson.requireAny(obj, "value");
        return new V1StcMessageReacts(ref, value);
    }
    public static Builder builder(V1SharedMessageReference ref, Object value) { return new Builder(ref, value); }
    public static final class Builder {
        private V1SharedMessageReference ref;
        private Object value;
        private Builder(V1SharedMessageReference ref, Object value) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1StcMessageReacts build() { return new V1StcMessageReacts(ref, value); }
    }
}