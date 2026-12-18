package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetUserGroup(UserId userId, String groupName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_user_group");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(groupName, "group_name"); obj.put("group_name", groupName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetUserGroup fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        String groupName = ProtocolJson.requireString(obj, "group_name");
        return new V1CtsSetUserGroup(userId, groupName);
    }
    public static Builder builder(UserId userId, String groupName) { return new Builder(userId, groupName); }
    public static final class Builder {
        private UserId userId;
        private String groupName;
        private Builder(UserId userId, String groupName) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.groupName = java.util.Objects.requireNonNull(groupName, "group_name");
        }

        public V1CtsSetUserGroup build() { return new V1CtsSetUserGroup(userId, groupName); }
    }
}