package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiHstack(@NonNull Presence<@NonNull Double> spacing, java.util.@NonNull List<@NonNull V1SharedUiNode> children) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiHstack {
        java.util.Objects.requireNonNull(spacing, "spacing");
        if (spacing.isNull()) throw new IllegalArgumentException("spacing cannot be null");
        java.util.Objects.requireNonNull(children, "children");
    }
    public @Nullable Double spacingOrNull() { return spacing.orNull(); }
    public @NonNull Double requireSpacing() { return spacing.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "hstack");
            if (spacing.isValue()) obj.put("spacing", ProtocolJson.encodeAny(spacing.value()));
            else if (spacing.isNull()) throw new ProtocolException("Unexpected null: spacing");
            java.util.Objects.requireNonNull(children, "children"); obj.put("children", ProtocolJson.toJsonArray(children, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiHstack fromJson(JSONObject obj) {
        Presence<@NonNull Double> spacing;
        if (!obj.has("spacing")) {
            spacing = Presence.absent();
        } else if (obj.isNull("spacing")) {
            throw new ProtocolException("Unexpected null: spacing");
        } else {
            spacing = Presence.of(ProtocolJson.requireDouble(obj, "spacing"));
        }
        ProtocolJson.requireKey(obj, "children");
        if (obj.isNull("children")) throw new ProtocolException("Unexpected null: children");
        java.util.List<@NonNull V1SharedUiNode> children = ProtocolJson.requireList(obj, "children", (arr, i) -> V1SharedUiNode.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedUiHstack(spacing, children);
    }
    public static Builder builder(java.util.@NonNull List<@NonNull V1SharedUiNode> children) { return new Builder(children); }
    public static final class Builder {
        private @NonNull Presence<@NonNull Double> spacing = Presence.absent();
        private java.util.@NonNull List<@NonNull V1SharedUiNode> children;
        private Builder(java.util.@NonNull List<@NonNull V1SharedUiNode> children) {
            this.children = java.util.Objects.requireNonNull(children, "children");
        }
        public Builder spacing(@NonNull Presence<@NonNull Double> spacing) {
            java.util.Objects.requireNonNull(spacing, "spacing");
            if (spacing.isNull()) throw new IllegalArgumentException("spacing cannot be null");
            this.spacing = spacing;
            return this;
        }
        public Builder spacing(@Nullable Double spacing) {
            this.spacing = spacing == null ? Presence.absent() : Presence.of(spacing);
            return this;
        }
        public V1SharedUiHstack build() { return new V1SharedUiHstack(spacing, children); }
    }
}