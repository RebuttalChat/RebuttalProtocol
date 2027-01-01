package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcLogin(@NonNull UserId userId, @NonNull ConnId connId, @NonNull PeerId peerId, @NonNull Boolean success) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcLogin {
        java.util.Objects.requireNonNull(userId, "user_id");
        java.util.Objects.requireNonNull(connId, "conn_id");
        java.util.Objects.requireNonNull(peerId, "peer_id");
        java.util.Objects.requireNonNull(success, "success");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "login");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(peerId, "peer_id"); obj.put("peer_id", peerId.toString());
            java.util.Objects.requireNonNull(success, "success"); obj.put("success", ProtocolJson.encodeAny(success));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcLogin fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "user_id");
        if (obj.isNull("user_id")) throw new ProtocolException("Unexpected null: user_id");
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ProtocolJson.requireKey(obj, "conn_id");
        if (obj.isNull("conn_id")) throw new ProtocolException("Unexpected null: conn_id");
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        ProtocolJson.requireKey(obj, "peer_id");
        if (obj.isNull("peer_id")) throw new ProtocolException("Unexpected null: peer_id");
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        ProtocolJson.requireKey(obj, "success");
        if (obj.isNull("success")) throw new ProtocolException("Unexpected null: success");
        Boolean success = ProtocolJson.requireBoolean(obj, "success");
        return new V1StcLogin(userId, connId, peerId, success);
    }
    public static Builder builder(@NonNull UserId userId, @NonNull ConnId connId, @NonNull PeerId peerId, @NonNull Boolean success) { return new Builder(userId, connId, peerId, success); }
    public static final class Builder {
        private @NonNull UserId userId;
        private @NonNull ConnId connId;
        private @NonNull PeerId peerId;
        private @NonNull Boolean success;
        private Builder(@NonNull UserId userId, @NonNull ConnId connId, @NonNull PeerId peerId, @NonNull Boolean success) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.connId = java.util.Objects.requireNonNull(connId, "conn_id");
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.success = java.util.Objects.requireNonNull(success, "success");
        }

        public V1StcLogin build() { return new V1StcLogin(userId, connId, peerId, success); }
    }
}