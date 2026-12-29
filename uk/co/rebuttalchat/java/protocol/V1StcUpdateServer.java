package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcUpdateServer(@NonNull String name, @NonNull String img, @NonNull String message) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcUpdateServer {
        java.util.Objects.requireNonNull(name, "name");
        java.util.Objects.requireNonNull(img, "img");
        java.util.Objects.requireNonNull(message, "message");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_server");
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", ProtocolJson.encodeAny(name));
            java.util.Objects.requireNonNull(img, "img"); obj.put("img", ProtocolJson.encodeAny(img));
            java.util.Objects.requireNonNull(message, "message"); obj.put("message", ProtocolJson.encodeAny(message));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUpdateServer fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "name");
        if (obj.isNull("name")) throw new ProtocolException("Unexpected null: name");
        String name = ProtocolJson.requireString(obj, "name");
        ProtocolJson.requireKey(obj, "img");
        if (obj.isNull("img")) throw new ProtocolException("Unexpected null: img");
        String img = ProtocolJson.requireString(obj, "img");
        ProtocolJson.requireKey(obj, "message");
        if (obj.isNull("message")) throw new ProtocolException("Unexpected null: message");
        String message = ProtocolJson.requireString(obj, "message");
        return new V1StcUpdateServer(name, img, message);
    }
    public static Builder builder(@NonNull String name, @NonNull String img, @NonNull String message) { return new Builder(name, img, message); }
    public static final class Builder {
        private @NonNull String name;
        private @NonNull String img;
        private @NonNull String message;
        private Builder(@NonNull String name, @NonNull String img, @NonNull String message) {
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.img = java.util.Objects.requireNonNull(img, "img");
            this.message = java.util.Objects.requireNonNull(message, "message");
        }

        public V1StcUpdateServer build() { return new V1StcUpdateServer(name, img, message); }
    }
}