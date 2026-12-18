package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcLogin(UserId userId, ConnId connId, PeerId peerId, Boolean success) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "login");
            java.util.Objects.requireNonNull(userId, "user_id"); obj.put("user_id", userId.toString());
            java.util.Objects.requireNonNull(connId, "conn_id"); obj.put("conn_id", connId.toString());
            java.util.Objects.requireNonNull(peerId, "peer_id"); obj.put("peer_id", peerId.toString());
            java.util.Objects.requireNonNull(success, "success"); obj.put("success", success);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcLogin fromJson(JSONObject obj) {
        UserId userId = UserId.of(ProtocolJson.requireUuid(obj, "user_id"));
        ConnId connId = ConnId.of(ProtocolJson.requireUuid(obj, "conn_id"));
        PeerId peerId = PeerId.of(ProtocolJson.requireUuid(obj, "peer_id"));
        Boolean success = ProtocolJson.requireBoolean(obj, "success");
        return new V1StcLogin(userId, connId, peerId, success);
    }
    public static Builder builder(UserId userId, ConnId connId, PeerId peerId, Boolean success) { return new Builder(userId, connId, peerId, success); }
    public static final class Builder {
        private UserId userId;
        private ConnId connId;
        private PeerId peerId;
        private Boolean success;
        private Builder(UserId userId, ConnId connId, PeerId peerId, Boolean success) {
            this.userId = java.util.Objects.requireNonNull(userId, "user_id");
            this.connId = java.util.Objects.requireNonNull(connId, "conn_id");
            this.peerId = java.util.Objects.requireNonNull(peerId, "peer_id");
            this.success = java.util.Objects.requireNonNull(success, "success");
        }

        public V1StcLogin build() { return new V1StcLogin(userId, connId, peerId, success); }
    }
}