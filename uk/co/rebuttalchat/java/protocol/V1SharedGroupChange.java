package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedGroupChange(String add, String remove) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            if (add != null) obj.put("add", add);
            if (remove != null) obj.put("remove", remove);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedGroupChange fromJson(JSONObject obj) {
        String add = ProtocolJson.isAbsentOrNull(obj, "add") ? null : ProtocolJson.requireString(obj, "add");
        String remove = ProtocolJson.isAbsentOrNull(obj, "remove") ? null : ProtocolJson.requireString(obj, "remove");
        return new V1SharedGroupChange(add, remove);
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {
        private String add;
        private String remove;
        private Builder() {

        }
        public Builder add(String add) { this.add = add; return this; }
        public Builder remove(String remove) { this.remove = remove; return this; }
        public V1SharedGroupChange build() { return new V1SharedGroupChange(add, remove); }
    }
}