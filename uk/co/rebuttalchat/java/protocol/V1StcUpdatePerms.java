package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcUpdatePerms(java.util.List<String> perms) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_perms");
            java.util.Objects.requireNonNull(perms, "perms"); obj.put("perms", ProtocolJson.toJsonArray(perms, item -> item));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdatePerms fromJson(JSONObject obj) {
        java.util.List<String> perms = ProtocolJson.requireList(obj, "perms", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        return new V1StcUpdatePerms(perms);
    }
    public static Builder builder(java.util.List<String> perms) { return new Builder(perms); }
    public static final class Builder {
        private java.util.List<String> perms;
        private Builder(java.util.List<String> perms) {
            this.perms = java.util.Objects.requireNonNull(perms, "perms");
        }

        public V1StcUpdatePerms build() { return new V1StcUpdatePerms(perms); }
    }
}