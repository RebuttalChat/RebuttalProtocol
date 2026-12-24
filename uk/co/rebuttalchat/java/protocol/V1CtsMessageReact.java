package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsMessageReact(V1SharedMessageReference ref, String reaction) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message_react");
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            java.util.Objects.requireNonNull(reaction, "reaction"); obj.put("reaction", reaction);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsMessageReact fromJson(JSONObject obj) {
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        String reaction = ProtocolJson.requireString(obj, "reaction");
        return new V1CtsMessageReact(ref, reaction);
    }
    public static Builder builder(V1SharedMessageReference ref, String reaction) { return new Builder(ref, reaction); }
    public static final class Builder {
        private V1SharedMessageReference ref;
        private String reaction;
        private Builder(V1SharedMessageReference ref, String reaction) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
            this.reaction = java.util.Objects.requireNonNull(reaction, "reaction");
        }

        public V1CtsMessageReact build() { return new V1CtsMessageReact(ref, reaction); }
    }
}