package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcUpdatePerms(java.util.@NonNull List<@NonNull String> perms) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcUpdatePerms {
        java.util.Objects.requireNonNull(perms, "perms");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_perms");
            java.util.Objects.requireNonNull(perms, "perms"); obj.put("perms", ProtocolJson.toJsonArray(perms, item -> ProtocolJson.encodeAny(item)));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdatePerms fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "perms");
        if (obj.isNull("perms")) throw new ProtocolException("Unexpected null: perms");
        java.util.List<@NonNull String> perms = ProtocolJson.requireList(obj, "perms", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        return new V1StcUpdatePerms(perms);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull String> perms) { return new Builder(perms); }
    public static final class Builder {
        private java.util.@NonNull List<@NonNull String> perms;
        private Builder(java.util.@NonNull List<@NonNull String> perms) {
            this.perms = java.util.Objects.requireNonNull(perms, "perms");
        }

        public V1StcUpdatePerms build() { return new V1StcUpdatePerms(perms); }
    }
}