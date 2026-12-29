package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcServerMute(@NonNull UserId userId, @NonNull Boolean message) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcServerMute {
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(message, "message");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "server_mute");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", ProtocolJson.encodeAny(message));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcServerMute fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        Boolean message = ProtocolJson.requireBoolean(obj, "message");
        return new V1StcServerMute(userId, message);
    }
    public static Builder builder(@NonNull UserId userId, @NonNull Boolean message) { return new Builder(userId, message); }
    public static final class Builder {
        private @NonNull UserId userId;
        private @NonNull Boolean message;
        private Builder(@NonNull UserId userId, @NonNull Boolean message) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1StcServerMute build() { return new V1StcServerMute(userId, message); }
    }
}