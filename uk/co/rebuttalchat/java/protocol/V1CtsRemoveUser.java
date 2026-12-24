package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsRemoveUser(Boolean withVengeance, UserId userId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "remove_user");
            java.util.Objects.requireNonNull(withVengeance, "with_vengeance"); obj.put("with_vengeance", withVengeance);
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsRemoveUser fromJson(JSONObject obj) {
        Boolean withVengeance = ProtocolJson.requireBoolean(obj, "with_vengeance");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        return new V1CtsRemoveUser(withVengeance, userId);
    }
    public static Builder builder(Boolean withVengeance, UserId userId) { return new Builder(withVengeance, userId); }
    public static final class Builder {
        private Boolean withVengeance;
        private UserId userId;
        private Builder(Boolean withVengeance, UserId userId) {
            this.withVengeance = java.util.Objects.requireNonNull(withVengeance, "with_vengeance");
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
        }

        public V1CtsRemoveUser build() { return new V1CtsRemoveUser(withVengeance, userId); }
    }
}