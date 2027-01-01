package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiButtonNode(@NonNull String id, @NonNull String label, @NonNull Presence<@NonNull V1SharedUiButtonStyle> style, @NonNull Presence<@NonNull Boolean> closeWindow) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiButtonNode {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        java.util.Objects.requireNonNull(style, "style");
        if (style.isNull()) throw new IllegalArgumentException("style cannot be null");
        java.util.Objects.requireNonNull(closeWindow, "close_window");
        if (closeWindow.isNull()) throw new IllegalArgumentException("close_window cannot be null");
    }
    public @Nullable V1SharedUiButtonStyle styleOrNull() { return style.orNull(); }
    public @NonNull V1SharedUiButtonStyle requireStyle() { return style.requireValue(); }
    public @Nullable Boolean closeWindowOrNull() { return closeWindow.orNull(); }
    public @NonNull Boolean requireCloseWindow() { return closeWindow.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "button");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", ProtocolJson.encodeAny(label));
            if (style.isValue()) obj.put("style", style.value().wireValue());
            else if (style.isNull()) throw new ProtocolException("Unexpected null: style");
            if (closeWindow.isValue()) obj.put("close_window", ProtocolJson.encodeAny(closeWindow.value()));
            else if (closeWindow.isNull()) throw new ProtocolException("Unexpected null: close_window");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiButtonNode fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "id");
        if (obj.isNull("id")) throw new ProtocolException("Unexpected null: id");
        String id = ProtocolJson.requireString(obj, "id");
        ProtocolJson.requireKey(obj, "label");
        if (obj.isNull("label")) throw new ProtocolException("Unexpected null: label");
        String label = ProtocolJson.requireString(obj, "label");
        Presence<@NonNull V1SharedUiButtonStyle> style;
        if (!obj.has("style")) {
            style = Presence.absent();
        } else if (obj.isNull("style")) {
            throw new ProtocolException("Unexpected null: style");
        } else {
            style = Presence.of(V1SharedUiButtonStyle.fromWire(ProtocolJson.requireString(obj, "style")));
        }
        Presence<@NonNull Boolean> closeWindow;
        if (!obj.has("close_window")) {
            closeWindow = Presence.absent();
        } else if (obj.isNull("close_window")) {
            throw new ProtocolException("Unexpected null: close_window");
        } else {
            closeWindow = Presence.of(ProtocolJson.requireBoolean(obj, "close_window"));
        }
        return new V1SharedUiButtonNode(id, label, style, closeWindow);
    }
    public static Builder builder(@NonNull String id, @NonNull String label) { return new Builder(id, label); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull String label;
        private @NonNull Presence<@NonNull V1SharedUiButtonStyle> style = Presence.absent();
        private @NonNull Presence<@NonNull Boolean> closeWindow = Presence.absent();
        private Builder(@NonNull String id, @NonNull String label) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.label = java.util.Objects.requireNonNull(label, "label");
        }
        public Builder style(@NonNull Presence<@NonNull V1SharedUiButtonStyle> style) {
            java.util.Objects.requireNonNull(style, "style");
            if (style.isNull()) throw new IllegalArgumentException("style cannot be null");
            this.style = style;
            return this;
        }
        public Builder style(@Nullable V1SharedUiButtonStyle style) {
            this.style = style == null ? Presence.absent() : Presence.of(style);
            return this;
        }
        public Builder closeWindow(@NonNull Presence<@NonNull Boolean> closeWindow) {
            java.util.Objects.requireNonNull(closeWindow, "close_window");
            if (closeWindow.isNull()) throw new IllegalArgumentException("close_window cannot be null");
            this.closeWindow = closeWindow;
            return this;
        }
        public Builder closeWindow(@Nullable Boolean closeWindow) {
            this.closeWindow = closeWindow == null ? Presence.absent() : Presence.of(closeWindow);
            return this;
        }
        public V1SharedUiButtonNode build() { return new V1SharedUiButtonNode(id, label, style, closeWindow); }
    }
}