package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcSeen(UserId userId, V1SharedMessageReference ref) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "update_seen");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcSeen fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        return new V1StcSeen(userId, ref);
    }
    public static Builder builder(UserId userId, V1SharedMessageReference ref) { return new Builder(userId, ref); }
    public static final class Builder {
        private UserId userId;
        private V1SharedMessageReference ref;
        private Builder(UserId userId, V1SharedMessageReference ref) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
        }

        public V1StcSeen build() { return new V1StcSeen(userId, ref); }
    }
}