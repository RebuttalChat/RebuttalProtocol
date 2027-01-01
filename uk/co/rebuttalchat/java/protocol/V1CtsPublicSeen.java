package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsPublicSeen(@NonNull Boolean value) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsPublicSeen {
        java.util.Objects.requireNonNull(value, "value");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "public_seen");
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsPublicSeen fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        Boolean value = ProtocolJson.requireBoolean(obj, "value");
        return new V1CtsPublicSeen(value);
    }
    public static Builder builder(@NonNull Boolean value) { return new Builder(value); }
    public static final class Builder {
        private @NonNull Boolean value;
        private Builder(@NonNull Boolean value) {
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1CtsPublicSeen build() { return new V1CtsPublicSeen(value); }
    }
}