package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedRoom(RoomId id, V1SharedRoomType type, String name, java.util.List<PeerId> peers, Integer position, UserId owner, java.util.List<UserId> members, java.util.List<PeerId> focused, java.util.List<PeerId> raised) {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id.toString());
            java.util.Objects.requireNonNull(type, "type"); obj.put("type", type.wireValue());
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", name);
            java.util.Objects.requireNonNull(peers, "peers"); obj.put("peers", ProtocolJson.toJsonArray(peers, item -> item.toString()));
            java.util.Objects.requireNonNull(position, "position"); obj.put("position", position);
            if (owner != null) obj.put("owner", owner.toString());
            java.util.Objects.requireNonNull(members, "members"); obj.put("members", ProtocolJson.toJsonArray(members, item -> item.toString()));
            java.util.Objects.requireNonNull(focused, "focused"); obj.put("focused", ProtocolJson.toJsonArray(focused, item -> item.toString()));
            java.util.Objects.requireNonNull(raised, "raised"); obj.put("raised", ProtocolJson.toJsonArray(raised, item -> item.toString()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedRoom fromJson(JSONObject obj) {
        RoomId id = RoomId.of(ProtocolJson.requireUuid(obj, "id"));
        V1SharedRoomType type = V1SharedRoomType.fromWire(ProtocolJson.requireString(obj, "type"));
        String name = ProtocolJson.requireString(obj, "name");
        java.util.List<PeerId> peers = ProtocolJson.requireList(obj, "peers", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        Integer position = ProtocolJson.requireInt(obj, "position");
        UserId owner = ProtocolJson.isAbsentOrNull(obj, "owner") ? null : UserId.of(ProtocolJson.requireUuid(obj, "owner"));
        java.util.List<UserId> members = ProtocolJson.requireList(obj, "members", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        java.util.List<PeerId> focused = ProtocolJson.requireList(obj, "focused", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        java.util.List<PeerId> raised = ProtocolJson.requireList(obj, "raised", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        return new V1SharedRoom(id, type, name, peers, position, owner, members, focused, raised);
    }
    public static Builder builder(RoomId id, V1SharedRoomType type, String name, java.util.List<PeerId> peers, Integer position, java.util.List<UserId> members, java.util.List<PeerId> focused, java.util.List<PeerId> raised) { return new Builder(id, type, name, peers, position, members, focused, raised); }
    public static final class Builder {
        private RoomId id;
        private V1SharedRoomType type;
        private String name;
        private java.util.List<PeerId> peers;
        private Integer position;
        private UserId owner;
        private java.util.List<UserId> members;
        private java.util.List<PeerId> focused;
        private java.util.List<PeerId> raised;
        private Builder(RoomId id, V1SharedRoomType type, String name, java.util.List<PeerId> peers, Integer position, java.util.List<UserId> members, java.util.List<PeerId> focused, java.util.List<PeerId> raised) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.type = java.util.Objects.requireNonNull(type, "type");
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.peers = java.util.Objects.requireNonNull(peers, "peers");
            this.position = java.util.Objects.requireNonNull(position, "position");
            this.members = java.util.Objects.requireNonNull(members, "members");
            this.focused = java.util.Objects.requireNonNull(focused, "focused");
            this.raised = java.util.Objects.requireNonNull(raised, "raised");
        }
        public Builder owner(UserId owner) { this.owner = owner; return this; }
        public V1SharedRoom build() { return new V1SharedRoom(id, type, name, peers, position, owner, members, focused, raised); }
    }
}