package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V0StcLoginChallenge(V0SharedLoginChallengeReason reason, String message) implements uk.co.rebuttalchat.java.protocol.V0StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "login_challenge");
            java.util.Objects.requireNonNull(reason, "reason"); obj.put("reason", reason.wireValue());
            if (message != null) obj.put("message", message);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0StcLoginChallenge fromJson(JSONObject obj) {
        V0SharedLoginChallengeReason reason = V0SharedLoginChallengeReason.fromWire(ProtocolJson.requireString(obj, "reason"));
        String message = ProtocolJson.isAbsentOrNull(obj, "message") ? null : ProtocolJson.requireString(obj, "message");
        return new V0StcLoginChallenge(reason, message);
    }
    public static Builder builder(V0SharedLoginChallengeReason reason) { return new Builder(reason); }
    public static final class Builder {
        private V0SharedLoginChallengeReason reason;
        private String message;
        private Builder(V0SharedLoginChallengeReason reason) {
            this.reason = java.util.Objects.requireNonNull(reason, "reason");
        }
        public Builder message(String message) { this.message = message; return this; }
        public V0StcLoginChallenge build() { return new V0StcLoginChallenge(reason, message); }
    }
}