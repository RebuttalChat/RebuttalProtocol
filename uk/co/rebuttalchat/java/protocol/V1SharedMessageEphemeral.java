package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedMessageEphemeral(@NonNull String text, java.util.@NonNull List<@NonNull String> url, java.util.@NonNull List<@NonNull UserId> tags, java.util.@NonNull List<@NonNull String> attachment, java.util.@NonNull List<@NonNull V1SharedMessageReference> reply) {
    public V1SharedMessageEphemeral {
        java.util.Objects.requireNonNull(text, "text");
        java.util.Objects.requireNonNull(url, "url");
        java.util.Objects.requireNonNull(tags, "tags");
        java.util.Objects.requireNonNull(attachment, "attachment");
        java.util.Objects.requireNonNull(reply, "reply");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(text, "text"); obj.put("text", ProtocolJson.encodeAny(text));
            java.util.Objects.requireNonNull(url, "url"); obj.put("url", ProtocolJson.toJsonArray(url, item -> ProtocolJson.encodeAny(item)));
            java.util.Objects.requireNonNull(tags, "tags"); obj.put("tags", ProtocolJson.toJsonArray(tags, item -> item.toString()));
            java.util.Objects.requireNonNull(attachment, "attachment"); obj.put("attachment", ProtocolJson.toJsonArray(attachment, item -> ProtocolJson.encodeAny(item)));
            java.util.Objects.requireNonNull(reply, "reply"); obj.put("reply", ProtocolJson.toJsonArray(reply, item -> item.toJson()));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageEphemeral fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "text");
        if (obj.isNull("text")) throw new ProtocolException("Unexpected null: text");
        String text = ProtocolJson.requireString(obj, "text");
        ProtocolJson.requireKey(obj, "url");
        if (obj.isNull("url")) throw new ProtocolException("Unexpected null: url");
        java.util.List<@NonNull String> url = ProtocolJson.requireList(obj, "url", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        ProtocolJson.requireKey(obj, "tags");
        if (obj.isNull("tags")) throw new ProtocolException("Unexpected null: tags");
        java.util.List<@NonNull UserId> tags = ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i)));
        ProtocolJson.requireKey(obj, "attachment");
        if (obj.isNull("attachment")) throw new ProtocolException("Unexpected null: attachment");
        java.util.List<@NonNull String> attachment = ProtocolJson.requireList(obj, "attachment", (arr, i) -> ProtocolJson.requireArrayString(arr, i));
        ProtocolJson.requireKey(obj, "reply");
        if (obj.isNull("reply")) throw new ProtocolException("Unexpected null: reply");
        java.util.List<@NonNull V1SharedMessageReference> reply = ProtocolJson.requireList(obj, "reply", (arr, i) -> V1SharedMessageReference.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        return new V1SharedMessageEphemeral(text, url, tags, attachment, reply);
    }
    public static Builder builder(@NonNull String text, java.util.@NonNull List<@NonNull String> url, java.util.@NonNull List<@NonNull UserId> tags, java.util.@NonNull List<@NonNull String> attachment, java.util.@NonNull List<@NonNull V1SharedMessageReference> reply) { return new Builder(text, url, tags, attachment, reply); }
    public static final class Builder {
        private @NonNull String text;
        private java.util.@NonNull List<@NonNull String> url;
        private java.util.@NonNull List<@NonNull UserId> tags;
        private java.util.@NonNull List<@NonNull String> attachment;
        private java.util.@NonNull List<@NonNull V1SharedMessageReference> reply;
        private Builder(@NonNull String text, java.util.@NonNull List<@NonNull String> url, java.util.@NonNull List<@NonNull UserId> tags, java.util.@NonNull List<@NonNull String> attachment, java.util.@NonNull List<@NonNull V1SharedMessageReference> reply) {
            this.text = java.util.Objects.requireNonNull(text, "text");
            this.url = java.util.Objects.requireNonNull(url, "url");
            this.tags = java.util.Objects.requireNonNull(tags, "tags");
            this.attachment = java.util.Objects.requireNonNull(attachment, "attachment");
            this.reply = java.util.Objects.requireNonNull(reply, "reply");
        }

        public V1SharedMessageEphemeral build() { return new V1SharedMessageEphemeral(text, url, tags, attachment, reply); }
    }
}