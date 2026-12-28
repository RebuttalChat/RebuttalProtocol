package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsRemoveMessage(@NonNull V1SharedMessageReference ref) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsRemoveMessage {
        java.util.Objects.requireNonNull(ref, "ref");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "remove_message");
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsRemoveMessage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "ref");
        if (obj.isNull("ref")) throw new ProtocolException("Unexpected null: ref");
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        return new V1CtsRemoveMessage(ref);
    }
    public static Builder builder(@NonNull V1SharedMessageReference ref) { return new Builder(ref); }
    public static final class Builder {
        private @NonNull V1SharedMessageReference ref;
        private Builder(@NonNull V1SharedMessageReference ref) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
        }

        public V1CtsRemoveMessage build() { return new V1CtsRemoveMessage(ref); }
    }
}