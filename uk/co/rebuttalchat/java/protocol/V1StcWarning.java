package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcWarning(@NonNull String reason) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcWarning {
        java.util.Objects.requireNonNull(reason, "reason");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "warning");
            java.util.Objects.requireNonNull(reason, "reason"); obj.put("reason", reason);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcWarning fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "reason");
        if (obj.isNull("reason")) throw new ProtocolException("Unexpected null: reason");
        String reason = ProtocolJson.requireString(obj, "reason");
        return new V1StcWarning(reason);
    }
    public static Builder builder(@NonNull String reason) { return new Builder(reason); }
    public static final class Builder {
        private @NonNull String reason;
        private Builder(@NonNull String reason) {
            this.reason = java.util.Objects.requireNonNull(reason, "reason");
        }

        public V1StcWarning build() { return new V1StcWarning(reason); }
    }
}