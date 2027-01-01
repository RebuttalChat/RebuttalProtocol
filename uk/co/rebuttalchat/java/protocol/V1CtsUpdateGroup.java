package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsUpdateGroup(@NonNull String groupName, java.util.@NonNull List<@NonNull V1SharedGroupChange> changes) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsUpdateGroup {
        java.util.Objects.requireNonNull(groupName, "group_name");
        java.util.Objects.requireNonNull(changes, "changes");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_group");
            java.util.Objects.requireNonNull(groupName, "group_name"); obj.put("group_name", ProtocolJson.encodeAny(groupName));
            java.util.Objects.requireNonNull(changes, "changes"); obj.put("changes", ProtocolJson.toJsonArray(changes, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpdateGroup fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "group_name");
        if (obj.isNull("group_name")) throw new ProtocolException("Unexpected null: group_name");
        String groupName = ProtocolJson.requireString(obj, "group_name");
        ProtocolJson.requireKey(obj, "changes");
        if (obj.isNull("changes")) throw new ProtocolException("Unexpected null: changes");
        java.util.List<@NonNull V1SharedGroupChange> changes = ProtocolJson.requireList(obj, "changes", (arr, i) -> V1SharedGroupChange.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1CtsUpdateGroup(groupName, changes);
    }
    public static Builder builder(@NonNull String groupName, java.util.@NonNull List<@NonNull V1SharedGroupChange> changes) { return new Builder(groupName, changes); }
    public static final class Builder {
        private @NonNull String groupName;
        private java.util.@NonNull List<@NonNull V1SharedGroupChange> changes;
        private Builder(@NonNull String groupName, java.util.@NonNull List<@NonNull V1SharedGroupChange> changes) {
            this.groupName = java.util.Objects.requireNonNull(groupName, "group_name");
            this.changes = java.util.Objects.requireNonNull(changes, "changes");
        }

        public V1CtsUpdateGroup build() { return new V1CtsUpdateGroup(groupName, changes); }
    }
}