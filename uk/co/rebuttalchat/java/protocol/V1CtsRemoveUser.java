package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsRemoveUser(@NonNull Boolean withVengeance, @NonNull UserId userId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsRemoveUser {
        java.util.Objects.requireNonNull(withVengeance, "with_vengeance");
        java.util.Objects.requireNonNull(userId, "user_id");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "remove_user");
            java.util.Objects.requireNonNull(withVengeance, "with_vengeance"); obj.put("with_vengeance", ProtocolJson.encodeAny(withVengeance));
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsRemoveUser fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "with_vengeance");
        if (obj.isNull("with_vengeance")) throw new ProtocolException("Unexpected null: with_vengeance");
        Boolean withVengeance = ProtocolJson.requireBoolean(obj, "with_vengeance");
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        return new V1CtsRemoveUser(withVengeance, userId);
    }
    public static Builder builder(@NonNull Boolean withVengeance, @NonNull UserId userId) { return new Builder(withVengeance, userId); }
    public static final class Builder {
        private @NonNull Boolean withVengeance;
        private @NonNull UserId userId;
        private Builder(@NonNull Boolean withVengeance, @NonNull UserId userId) {
            this.withVengeance = java.util.Objects.requireNonNull(withVengeance, "with_vengeance");
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
        }

        public V1CtsRemoveUser build() { return new V1CtsRemoveUser(withVengeance, userId); }
    }
}