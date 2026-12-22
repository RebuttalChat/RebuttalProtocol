package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsRemoveMessage(V1SharedMessageReference ref) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "remove_message");
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsRemoveMessage fromJson(JSONObject obj) {
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        return new V1CtsRemoveMessage(ref);
    }
    public static Builder builder(V1SharedMessageReference ref) { return new Builder(ref); }
    public static final class Builder {
        private V1SharedMessageReference ref;
        private Builder(V1SharedMessageReference ref) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
        }

        public V1CtsRemoveMessage build() { return new V1CtsRemoveMessage(ref); }
    }
}