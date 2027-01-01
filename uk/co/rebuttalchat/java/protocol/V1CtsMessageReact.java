package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsMessageReact(@NonNull V1SharedMessageReference ref, @NonNull String reaction) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsMessageReact {
        java.util.Objects.requireNonNull(ref, "ref");
        java.util.Objects.requireNonNull(reaction, "reaction");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message_react");
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            java.util.Objects.requireNonNull(reaction, "reaction"); obj.put("reaction", ProtocolJson.encodeAny(reaction));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsMessageReact fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "ref");
        if (obj.isNull("ref")) throw new ProtocolException("Unexpected null: ref");
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        ProtocolJson.requireKey(obj, "reaction");
        if (obj.isNull("reaction")) throw new ProtocolException("Unexpected null: reaction");
        String reaction = ProtocolJson.requireString(obj, "reaction");
        return new V1CtsMessageReact(ref, reaction);
    }
    public static Builder builder(@NonNull V1SharedMessageReference ref, @NonNull String reaction) { return new Builder(ref, reaction); }
    public static final class Builder {
        private @NonNull V1SharedMessageReference ref;
        private @NonNull String reaction;
        private Builder(@NonNull V1SharedMessageReference ref, @NonNull String reaction) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
            this.reaction = java.util.Objects.requireNonNull(reaction, "reaction");
        }

        public V1CtsMessageReact build() { return new V1CtsMessageReact(ref, reaction); }
    }
}