package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcWarning(@NonNull String reason, @NonNull Presence<@NonNull String> reqId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcWarning {
        java.util.Objects.requireNonNull(reason, "reason");
        java.util.Objects.requireNonNull(reqId, "req_id");
        if (reqId.isNull()) throw new IllegalArgumentException("req_id cannot be null");
    }
    public @Nullable String reqIdOrNull() { return reqId.orNull(); }
    public @NonNull String requireReqId() { return reqId.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "warning");
            java.util.Objects.requireNonNull(reason, "reason"); obj.put("reason", ProtocolJson.encodeAny(reason));
            if (reqId.isValue()) obj.put("req_id", ProtocolJson.encodeAny(reqId.value()));
            else if (reqId.isNull()) throw new ProtocolException("Unexpected null: req_id");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcWarning fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "reason");
        if (obj.isNull("reason")) throw new ProtocolException("Unexpected null: reason");
        String reason = ProtocolJson.requireString(obj, "reason");
        Presence<@NonNull String> reqId;
        if (!obj.has("req_id")) {
            reqId = Presence.absent();
        } else if (obj.isNull("req_id")) {
            throw new ProtocolException("Unexpected null: req_id");
        } else {
            reqId = Presence.of(ProtocolJson.requireString(obj, "req_id"));
        }
        return new V1StcWarning(reason, reqId);
    }
    public static Builder builder(@NonNull String reason) { return new Builder(reason); }
    public static final class Builder {
        private @NonNull String reason;
        private @NonNull Presence<@NonNull String> reqId = Presence.absent();
        private Builder(@NonNull String reason) {
            this.reason = java.util.Objects.requireNonNull(reason, "reason");
        }
        public Builder reqId(@NonNull Presence<@NonNull String> reqId) {
            java.util.Objects.requireNonNull(reqId, "req_id");
            if (reqId.isNull()) throw new IllegalArgumentException("req_id cannot be null");
            this.reqId = reqId;
            return this;
        }
        public Builder reqId(@Nullable String reqId) {
            this.reqId = reqId == null ? Presence.absent() : Presence.of(reqId);
            return this;
        }
        public V1StcWarning build() { return new V1StcWarning(reason, reqId); }
    }
}