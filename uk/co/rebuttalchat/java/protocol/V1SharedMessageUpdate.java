package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedMessageUpdate(@NonNull V1SharedMessageReference ref, @NonNull Presence<@NonNull String> text, @NonNull Presence<java.util.@NonNull List<@NonNull String>> url, @NonNull Presence<java.util.@NonNull List<@NonNull UserId>> tags, @NonNull Presence<java.util.@NonNull List<@NonNull String>> attachment, @NonNull Presence<java.util.@NonNull List<@NonNull V1SharedMessageReference>> reply) {
    public V1SharedMessageUpdate {
        java.util.Objects.requireNonNull(ref, "ref");
        java.util.Objects.requireNonNull(text, "text");
        if (text.isNull()) throw new IllegalArgumentException("text cannot be null");
        java.util.Objects.requireNonNull(url, "url");
        if (url.isNull()) throw new IllegalArgumentException("url cannot be null");
        java.util.Objects.requireNonNull(tags, "tags");
        if (tags.isNull()) throw new IllegalArgumentException("tags cannot be null");
        java.util.Objects.requireNonNull(attachment, "attachment");
        if (attachment.isNull()) throw new IllegalArgumentException("attachment cannot be null");
        java.util.Objects.requireNonNull(reply, "reply");
        if (reply.isNull()) throw new IllegalArgumentException("reply cannot be null");
    }
    public @Nullable String textOrNull() { return text.orNull(); }
    public @NonNull String requireText() { return text.requireValue(); }
    public java.util.@Nullable List<@NonNull String> urlOrNull() { return url.orNull(); }
    public java.util.@NonNull List<@NonNull String> requireUrl() { return url.requireValue(); }
    public java.util.@Nullable List<@NonNull UserId> tagsOrNull() { return tags.orNull(); }
    public java.util.@NonNull List<@NonNull UserId> requireTags() { return tags.requireValue(); }
    public java.util.@Nullable List<@NonNull String> attachmentOrNull() { return attachment.orNull(); }
    public java.util.@NonNull List<@NonNull String> requireAttachment() { return attachment.requireValue(); }
    public java.util.@Nullable List<@NonNull V1SharedMessageReference> replyOrNull() { return reply.orNull(); }
    public java.util.@NonNull List<@NonNull V1SharedMessageReference> requireReply() { return reply.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            java.util.Objects.requireNonNull(ref, "ref"); obj.put("ref", ref.toJson());
            if (text.isValue()) obj.put("text", ProtocolJson.encodeAny(text.value()));
            else if (text.isNull()) throw new ProtocolException("Unexpected null: text");
            if (url.isValue()) obj.put("url", ProtocolJson.toJsonArray(url.value(), item -> ProtocolJson.encodeAny(item)));
            else if (url.isNull()) throw new ProtocolException("Unexpected null: url");
            if (tags.isValue()) obj.put("tags", ProtocolJson.toJsonArray(tags.value(), item -> item.toString()));
            else if (tags.isNull()) throw new ProtocolException("Unexpected null: tags");
            if (attachment.isValue()) obj.put("attachment", ProtocolJson.toJsonArray(attachment.value(), item -> ProtocolJson.encodeAny(item)));
            else if (attachment.isNull()) throw new ProtocolException("Unexpected null: attachment");
            if (reply.isValue()) obj.put("reply", ProtocolJson.toJsonArray(reply.value(), item -> item.toJson()));
            else if (reply.isNull()) throw new ProtocolException("Unexpected null: reply");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedMessageUpdate fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "ref");
        if (obj.isNull("ref")) throw new ProtocolException("Unexpected null: ref");
        V1SharedMessageReference ref = V1SharedMessageReference.fromJson(ProtocolJson.requireObject(obj, "ref"));
        Presence<@NonNull String> text;
        if (!obj.has("text")) {
            text = Presence.absent();
        } else if (obj.isNull("text")) {
            throw new ProtocolException("Unexpected null: text");
        } else {
            text = Presence.of(ProtocolJson.requireString(obj, "text"));
        }
        Presence<java.util.@NonNull List<@NonNull String>> url;
        if (!obj.has("url")) {
            url = Presence.absent();
        } else if (obj.isNull("url")) {
            throw new ProtocolException("Unexpected null: url");
        } else {
            url = Presence.of(ProtocolJson.requireList(obj, "url", (arr, i) -> ProtocolJson.requireArrayString(arr, i)));
        }
        Presence<java.util.@NonNull List<@NonNull UserId>> tags;
        if (!obj.has("tags")) {
            tags = Presence.absent();
        } else if (obj.isNull("tags")) {
            throw new ProtocolException("Unexpected null: tags");
        } else {
            tags = Presence.of(ProtocolJson.requireList(obj, "tags", (arr, i) -> UserId.of(ProtocolJson.requireArrayUuid(arr, i))));
        }
        Presence<java.util.@NonNull List<@NonNull String>> attachment;
        if (!obj.has("attachment")) {
            attachment = Presence.absent();
        } else if (obj.isNull("attachment")) {
            throw new ProtocolException("Unexpected null: attachment");
        } else {
            attachment = Presence.of(ProtocolJson.requireList(obj, "attachment", (arr, i) -> ProtocolJson.requireArrayString(arr, i)));
        }
        Presence<java.util.@NonNull List<@NonNull V1SharedMessageReference>> reply;
        if (!obj.has("reply")) {
            reply = Presence.absent();
        } else if (obj.isNull("reply")) {
            throw new ProtocolException("Unexpected null: reply");
        } else {
            reply = Presence.of(ProtocolJson.requireList(obj, "reply", (arr, i) -> V1SharedMessageReference.fromJson(ProtocolJson.requireArrayObject(arr, i))));
        }
        return new V1SharedMessageUpdate(ref, text, url, tags, attachment, reply);
    }
    public static Builder builder(@NonNull V1SharedMessageReference ref) { return new Builder(ref); }
    public static final class Builder {
        private @NonNull V1SharedMessageReference ref;
        private @NonNull Presence<@NonNull String> text = Presence.absent();
        private @NonNull Presence<java.util.@NonNull List<@NonNull String>> url = Presence.absent();
        private @NonNull Presence<java.util.@NonNull List<@NonNull UserId>> tags = Presence.absent();
        private @NonNull Presence<java.util.@NonNull List<@NonNull String>> attachment = Presence.absent();
        private @NonNull Presence<java.util.@NonNull List<@NonNull V1SharedMessageReference>> reply = Presence.absent();
        private Builder(@NonNull V1SharedMessageReference ref) {
            this.ref = java.util.Objects.requireNonNull(ref, "ref");
        }
        public Builder text(@NonNull Presence<@NonNull String> text) {
            java.util.Objects.requireNonNull(text, "text");
            if (text.isNull()) throw new IllegalArgumentException("text cannot be null");
            this.text = text;
            return this;
        }
        public Builder text(@Nullable String text) {
            this.text = text == null ? Presence.absent() : Presence.of(text);
            return this;
        }
        public Builder url(@NonNull Presence<java.util.@NonNull List<@NonNull String>> url) {
            java.util.Objects.requireNonNull(url, "url");
            if (url.isNull()) throw new IllegalArgumentException("url cannot be null");
            this.url = url;
            return this;
        }
        public Builder url(java.util.@Nullable List<@NonNull String> url) {
            this.url = url == null ? Presence.absent() : Presence.of(url);
            return this;
        }
        public Builder tags(@NonNull Presence<java.util.@NonNull List<@NonNull UserId>> tags) {
            java.util.Objects.requireNonNull(tags, "tags");
            if (tags.isNull()) throw new IllegalArgumentException("tags cannot be null");
            this.tags = tags;
            return this;
        }
        public Builder tags(java.util.@Nullable List<@NonNull UserId> tags) {
            this.tags = tags == null ? Presence.absent() : Presence.of(tags);
            return this;
        }
        public Builder attachment(@NonNull Presence<java.util.@NonNull List<@NonNull String>> attachment) {
            java.util.Objects.requireNonNull(attachment, "attachment");
            if (attachment.isNull()) throw new IllegalArgumentException("attachment cannot be null");
            this.attachment = attachment;
            return this;
        }
        public Builder attachment(java.util.@Nullable List<@NonNull String> attachment) {
            this.attachment = attachment == null ? Presence.absent() : Presence.of(attachment);
            return this;
        }
        public Builder reply(@NonNull Presence<java.util.@NonNull List<@NonNull V1SharedMessageReference>> reply) {
            java.util.Objects.requireNonNull(reply, "reply");
            if (reply.isNull()) throw new IllegalArgumentException("reply cannot be null");
            this.reply = reply;
            return this;
        }
        public Builder reply(java.util.@Nullable List<@NonNull V1SharedMessageReference> reply) {
            this.reply = reply == null ? Presence.absent() : Presence.of(reply);
            return this;
        }
        public V1SharedMessageUpdate build() { return new V1SharedMessageUpdate(ref, text, url, tags, attachment, reply); }
    }
}