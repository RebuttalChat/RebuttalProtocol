package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsInvite(String groupName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "invite");
            java.util.Objects.requireNonNull(groupName, "group_name"); obj.put("group_name", groupName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsInvite fromJson(JSONObject obj) {
        String groupName = ProtocolJson.requireString(obj, "group_name");
        return new V1CtsInvite(groupName);
    }
    public static Builder builder(String groupName) { return new Builder(groupName); }
    public static final class Builder {
        private String groupName;
        private Builder(String groupName) {
            this.groupName = java.util.Objects.requireNonNull(groupName, "group_name");
        }

        public V1CtsInvite build() { return new V1CtsInvite(groupName); }
    }
}