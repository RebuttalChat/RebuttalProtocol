package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcMessageReacts(@NonNull V1SharedMessageReference ref, @NonNull V1SharedReacts value) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcMessageReacts {
        java.util.Objects.requireNonNull(ref, "ref");
        java.util.Objects.requireNonNull(value, "value");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message_react");
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", value.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcMessageReacts fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "ref");
        if (obj.isNull("ref")) throw new ProtocolException("Unexpected null: ref");
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        V1SharedReacts value = V1SharedReacts.fromJson(ProtocolJson.requireObject(obj, "value"));
        return new V1StcMessageReacts(ref, value);
    }
    public static Builder builder(@NonNull V1SharedMessageReference ref, @NonNull V1SharedReacts value) { return new Builder(ref, value); }
    public static final class Builder {
        private @NonNull V1SharedMessageReference ref;
        private @NonNull V1SharedReacts value;
        private Builder(@NonNull V1SharedMessageReference ref, @NonNull V1SharedReacts value) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }

        public V1StcMessageReacts build() { return new V1StcMessageReacts(ref, value); }
    }
}