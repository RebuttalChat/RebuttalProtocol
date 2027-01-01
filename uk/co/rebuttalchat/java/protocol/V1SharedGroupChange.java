package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedGroupChange(@NonNull Presence<@NonNull String> add, @NonNull Presence<@NonNull String> remove) {
    public V1SharedGroupChange {
        java.util.Objects.requireNonNull(add, "add");
        if (add.isNull()) throw new IllegalArgumentException("add cannot be null");
        java.util.Objects.requireNonNull(remove, "remove");
        if (remove.isNull()) throw new IllegalArgumentException("remove cannot be null");
    }
    public @Nullable String addOrNull() { return add.orNull(); }
    public @NonNull String requireAdd() { return add.requireValue(); }
    public @Nullable String removeOrNull() { return remove.orNull(); }
    public @NonNull String requireRemove() { return remove.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            if (add.isValue()) obj.put("add", ProtocolJson.encodeAny(add.value()));
            else if (add.isNull()) throw new ProtocolException("Unexpected null: add");
            if (remove.isValue()) obj.put("remove", ProtocolJson.encodeAny(remove.value()));
            else if (remove.isNull()) throw new ProtocolException("Unexpected null: remove");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedGroupChange fromJson(JSONObject obj) {
        Presence<@NonNull String> add;
        if (!obj.has("add")) {
            add = Presence.absent();
        } else if (obj.isNull("add")) {
            throw new ProtocolException("Unexpected null: add");
        } else {
            add = Presence.of(ProtocolJson.requireString(obj, "add"));
        }
        Presence<@NonNull String> remove;
        if (!obj.has("remove")) {
            remove = Presence.absent();
        } else if (obj.isNull("remove")) {
            throw new ProtocolException("Unexpected null: remove");
        } else {
            remove = Presence.of(ProtocolJson.requireString(obj, "remove"));
        }
        return new V1SharedGroupChange(add, remove);
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {
        private @NonNull Presence<@NonNull String> add = Presence.absent();
        private @NonNull Presence<@NonNull String> remove = Presence.absent();
        private Builder() {

        }
        public Builder add(@NonNull Presence<@NonNull String> add) {
            java.util.Objects.requireNonNull(add, "add");
            if (add.isNull()) throw new IllegalArgumentException("add cannot be null");
            this.add = add;
            return this;
        }
        public Builder add(@Nullable String add) {
            this.add = add == null ? Presence.absent() : Presence.of(add);
            return this;
        }
        public Builder remove(@NonNull Presence<@NonNull String> remove) {
            java.util.Objects.requireNonNull(remove, "remove");
            if (remove.isNull()) throw new IllegalArgumentException("remove cannot be null");
            this.remove = remove;
            return this;
        }
        public Builder remove(@Nullable String remove) {
            this.remove = remove == null ? Presence.absent() : Presence.of(remove);
            return this;
        }
        public V1SharedGroupChange build() { return new V1SharedGroupChange(add, remove); }
    }
}