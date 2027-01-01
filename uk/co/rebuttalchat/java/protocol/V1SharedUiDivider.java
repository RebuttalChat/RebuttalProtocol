package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiDivider() implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "divider");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiDivider fromJson(JSONObject obj) {
        return new V1SharedUiDivider();
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {

        private Builder() {

        }

        public V1SharedUiDivider build() { return new V1SharedUiDivider(); }
    }
}