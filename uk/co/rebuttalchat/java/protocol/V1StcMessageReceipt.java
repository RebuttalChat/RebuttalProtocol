package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcMessageReceipt(@NonNull String reqId, @NonNull Presence<@NonNull V1SharedMessageReference> ref) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcMessageReceipt {
        java.util.Objects.requireNonNull(reqId, "req_id");
        java.util.Objects.requireNonNull(ref, "ref");
        if (ref.isNull()) throw new IllegalArgumentException("ref cannot be null");
    }
    public @Nullable V1SharedMessageReference refOrNull() { return ref.orNull(); }
    public @NonNull V1SharedMessageReference requireRef() { return ref.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "message_receipt");
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", ProtocolJson.encodeAny(reqId));
            if (ref.isValue()) obj.put("ref", ref.value().toJson());
            else if (ref.isNull()) throw new ProtocolException("Unexpected null: ref");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcMessageReceipt fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "req_id");
        if (obj.isNull("req_id")) throw new ProtocolException("Unexpected null: req_id");
        String reqId = ProtocolJson.requireString(obj, "req_id");
        Presence<@NonNull V1SharedMessageReference> ref;
        if (!obj.has("ref")) {
            ref = Presence.absent();
        } else if (obj.isNull("ref")) {
            throw new ProtocolException("Unexpected null: ref");
        } else {
            ref = Presence.of(V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref")));
        }
        return new V1StcMessageReceipt(reqId, ref);
    }
    public static Builder builder(@NonNull String reqId) { return new Builder(reqId); }
    public static final class Builder {
        private @NonNull String reqId;
        private @NonNull Presence<@NonNull V1SharedMessageReference> ref = Presence.absent();
        private Builder(@NonNull String reqId) {
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }
        public Builder ref(@NonNull Presence<@NonNull V1SharedMessageReference> ref) {
            java.util.Objects.requireNonNull(ref, "ref");
            if (ref.isNull()) throw new IllegalArgumentException("ref cannot be null");
            this.ref = ref;
            return this;
        }
        public Builder ref(@Nullable V1SharedMessageReference ref) {
            this.ref = ref == null ? Presence.absent() : Presence.of(ref);
            return this;
        }
        public V1StcMessageReceipt build() { return new V1StcMessageReceipt(reqId, ref); }
    }
}