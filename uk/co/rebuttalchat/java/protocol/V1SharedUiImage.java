package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiImage(@NonNull String url, @NonNull Presence<@NonNull Integer> width, @NonNull Presence<@NonNull Integer> height) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiImage {
        java.util.Objects.requireNonNull(url, "url");
        java.util.Objects.requireNonNull(width, "width");
        if (width.isNull()) throw new IllegalArgumentException("width cannot be null");
        java.util.Objects.requireNonNull(height, "height");
        if (height.isNull()) throw new IllegalArgumentException("height cannot be null");
    }
    public @Nullable Integer widthOrNull() { return width.orNull(); }
    public @NonNull Integer requireWidth() { return width.requireValue(); }
    public @Nullable Integer heightOrNull() { return height.orNull(); }
    public @NonNull Integer requireHeight() { return height.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "image");
            java.util.Objects.requireNonNull(url, "url"); obj.put("url", ProtocolJson.encodeAny(url));
            if (width.isValue()) obj.put("width", ProtocolJson.encodeAny(width.value()));
            else if (width.isNull()) throw new ProtocolException("Unexpected null: width");
            if (height.isValue()) obj.put("height", ProtocolJson.encodeAny(height.value()));
            else if (height.isNull()) throw new ProtocolException("Unexpected null: height");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiImage fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "url");
        if (obj.isNull("url")) throw new ProtocolException("Unexpected null: url");
        String url = ProtocolJson.requireString(obj, "url");
        Presence<@NonNull Integer> width;
        if (!obj.has("width")) {
            width = Presence.absent();
        } else if (obj.isNull("width")) {
            throw new ProtocolException("Unexpected null: width");
        } else {
            width = Presence.of(ProtocolJson.requireInt(obj, "width"));
        }
        Presence<@NonNull Integer> height;
        if (!obj.has("height")) {
            height = Presence.absent();
        } else if (obj.isNull("height")) {
            throw new ProtocolException("Unexpected null: height");
        } else {
            height = Presence.of(ProtocolJson.requireInt(obj, "height"));
        }
        return new V1SharedUiImage(url, width, height);
    }
    public static Builder builder(@NonNull String url) { return new Builder(url); }
    public static final class Builder {
        private @NonNull String url;
        private @NonNull Presence<@NonNull Integer> width = Presence.absent();
        private @NonNull Presence<@NonNull Integer> height = Presence.absent();
        private Builder(@NonNull String url) {
            this.url = java.util.Objects.requireNonNull(url, "url");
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
        public Builder height(@NonNull Presence<@NonNull Integer> height) {
            java.util.Objects.requireNonNull(height, "height");
            if (height.isNull()) throw new IllegalArgumentException("height cannot be null");
            this.height = height;
            return this;
        }
        public Builder height(@Nullable Integer height) {
            this.height = height == null ? Presence.absent() : Presence.of(height);
            return this;
        }
        public V1SharedUiImage build() { return new V1SharedUiImage(url, width, height); }
    }
}