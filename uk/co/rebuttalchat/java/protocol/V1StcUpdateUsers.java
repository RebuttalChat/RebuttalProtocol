package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcUpdateUsers(java.util.@NonNull List<@NonNull V1SharedUser> userList) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcUpdateUsers {
        java.util.Objects.requireNonNull(userList, "user_list");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_users");
            java.util.Objects.requireNonNull(userList, "user_list"); obj.put("user_list", ProtocolJson.toJsonArray(userList, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateUsers fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_list");
        if (obj.isNull("user_list")) throw new ProtocolException("Unexpected null: user_list");
        java.util.List<@NonNull V1SharedUser> userList = ProtocolJson.requireList(obj, "user_list", (arr, i) -> V1SharedUser.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1StcUpdateUsers(userList);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull V1SharedUser> userList) { return new Builder(userList); }
    public static final class Builder {
        private java.util.@NonNull List<@NonNull V1SharedUser> userList;
        private Builder(java.util.@NonNull List<@NonNull V1SharedUser> userList) {
            this.userList = java.util.Objects.requireNonNull(userList, "user_list");
        }

        public V1StcUpdateUsers build() { return new V1StcUpdateUsers(userList); }
    }
}