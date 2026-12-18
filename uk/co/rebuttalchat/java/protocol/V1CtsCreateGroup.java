package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsCreateGroup(String groupName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "create_group");
            java.util.Objects.requireNonNull(groupName, "group_name"); obj.put("group_name", groupName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsCreateGroup fromJson(JSONObject obj) {
        String groupName = ProtocolJson.requireString(obj, "group_name");
        return new V1CtsCreateGroup(groupName);
    }
    public static Builder builder(String groupName) { return new Builder(groupName); }
    public static final class Builder {
        private String groupName;
        private Builder(String groupName) {
            this.groupName = java.util.Objects.requireNonNull(groupName, "group_name");
        }

        public V1CtsCreateGroup build() { return new V1CtsCreateGroup(groupName); }
    }
}