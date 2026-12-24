package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedUser(UserId id, java.util.List<PeerId> peers, String name, Boolean suppress, Boolean status, String avatar, Boolean hidden, Boolean publicSeen) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id.toString());
            java.util.Objects.requireNonNull(peers, "peers"); obj.put("peers", ProtocolJson.toJsonArray(peers, item -> item.toString()));
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", name);
            java.util.Objects.requireNonNull(suppress, "suppress"); obj.put("suppress", suppress);
            java.util.Objects.requireNonNull(status, "status"); obj.put("status", status);
            if (avatar != null) obj.put("avatar", avatar);
            java.util.Objects.requireNonNull(hidden, "hidden"); obj.put("hidden", hidden);
            java.util.Objects.requireNonNull(publicSeen, "public_seen"); obj.put("public_seen", publicSeen);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUser fromJson(JSONObject obj) {
        UserId id = UserId.of(ProtocolJson.requireUuid(obj, "id"));
        java.util.List<PeerId> peers = ProtocolJson.requireList(obj, "peers", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        String name = ProtocolJson.requireString(obj, "name");
        Boolean suppress = ProtocolJson.requireBoolean(obj, "suppress");
        Boolean status = ProtocolJson.requireBoolean(obj, "status");
        String avatar = ProtocolJson.isAbsentOrNull(obj, "avatar") ? null : ProtocolJson.requireString(obj, "avatar");
        Boolean hidden = ProtocolJson.requireBoolean(obj, "hidden");
        Boolean publicSeen = ProtocolJson.requireBoolean(obj, "public_seen");
        return new V1SharedUser(id, peers, name, suppress, status, avatar, hidden, publicSeen);
    }
    public static Builder builder(UserId id, java.util.List<PeerId> peers, String name, Boolean suppress, Boolean status, Boolean hidden, Boolean publicSeen) { return new Builder(id, peers, name, suppress, status, hidden, publicSeen); }
    public static final class Builder {
        private UserId id;
        private java.util.List<PeerId> peers;
        private String name;
        private Boolean suppress;
        private Boolean status;
        private String avatar;
        private Boolean hidden;
        private Boolean publicSeen;
        private Builder(UserId id, java.util.List<PeerId> peers, String name, Boolean suppress, Boolean status, Boolean hidden, Boolean publicSeen) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.peers = java.util.Objects.requireNonNull(peers, "peers");
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.suppress = java.util.Objects.requireNonNull(suppress, "suppress");
            this.status = java.util.Objects.requireNonNull(status, "status");
            this.hidden = java.util.Objects.requireNonNull(hidden, "hidden");
            this.publicSeen = java.util.Objects.requireNonNull(publicSeen, "public_seen");
        }
        public Builder avatar(String avatar) { this.avatar = avatar; return this; }
        public V1SharedUser build() { return new V1SharedUser(id, peers, name, suppress, status, avatar, hidden, publicSeen); }
    }
}