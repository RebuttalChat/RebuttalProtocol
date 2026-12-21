package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1SharedRoom(RoomId id, V1SharedRoomType type, String name, java.util.List<PeerId> peers, Integer position) {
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
        RoomId id = RoomId.of(ProtocolJson.requireUuid(obj, "id"));
        V1SharedRoomType type = V1SharedRoomType.fromWire(ProtocolJson.requireString(obj, "type"));
        String name = ProtocolJson.requireString(obj, "name");
        java.util.List<PeerId> peers = ProtocolJson.requireList(obj, "peers", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        Integer position = ProtocolJson.requireInt(obj, "position");
        return new V1SharedRoom(id, type, name, peers, position);
    }
    public static Builder builder(RoomId id, V1SharedRoomType type, String name, java.util.List<PeerId> peers, Integer position) { return new Builder(id, type, name, peers, position); }
    public static final class Builder {
        private RoomId id;
        private V1SharedRoomType type;
        private String name;
        private java.util.List<PeerId> peers;
        private Integer position;
        private Builder(RoomId id, V1SharedRoomType type, String name, java.util.List<PeerId> peers, Integer position) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.type = java.util.Objects.requireNonNull(type, "type");
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.peers = java.util.Objects.requireNonNull(peers, "peers");
            this.position = java.util.Objects.requireNonNull(position, "position");
        }

        public V1SharedRoom build() { return new V1SharedRoom(id, type, name, peers, position); }
    }
}