package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedContextMenu(@NonNull String label, @NonNull String permissionRequired, @NonNull String option) {
    public V1SharedContextMenu {
        java.util.Objects.requireNonNull(label, "label");
        java.util.Objects.requireNonNull(permissionRequired, "permission_required");
        java.util.Objects.requireNonNull(option, "option");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", ProtocolJson.encodeAny(label));
            java.util.Objects.requireNonNull(permissionRequired, "permission_required"); obj.put("permission_required", ProtocolJson.encodeAny(permissionRequired));
            java.util.Objects.requireNonNull(option, "option"); obj.put("option", ProtocolJson.encodeAny(option));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedContextMenu fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "label");
        if (obj.isNull("label")) throw new ProtocolException("Unexpected null: label");
        String label = ProtocolJson.requireString(obj, "label");
        ProtocolJson.requireKey(obj, "permission_required");
        if (obj.isNull("permission_required")) throw new ProtocolException("Unexpected null: permission_required");
        String permissionRequired = ProtocolJson.requireString(obj, "permission_required");
        ProtocolJson.requireKey(obj, "option");
        if (obj.isNull("option")) throw new ProtocolException("Unexpected null: option");
        String option = ProtocolJson.requireString(obj, "option");
        return new V1SharedContextMenu(label, permissionRequired, option);
    }
    public static Builder builder(@NonNull String label, @NonNull String permissionRequired, @NonNull String option) { return new Builder(label, permissionRequired, option); }
    public static final class Builder {
        private @NonNull String label;
        private @NonNull String permissionRequired;
        private @NonNull String option;
        private Builder(@NonNull String label, @NonNull String permissionRequired, @NonNull String option) {
            this.label = java.util.Objects.requireNonNull(label, "label");
            this.permissionRequired = java.util.Objects.requireNonNull(permissionRequired, "permission_required");
            this.option = java.util.Objects.requireNonNull(option, "option");
        }

        public V1SharedContextMenu build() { return new V1SharedContextMenu(label, permissionRequired, option); }
    }
}