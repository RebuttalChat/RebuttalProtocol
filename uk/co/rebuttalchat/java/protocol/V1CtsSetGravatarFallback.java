package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsSetGravatarFallback(String gravatarFallback) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_gravatar_fallback");
            java.util.Objects.requireNonNull(gravatarFallback, "gravatar_fallback"); obj.put("gravatar_fallback", gravatarFallback);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetGravatarFallback fromJson(JSONObject obj) {
        String gravatarFallback = ProtocolJson.requireString(obj, "gravatar_fallback");
        return new V1CtsSetGravatarFallback(gravatarFallback);
    }
    public static Builder builder(String gravatarFallback) { return new Builder(gravatarFallback); }
    public static final class Builder {
        private String gravatarFallback;
        private Builder(String gravatarFallback) {
            this.gravatarFallback = java.util.Objects.requireNonNull(gravatarFallback, "gravatar_fallback");
        }

        public V1CtsSetGravatarFallback build() { return new V1CtsSetGravatarFallback(gravatarFallback); }
    }
}