package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiSection(@NonNull Presence<@NonNull String> title, @NonNull Presence<@NonNull String> description, java.util.@NonNull List<@NonNull V1SharedUiNode> children) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiSection {
        java.util.Objects.requireNonNull(title, "title");
        if (title.isNull()) throw new IllegalArgumentException("title cannot be null");
        java.util.Objects.requireNonNull(description, "description");
        if (description.isNull()) throw new IllegalArgumentException("description cannot be null");
        java.util.Objects.requireNonNull(children, "children");
    }
    public @Nullable String titleOrNull() { return title.orNull(); }
    public @NonNull String requireTitle() { return title.requireValue(); }
    public @Nullable String descriptionOrNull() { return description.orNull(); }
    public @NonNull String requireDescription() { return description.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "section");
            if (title.isValue()) obj.put("title", ProtocolJson.encodeAny(title.value()));
            else if (title.isNull()) throw new ProtocolException("Unexpected null: title");
            if (description.isValue()) obj.put("description", ProtocolJson.encodeAny(description.value()));
            else if (description.isNull()) throw new ProtocolException("Unexpected null: description");
            java.util.Objects.requireNonNull(children, "children"); obj.put("children", ProtocolJson.toJsonArray(children, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSection fromJson(JSONObject obj) {
        Presence<@NonNull String> title;
        if (!obj.has("title")) {
            title = Presence.absent();
        } else if (obj.isNull("title")) {
            throw new ProtocolException("Unexpected null: title");
        } else {
            title = Presence.of(ProtocolJson.requireString(obj, "title"));
        }
        Presence<@NonNull String> description;
        if (!obj.has("description")) {
            description = Presence.absent();
        } else if (obj.isNull("description")) {
            throw new ProtocolException("Unexpected null: description");
        } else {
            description = Presence.of(ProtocolJson.requireString(obj, "description"));
        }
        ProtocolJson.requireKey(obj, "children");
        if (obj.isNull("children")) throw new ProtocolException("Unexpected null: children");
        java.util.List<@NonNull V1SharedUiNode> children = ProtocolJson.requireList(obj, "children", (arr, i) -> V1SharedUiNode.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedUiSection(title, description, children);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull V1SharedUiNode> children) { return new Builder(children); }
    public static final class Builder {
        private @NonNull Presence<@NonNull String> title = Presence.absent();
        private @NonNull Presence<@NonNull String> description = Presence.absent();
        private java.util.@NonNull List<@NonNull V1SharedUiNode> children;
        private Builder(java.util.@NonNull List<@NonNull V1SharedUiNode> children) {
            this.children = java.util.Objects.requireNonNull(children, "children");
        }
        public Builder title(@NonNull Presence<@NonNull String> title) {
            java.util.Objects.requireNonNull(title, "title");
            if (title.isNull()) throw new IllegalArgumentException("title cannot be null");
            this.title = title;
            return this;
        }
        public Builder title(@Nullable String title) {
            this.title = title == null ? Presence.absent() : Presence.of(title);
            return this;
        }
        public Builder description(@NonNull Presence<@NonNull String> description) {
            java.util.Objects.requireNonNull(description, "description");
            if (description.isNull()) throw new IllegalArgumentException("description cannot be null");
            this.description = description;
            return this;
        }
        public Builder description(@Nullable String description) {
            this.description = description == null ? Presence.absent() : Presence.of(description);
            return this;
        }
        public V1SharedUiSection build() { return new V1SharedUiSection(title, description, children); }
    }
}