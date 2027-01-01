package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedCustomWindow(@NonNull String windowId, @NonNull String title, @NonNull Presence<@NonNull Integer> width, @NonNull V1SharedUiNode body, @NonNull Presence<java.util.@NonNull List<@NonNull V1SharedUiButton>> actions) {
    public V1SharedCustomWindow {
        java.util.Objects.requireNonNull(windowId, "window_id");
        java.util.Objects.requireNonNull(title, "title");
        java.util.Objects.requireNonNull(width, "width");
        if (width.isNull()) throw new IllegalArgumentException("width cannot be null");
        java.util.Objects.requireNonNull(body, "body");
        java.util.Objects.requireNonNull(actions, "actions");
        if (actions.isNull()) throw new IllegalArgumentException("actions cannot be null");
    }
    public @Nullable Integer widthOrNull() { return width.orNull(); }
    public @NonNull Integer requireWidth() { return width.requireValue(); }
    public java.util.@Nullable List<@NonNull V1SharedUiButton> actionsOrNull() { return actions.orNull(); }
    public java.util.@NonNull List<@NonNull V1SharedUiButton> requireActions() { return actions.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(windowId, "window_id"); obj.put("window_id", ProtocolJson.encodeAny(windowId));
            java.util.Objects.requireNonNull(title, "title"); obj.put("title", ProtocolJson.encodeAny(title));
            if (width.isValue()) obj.put("width", ProtocolJson.encodeAny(width.value()));
            else if (width.isNull()) throw new ProtocolException("Unexpected null: width");
            java.util.Objects.requireNonNull(body, "body"); obj.put("body", body.toJson());
            if (actions.isValue()) obj.put("actions", ProtocolJson.toJsonArray(actions.value(), item -> item.toJson()));
            else if (actions.isNull()) throw new ProtocolException("Unexpected null: actions");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedCustomWindow fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "window_id");
        if (obj.isNull("window_id")) throw new ProtocolException("Unexpected null: window_id");
        String windowId = ProtocolJson.requireString(obj, "window_id");
        ProtocolJson.requireKey(obj, "title");
        if (obj.isNull("title")) throw new ProtocolException("Unexpected null: title");
        String title = ProtocolJson.requireString(obj, "title");
        Presence<@NonNull Integer> width;
        if (!obj.has("width")) {
            width = Presence.absent();
        } else if (obj.isNull("width")) {
            throw new ProtocolException("Unexpected null: width");
        } else {
            width = Presence.of(ProtocolJson.requireInt(obj, "width"));
        }
        ProtocolJson.requireKey(obj, "body");
        if (obj.isNull("body")) throw new ProtocolException("Unexpected null: body");
        V1SharedUiNode body = V1SharedUiNode.fromJson(ProtocolJson.requireObject(obj, "body"));
        Presence<java.util.@NonNull List<@NonNull V1SharedUiButton>> actions;
        if (!obj.has("actions")) {
            actions = Presence.absent();
        } else if (obj.isNull("actions")) {
            throw new ProtocolException("Unexpected null: actions");
        } else {
            actions = Presence.of(ProtocolJson.requireList(obj, "actions", (arr, i) -> V1SharedUiButton.fromJson(ProtocolJson.requireArrayObject(arr, i))));
        }
        return new V1SharedCustomWindow(windowId, title, width, body, actions);
    }
    public static Builder builder(@NonNull String windowId, @NonNull String title, @NonNull V1SharedUiNode body) { return new Builder(windowId, title, body); }
    public static final class Builder {
        private @NonNull String windowId;
        private @NonNull String title;
        private @NonNull Presence<@NonNull Integer> width = Presence.absent();
        private @NonNull V1SharedUiNode body;
        private @NonNull Presence<java.util.@NonNull List<@NonNull V1SharedUiButton>> actions = Presence.absent();
        private Builder(@NonNull String windowId, @NonNull String title, @NonNull V1SharedUiNode body) {
            this.windowId = java.util.Objects.requireNonNull(windowId, "window_id");
            this.title = java.util.Objects.requireNonNull(title, "title");
            this.body = java.util.Objects.requireNonNull(body, "body");
        }
        public Builder width(@NonNull Presence<@NonNull Integer> width) {
            java.util.Objects.requireNonNull(width, "width");
            if (width.isNull()) throw new IllegalArgumentException("width cannot be null");
            this.width = width;
            return this;
        }
        public Builder width(@Nullable Integer width) {
            this.width = width == null ? Presence.absent() : Presence.of(width);
            return this;
        }
        public Builder actions(@NonNull Presence<java.util.@NonNull List<@NonNull V1SharedUiButton>> actions) {
            java.util.Objects.requireNonNull(actions, "actions");
            if (actions.isNull()) throw new IllegalArgumentException("actions cannot be null");
            this.actions = actions;
            return this;
        }
        public Builder actions(java.util.@Nullable List<@NonNull V1SharedUiButton> actions) {
            this.actions = actions == null ? Presence.absent() : Presence.of(actions);
            return this;
        }
        public V1SharedCustomWindow build() { return new V1SharedCustomWindow(windowId, title, width, body, actions); }
    }
}