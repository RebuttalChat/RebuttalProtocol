package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUser(@NonNull UserId id, java.util.@NonNull List<@NonNull PeerId> peers, @NonNull String name, @NonNull Boolean suppress, @NonNull Boolean status, @NonNull Presence<@NonNull String> avatar, @NonNull Boolean hidden, @NonNull Boolean publicSeen) {
    public V1SharedUser {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(peers, "peers");
        java.util.Objects.requireNonNull(name, "name");
        java.util.Objects.requireNonNull(suppress, "suppress");
        java.util.Objects.requireNonNull(status, "status");
        java.util.Objects.requireNonNull(avatar, "avatar");
        if (avatar.isNull()) throw new IllegalArgumentException("avatar cannot be null");
        java.util.Objects.requireNonNull(hidden, "hidden");
        java.util.Objects.requireNonNull(publicSeen, "public_seen");
    }
    public @Nullable String avatarOrNull() { return avatar.orNull(); }
    public @NonNull String requireAvatar() { return avatar.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", id.toString());
            java.util.Objects.requireNonNull(peers, "peers"); obj.put("peers", ProtocolJson.toJsonArray(peers, item -> item.toString()));
            java.util.Objects.requireNonNull(name, "name"); obj.put("name", ProtocolJson.encodeAny(name));
            java.util.Objects.requireNonNull(suppress, "suppress"); obj.put("suppress", ProtocolJson.encodeAny(suppress));
            java.util.Objects.requireNonNull(status, "status"); obj.put("status", ProtocolJson.encodeAny(status));
            if (avatar.isValue()) obj.put("avatar", ProtocolJson.encodeAny(avatar.value()));
            else if (avatar.isNull()) throw new ProtocolException("Unexpected null: avatar");
            java.util.Objects.requireNonNull(hidden, "hidden"); obj.put("hidden", ProtocolJson.encodeAny(hidden));
            java.util.Objects.requireNonNull(publicSeen, "public_seen"); obj.put("public_seen", ProtocolJson.encodeAny(publicSeen));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUser fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "id");
        if (obj.isNull("id")) throw new ProtocolException("Unexpected null: id");
        UserId id = UserId.of(ProtocolJson.requireUuid(obj, "id"));
        ProtocolJson.requireKey(obj, "peers");
        if (obj.isNull("peers")) throw new ProtocolException("Unexpected null: peers");
        java.util.List<@NonNull PeerId> peers = ProtocolJson.requireList(obj, "peers", (arr, i) -> PeerId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "name");
        if (obj.isNull("name")) throw new ProtocolException("Unexpected null: name");
        String name = ProtocolJson.requireString(obj, "name");
        ProtocolJson.requireKey(obj, "suppress");
        if (obj.isNull("suppress")) throw new ProtocolException("Unexpected null: suppress");
        Boolean suppress = ProtocolJson.requireBoolean(obj, "suppress");
        ProtocolJson.requireKey(obj, "status");
        if (obj.isNull("status")) throw new ProtocolException("Unexpected null: status");
        Boolean status = ProtocolJson.requireBoolean(obj, "status");
        Presence<@NonNull String> avatar;
        if (!obj.has("avatar")) {
            avatar = Presence.absent();
        } else if (obj.isNull("avatar")) {
            throw new ProtocolException("Unexpected null: avatar");
        } else {
            avatar = Presence.of(ProtocolJson.requireString(obj, "avatar"));
        }
        ProtocolJson.requireKey(obj, "hidden");
        if (obj.isNull("hidden")) throw new ProtocolException("Unexpected null: hidden");
        Boolean hidden = ProtocolJson.requireBoolean(obj, "hidden");
        ProtocolJson.requireKey(obj, "public_seen");
        if (obj.isNull("public_seen")) throw new ProtocolException("Unexpected null: public_seen");
        Boolean publicSeen = ProtocolJson.requireBoolean(obj, "public_seen");
        return new V1SharedUser(id, peers, name, suppress, status, avatar, hidden, publicSeen);
    }
    public static Builder builder(@NonNull UserId id, java.util.@NonNull List<@NonNull PeerId> peers, @NonNull String name, @NonNull Boolean suppress, @NonNull Boolean status, @NonNull Boolean hidden, @NonNull Boolean publicSeen) { return new Builder(id, peers, name, suppress, status, hidden, publicSeen); }
    public static final class Builder {
        private @NonNull UserId id;
        private java.util.@NonNull List<@NonNull PeerId> peers;
        private @NonNull String name;
        private @NonNull Boolean suppress;
        private @NonNull Boolean status;
        private @NonNull Presence<@NonNull String> avatar = Presence.absent();
        private @NonNull Boolean hidden;
        private @NonNull Boolean publicSeen;
        private Builder(@NonNull UserId id, java.util.@NonNull List<@NonNull PeerId> peers, @NonNull String name, @NonNull Boolean suppress, @NonNull Boolean status, @NonNull Boolean hidden, @NonNull Boolean publicSeen) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.peers = java.util.Objects.requireNonNull(peers, "peers");
            this.name = java.util.Objects.requireNonNull(name, "name");
            this.suppress = java.util.Objects.requireNonNull(suppress, "suppress");
            this.status = java.util.Objects.requireNonNull(status, "status");
            this.hidden = java.util.Objects.requireNonNull(hidden, "hidden");
            this.publicSeen = java.util.Objects.requireNonNull(publicSeen, "public_seen");
        }
        public Builder avatar(@NonNull Presence<@NonNull String> avatar) {
            java.util.Objects.requireNonNull(avatar, "avatar");
            if (avatar.isNull()) throw new IllegalArgumentException("avatar cannot be null");
            this.avatar = avatar;
            return this;
        }
        public Builder avatar(@Nullable String avatar) {
            this.avatar = avatar == null ? Presence.absent() : Presence.of(avatar);
            return this;
        }
        public V1SharedUser build() { return new V1SharedUser(id, peers, name, suppress, status, avatar, hidden, publicSeen); }
    }
}