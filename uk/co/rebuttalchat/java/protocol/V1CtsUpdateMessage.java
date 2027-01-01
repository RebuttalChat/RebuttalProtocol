package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsUpdateMessage(@NonNull V1SharedMessageUpdate message) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsUpdateMessage {
        java.util.Objects.requireNonNull(message, "message");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_message");
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", message.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpdateMessage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        V1SharedMessageUpdate message = V1SharedMessageUpdate.fromJson(ProtocolJson.requireObject(obj, "message"));
        return new V1CtsUpdateMessage(message);
    }
    public static Builder builder(@NonNull V1SharedMessageUpdate message) { return new Builder(message); }
    public static final class Builder {
        private @NonNull V1SharedMessageUpdate message;
        private Builder(@NonNull V1SharedMessageUpdate message) {
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1CtsUpdateMessage build() { return new V1CtsUpdateMessage(message); }
    }
}