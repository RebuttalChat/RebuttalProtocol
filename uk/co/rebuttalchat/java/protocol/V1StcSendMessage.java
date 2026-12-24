package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcSendMessage(V1SharedMessageReal message) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "send_message");
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcSendMessage fromJson(JSONObject obj) {
        V1SharedMessageReal message = V1SharedMessageReal.fromJson(ProtocolJson.requireObject(obj, "message"));
        return new V1StcSendMessage(message);
    }
    public static Builder builder(V1SharedMessageReal message) { return new Builder(message); }
    public static final class Builder {
        private V1SharedMessageReal message;
        private Builder(V1SharedMessageReal message) {
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1StcSendMessage build() { return new V1StcSendMessage(message); }
    }
}