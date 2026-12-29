package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsSetUserGroup(@NonNull UserId userId, @NonNull String groupName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsSetUserGroup {
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(groupName, "group_name");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_user_group");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(groupName, "group_name"); obj.put("group_name", ProtocolJson.encodeAny(groupName));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetUserGroup fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "group_name");
        if (obj.isNull("group_name")) throw new ProtocolException("Unexpected null: group_name");
        String groupName = ProtocolJson.requireString(obj, "group_name");
        return new V1CtsSetUserGroup(userId, groupName);
    }
    public static Builder builder(@NonNull UserId userId, @NonNull String groupName) { return new Builder(userId, groupName); }
    public static final class Builder {
        private @NonNull UserId userId;
        private @NonNull String groupName;
        private Builder(@NonNull UserId userId, @NonNull String groupName) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.groupName = java.util.Objects.requireNonNull(groupName, "group_name");
        }

        public V1CtsSetUserGroup build() { return new V1CtsSetUserGroup(userId, groupName); }
    }
}