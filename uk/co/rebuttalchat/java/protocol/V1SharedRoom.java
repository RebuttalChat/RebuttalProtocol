package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedRoom(@NonNull RoomId id, @NonNull V1SharedRoomType type, @NonNull String name, java.util.@NonNull List<@NonNull PeerId> peers, @NonNull Integer position, @NonNull Presence<@NonNull UserId> owner, java.util.@NonNull List<@NonNull UserId> members, java.util.@NonNull List<@NonNull PeerId> focused, java.util.@NonNull List<@NonNull PeerId> raised) {
    public V1SharedRoom {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(type, "type");
        java.util.Objects.requireNonNull(name, "name");
        java.util.Objects.requireNonNull(peers, "peers");
        java.util.Objects.requireNonNull(position, "position");
        java.util.Objects.requireNonNull(owner, "owner");
        if (owner.isNull()) throw new IllegalArgumentException("owner cannot be null");
        java.util.Objects.requireNonNull(members, "members");
        java.util.Objects.requireNonNull(focused, "focused");
        java.util.Objects.requireNonNull(raised, "raised");
    }
    public @Nullable UserId ownerOrNull() { return owner.orNull(); }
    public @NonNull UserId requireOwner() { return owner.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id.toString());
            java.util.Objects.requireNonNull(type, "type"); obj.put("type", type.wireValue());
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", ProtocolJson.encodeAny(name));
            java.util.Objects.requireNonNull(peers, "peers"); obj.put("peers", ProtocolJson.toJsonArray(peers, item -> item.toString()));
            java.util.Objects.requireNonNull(position, "position"); obj.put("position", ProtocolJson.encodeAny(position));
            if (owner.isValue()) obj.put("owner", owner.value().toString());
            else if (owner.isNull()) throw new ProtocolException("Unexpected null: owner");
            java.util.Objects.requireNonNull(members, "members"); obj.put("members", ProtocolJson.toJsonArray(members, item -> item.toString()));
            java.util.Objects.requireNonNull(focused, "focused"); obj.put("focused", ProtocolJson.toJsonArray(focused, item -> item.toString()));
            java.util.Objects.requireNonNull(raised, "raised"); obj.put("raised", ProtocolJson.toJsonArray(raised, item -> item.toString()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedRoom fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "id");
        if (obj.isNull("id")) throw new ProtocolException("Unexpected null: id");
        RoomId id = RoomId.of(ProtocolJson.requireUuid(obj, "id"));
        ProtocolJson.requireKey(obj, "type");
        if (obj.isNull("type")) throw new ProtocolException("Unexpected null: type");
        V1SharedRoomType type = V1SharedRoomType.fromWire(ProtocolJson.requireString(obj, "type"));
        ProtocolJson.requireKey(obj, "name");
        if (obj.isNull("name")) throw new ProtocolException("Unexpected null: name");
        String name = ProtocolJson.requireString(obj, "name");
        ProtocolJson.requireKey(obj, "peers");
        if (obj.isNull("peers")) throw new ProtocolException("Unexpected null: peers");
        java.util.List<@NonNull PeerId> peers = ProtocolJson.requireList(obj, "peers", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "position");
        if (obj.isNull("position")) throw new ProtocolException("Unexpected null: position");
        Integer position = ProtocolJson.requireInt(obj, "position");
        Presence<@NonNull UserId> owner;
        if (!obj.has("owner")) {
            owner = Presence.absent();
        } else if (obj.isNull("owner")) {
            throw new ProtocolException("Unexpected null: owner");
        } else {
            owner = Presence.of(UserId.of(ProtocolJson.requireUuid(obj, "owner")));
        }
        ProtocolJson.requireKey(obj, "members");
        if (obj.isNull("members")) throw new ProtocolException("Unexpected null: members");
        java.util.List<@NonNull UserId> members = ProtocolJson.requireList(obj, "members", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "focused");
        if (obj.isNull("focused")) throw new ProtocolException("Unexpected null: focused");
        java.util.List<@NonNull PeerId> focused = ProtocolJson.requireList(obj, "focused", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "raised");
        if (obj.isNull("raised")) throw new ProtocolException("Unexpected null: raised");
        java.util.List<@NonNull PeerId> raised = ProtocolJson.requireList(obj, "raised", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        return new V1SharedRoom(id, type, name, peers, position, owner, members, focused, raised);
    }
    public static Builder builder(@NonNull RoomId id, @NonNull V1SharedRoomType type, @NonNull String name, java.util.@NonNull List<@NonNull PeerId> peers, @NonNull Integer position, java.util.@NonNull List<@NonNull UserId> members, java.util.@NonNull List<@NonNull PeerId> focused, java.util.@NonNull List<@NonNull PeerId> raised) { return new Builder(id, type, name, peers, position, members, focused, raised); }
    public static final class Builder {
        private @NonNull RoomId id;
        private @NonNull V1SharedRoomType type;
        private @NonNull String name;
        private java.util.@NonNull List<@NonNull PeerId> peers;
        private @NonNull Integer position;
        private @NonNull Presence<@NonNull UserId> owner = Presence.absent();
        private java.util.@NonNull List<@NonNull UserId> members;
        private java.util.@NonNull List<@NonNull PeerId> focused;
        private java.util.@NonNull List<@NonNull PeerId> raised;
        private Builder(@NonNull RoomId id, @NonNull V1SharedRoomType type, @NonNull String name, java.util.@NonNull List<@NonNull PeerId> peers, @NonNull Integer position, java.util.@NonNull List<@NonNull UserId> members, java.util.@NonNull List<@NonNull PeerId> focused, java.util.@NonNull List<@NonNull PeerId> raised) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.type = java.util.Objects.requireNonNull(type, "type");
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.peers = java.util.Objects.requireNonNull(peers, "peers");
            this.position = java.util.Objects.requireNonNull(position, "position");
            this.members = java.util.Objects.requireNonNull(members, "members");
            this.focused = java.util.Objects.requireNonNull(focused, "focused");
            this.raised = java.util.Objects.requireNonNull(raised, "raised");
        }
        public Builder owner(@NonNull Presence<@NonNull UserId> owner) {
            java.util.Objects.requireNonNull(owner, "owner");
            if (owner.isNull()) throw new IllegalArgumentException("owner cannot be null");
            this.owner = owner;
            return this;
        }
        public Builder owner(@Nullable UserId owner) {
            this.owner = owner == null ? Presence.absent() : Presence.of(owner);
            return this;
        }
        public V1SharedRoom build() { return new V1SharedRoom(id, type, name, peers, position, owner, members, focused, raised); }
    }
}