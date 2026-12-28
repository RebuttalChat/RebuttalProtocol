package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedMessageEphemeral(@Nullable String url, @NonNull String text, java.util.@NonNull List<@NonNull UserId> tags) {
    public V1SharedMessageEphemeral {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(tags, "tags");
    }
    public @NonNull String requireUrl() { return java.util.Objects.requireNonNull(url, "url"); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("url", url == null ? JSONObject.NULL : url);
            java.util.Objects.requireNonNull(text, "text"); obj.put("text", text);
            java.util.Objects.requireNonNull(tags, "tags"); obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageEphemeral fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "url"); String url = obj.isNull("url") ? null : ProtocolJson.requireString(obj, "url");
        ProtocolJson.requireKey(obj, "text");
        if (obj.isNull("text")) throw new ProtocolException("Unexpected null: text");
        String text = ProtocolJson.requireString(obj, "text");
        ProtocolJson.requireKey(obj, "tags");
        if (obj.isNull("tags")) throw new ProtocolException("Unexpected null: tags");
        java.util.List<@NonNull UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        return new V1SharedMessageEphemeral(url, text, tags);
    }
    public static Builder builder(@Nullable String url, @NonNull String text, java.util.@NonNull List<@NonNull UserId> tags) { return new Builder(url, text, tags); }
    public static final class Builder {
        private @Nullable String url;
        private @NonNull String text;
        private java.util.@NonNull List<@NonNull UserId> tags;
        private Builder(@Nullable String url, @NonNull String text, java.util.@NonNull List<@NonNull UserId> tags) {
            this.url = url;
            this.text = java.util.Objects.requireNonNull(text, "text");
            this.tags = java.util.Objects.requireNonNull(tags, "tags");
        }

        public V1SharedMessageEphemeral build() { return new V1SharedMessageEphemeral(url, text, tags); }
    }
}