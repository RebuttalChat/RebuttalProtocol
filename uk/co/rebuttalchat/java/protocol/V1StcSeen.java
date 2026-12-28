package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcSeen(@NonNull UserId userId, @NonNull V1SharedMessageReference ref) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcSeen {
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(ref, "ref");
    }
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
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "ref");
        if (obj.isNull("ref")) throw new ProtocolException("Unexpected null: ref");
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        return new V1StcSeen(userId, ref);
    }
    public static Builder builder(@NonNull UserId userId, @NonNull V1SharedMessageReference ref) { return new Builder(userId, ref); }
    public static final class Builder {
        private @NonNull UserId userId;
        private @NonNull V1SharedMessageReference ref;
        private Builder(@NonNull UserId userId, @NonNull V1SharedMessageReference ref) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
        }

        public V1StcSeen build() { return new V1StcSeen(userId, ref); }
    }
}