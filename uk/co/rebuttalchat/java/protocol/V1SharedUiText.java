package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiText(@NonNull String content, @NonNull Presence<@NonNull V1SharedUiTextStyle> style) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiText {
        java.util.Objects.requireNonNull(content, "content");
        java.util.Objects.requireNonNull(style, "style");
        if (style.isNull()) throw new IllegalArgumentException("style cannot be null");
    }
    public @Nullable V1SharedUiTextStyle styleOrNull() { return style.orNull(); }
    public @NonNull V1SharedUiTextStyle requireStyle() { return style.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "text");
            java.util.Objects.requireNonNull(content, "content"); obj.put("content", ProtocolJson.encodeAny(content));
            if (style.isValue()) obj.put("style", style.value().wireValue());
            else if (style.isNull()) throw new ProtocolException("Unexpected null: style");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiText fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "content");
        if (obj.isNull("content")) throw new ProtocolException("Unexpected null: content");
        String content = ProtocolJson.requireString(obj, "content");
        Presence<@NonNull V1SharedUiTextStyle> style;
        if (!obj.has("style")) {
            style = Presence.absent();
        } else if (obj.isNull("style")) {
            throw new ProtocolException("Unexpected null: style");
        } else {
            style = Presence.of(V1SharedUiTextStyle.fromWire(ProtocolJson.requireString(obj, "style")));
        }
        return new V1SharedUiText(content, style);
    }
    public static Builder builder(@NonNull String content) { return new Builder(content); }
    public static final class Builder {
        private @NonNull String content;
        private @NonNull Presence<@NonNull V1SharedUiTextStyle> style = Presence.absent();
        private Builder(@NonNull String content) {
            this.content = java.util.Objects.requireNonNull(content, "content");
        }
        public Builder style(@NonNull Presence<@NonNull V1SharedUiTextStyle> style) {
            java.util.Objects.requireNonNull(style, "style");
            if (style.isNull()) throw new IllegalArgumentException("style cannot be null");
            this.style = style;
            return this;
        }
        public Builder style(@Nullable V1SharedUiTextStyle style) {
            this.style = style == null ? Presence.absent() : Presence.of(style);
            return this;
        }
        public V1SharedUiText build() { return new V1SharedUiText(content, style); }
    }
}