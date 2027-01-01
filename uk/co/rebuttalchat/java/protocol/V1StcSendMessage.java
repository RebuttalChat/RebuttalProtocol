package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcSendMessage(@NonNull V1SharedMessageReal message) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcSendMessage {
        java.util.Objects.requireNonNull(message, "message");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "send_message");
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcSendMessage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        V1SharedMessageReal message = V1SharedMessageReal.fromJson(ProtocolJson.requireObject(obj, "message"));
        return new V1StcSendMessage(message);
    }
    public static Builder builder(@NonNull V1SharedMessageReal message) { return new Builder(message); }
    public static final class Builder {
        private @NonNull V1SharedMessageReal message;
        private Builder(@NonNull V1SharedMessageReal message) {
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1StcSendMessage build() { return new V1StcSendMessage(message); }
    }
}