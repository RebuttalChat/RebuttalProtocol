package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsSetGravatarFallback(@NonNull String gravatarFallback) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsSetGravatarFallback {
        java.util.Objects.requireNonNull(gravatarFallback, "gravatar_fallback");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "set_gravatar_fallback");
            java.util.Objects.requireNonNull(gravatarFallback, "gravatar_fallback"); obj.put("gravatar_fallback", ProtocolJson.encodeAny(gravatarFallback));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsSetGravatarFallback fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "gravatar_fallback");
        if (obj.isNull("gravatar_fallback")) throw new ProtocolException("Unexpected null: gravatar_fallback");
        String gravatarFallback = ProtocolJson.requireString(obj, "gravatar_fallback");
        return new V1CtsSetGravatarFallback(gravatarFallback);
    }
    public static Builder builder(@NonNull String gravatarFallback) { return new Builder(gravatarFallback); }
    public static final class Builder {
        private @NonNull String gravatarFallback;
        private Builder(@NonNull String gravatarFallback) {
            this.gravatarFallback = java.util.Objects.requireNonNull(gravatarFallback, "gravatar_fallback");
        }

        public V1CtsSetGravatarFallback build() { return new V1CtsSetGravatarFallback(gravatarFallback); }
    }
}