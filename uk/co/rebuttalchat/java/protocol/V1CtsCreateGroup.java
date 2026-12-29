package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsCreateGroup(@NonNull String groupName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsCreateGroup {
        java.util.Objects.requireNonNull(groupName, "group_name");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "create_group");
            java.util.Objects.requireNonNull(groupName, "group_name"); obj.put("group_name", ProtocolJson.encodeAny(groupName));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsCreateGroup fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "group_name");
        if (obj.isNull("group_name")) throw new ProtocolException("Unexpected null: group_name");
        String groupName = ProtocolJson.requireString(obj, "group_name");
        return new V1CtsCreateGroup(groupName);
    }
    public static Builder builder(@NonNull String groupName) { return new Builder(groupName); }
    public static final class Builder {
        private @NonNull String groupName;
        private Builder(@NonNull String groupName) {
            this.groupName = java.util.Objects.requireNonNull(groupName, "group_name");
        }

        public V1CtsCreateGroup build() { return new V1CtsCreateGroup(groupName); }
    }
}