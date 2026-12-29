package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsServerMute(@NonNull UserId userId, @NonNull Boolean suppress) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsServerMute {
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(suppress, "suppress");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "server_mute");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(suppress, "suppress"); obj.put("suppress", ProtocolJson.encodeAny(suppress));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsServerMute fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "suppress");
        if (obj.isNull("suppress")) throw new ProtocolException("Unexpected null: suppress");
        Boolean suppress = ProtocolJson.requireBoolean(obj, "suppress");
        return new V1CtsServerMute(userId, suppress);
    }
    public static Builder builder(@NonNull UserId userId, @NonNull Boolean suppress) { return new Builder(userId, suppress); }
    public static final class Builder {
        private @NonNull UserId userId;
        private @NonNull Boolean suppress;
        private Builder(@NonNull UserId userId, @NonNull Boolean suppress) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.suppress = java.util.Objects.requireNonNull(suppress, "suppress");
        }

        public V1CtsServerMute build() { return new V1CtsServerMute(userId, suppress); }
    }
}