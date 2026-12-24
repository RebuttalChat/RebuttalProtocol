package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedContextMenu(String label, String permissionRequired, String option) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", label);
            java.util.Objects.requireNonNull(permissionRequired, "permission_required"); obj.put("permission_required", permissionRequired);
            java.util.Objects.requireNonNull(option, "option"); obj.put("option", option);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedContextMenu fromJson(JSONObject obj) {
        String label = ProtocolJson.requireString(obj, "label");
        String permissionRequired = ProtocolJson.requireString(obj, "permission_required");
        String option = ProtocolJson.requireString(obj, "option");
        return new V1SharedContextMenu(label, permissionRequired, option);
    }
    public static Builder builder(String label, String permissionRequired, String option) { return new Builder(label, permissionRequired, option); }
    public static final class Builder {
        private String label;
        private String permissionRequired;
        private String option;
        private Builder(String label, String permissionRequired, String option) {
            this.label = java.util.Objects.requireNonNull(label, "label");
            this.permissionRequired = java.util.Objects.requireNonNull(permissionRequired, "permission_required");
            this.option = java.util.Objects.requireNonNull(option, "option");
        }

        public V1SharedContextMenu build() { return new V1SharedContextMenu(label, permissionRequired, option); }
    }
}