package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcDisconnect(@NonNull UserId userId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcDisconnect {
        java.util.Objects.requireNonNull(userId, "user_id");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "disconnect");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcDisconnect fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        return new V1StcDisconnect(userId);
    }
    public static Builder builder(@NonNull UserId userId) { return new Builder(userId); }
    public static final class Builder {
        private @NonNull UserId userId;
        private Builder(@NonNull UserId userId) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
        }

        public V1StcDisconnect build() { return new V1StcDisconnect(userId); }
    }
}