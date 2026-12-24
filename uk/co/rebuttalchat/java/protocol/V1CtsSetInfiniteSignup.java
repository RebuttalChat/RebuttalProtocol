package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetInfiniteSignup(String groupName) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_infinite_signup");
            obj.put("group_name", groupName == null ? JSONObject.NULL : groupName);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetInfiniteSignup fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "group_name"); String groupName = obj.isNull("group_name") ? null : ProtocolJson.requireString(obj, "group_name");
        return new V1CtsSetInfiniteSignup(groupName);
    }
    public static Builder builder(String groupName) { return new Builder(groupName); }
    public static final class Builder {
        private String groupName;
        private Builder(String groupName) {
            this.groupName = groupName;
        }

        public V1CtsSetInfiniteSignup build() { return new V1CtsSetInfiniteSignup(groupName); }
    }
}