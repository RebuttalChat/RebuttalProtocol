package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcUpdateGroups(@NonNull V1SharedGroupsList groups) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcUpdateGroups {
        java.util.Objects.requireNonNull(groups, "groups");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_groups");
            java.util.Objects.requireNonNull(groups, "groups"); obj.put("groups", groups.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateGroups fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "groups");
        if (obj.isNull("groups")) throw new ProtocolException("Unexpected null: groups");
        V1SharedGroupsList groups = V1SharedGroupsList.fromJson(ProtocolJson.requireObject(obj, "groups"));
        return new V1StcUpdateGroups(groups);
    }
    public static Builder builder(@NonNull V1SharedGroupsList groups) { return new Builder(groups); }
    public static final class Builder {
        private @NonNull V1SharedGroupsList groups;
        private Builder(@NonNull V1SharedGroupsList groups) {
            this.groups = java.util.Objects.requireNonNull(groups, "groups");
        }

        public V1StcUpdateGroups build() { return new V1StcUpdateGroups(groups); }
    }
}