package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedRoom(@NonNull RoomId id, @NonNull V1SharedRoomType type, @NonNull String name, @NonNull java.util.List<@NonNull PeerId> peers, @NonNull Integer position) {
    public V1SharedRoom {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(type, "type");
        java.util.Objects.requireNonNull(name, "name");
        java.util.Objects.requireNonNull(peers, "peers");
        java.util.Objects.requireNonNull(position, "position");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id.toString());
            java.util.Objects.requireNonNull(type, "type"); obj.put("type", type.wireValue());
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", name);
            java.util.Objects.requireNonNull(peers, "peers"); obj.put("peers", ProtocolJson.toJsonArray(peers, item -> item.toString()));
            java.util.Objects.requireNonNull(position, "position"); obj.put("position", position);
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
        return new V1SharedRoom(id, type, name, peers, position);
    }
    public static Builder builder(@NonNull RoomId id, @NonNull V1SharedRoomType type, @NonNull String name, @NonNull java.util.List<@NonNull PeerId> peers, @NonNull Integer position) { return new Builder(id, type, name, peers, position); }
    public static final class Builder {
        private @NonNull RoomId id;
        private @NonNull V1SharedRoomType type;
        private @NonNull String name;
        private @NonNull java.util.List<@NonNull PeerId> peers;
        private @NonNull Integer position;
        private Builder(@NonNull RoomId id, @NonNull V1SharedRoomType type, @NonNull String name, @NonNull java.util.List<@NonNull PeerId> peers, @NonNull Integer position) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.type = java.util.Objects.requireNonNull(type, "type");
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.peers = java.util.Objects.requireNonNull(peers, "peers");
            this.position = java.util.Objects.requireNonNull(position, "position");
        }

        public V1SharedRoom build() { return new V1SharedRoom(id, type, name, peers, position); }
    }
}