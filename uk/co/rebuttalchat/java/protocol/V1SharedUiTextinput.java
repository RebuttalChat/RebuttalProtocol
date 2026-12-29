package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiTextinput(@NonNull String id, @NonNull Presence<@NonNull String> label, @NonNull Presence<@NonNull String> placeholder, @NonNull Presence<@NonNull String> value, @NonNull Presence<@NonNull Boolean> multiline, @NonNull Presence<@NonNull Boolean> secret, @NonNull Presence<@NonNull V1SharedUiTrigger> trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiTextinput {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        if (label.isNull()) throw new IllegalArgumentException("label cannot be null");
        java.util.Objects.requireNonNull(placeholder, "placeholder");
        if (placeholder.isNull()) throw new IllegalArgumentException("placeholder cannot be null");
        java.util.Objects.requireNonNull(value, "value");
        if (value.isNull()) throw new IllegalArgumentException("value cannot be null");
        java.util.Objects.requireNonNull(multiline, "multiline");
        if (multiline.isNull()) throw new IllegalArgumentException("multiline cannot be null");
        java.util.Objects.requireNonNull(secret, "secret");
        if (secret.isNull()) throw new IllegalArgumentException("secret cannot be null");
        java.util.Objects.requireNonNull(trigger, "trigger");
        if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
    }
    public @Nullable String labelOrNull() { return label.orNull(); }
    public @NonNull String requireLabel() { return label.requireValue(); }
    public @Nullable String placeholderOrNull() { return placeholder.orNull(); }
    public @NonNull String requirePlaceholder() { return placeholder.requireValue(); }
    public @Nullable String valueOrNull() { return value.orNull(); }
    public @NonNull String requireValue() { return value.requireValue(); }
    public @Nullable Boolean multilineOrNull() { return multiline.orNull(); }
    public @NonNull Boolean requireMultiline() { return multiline.requireValue(); }
    public @Nullable Boolean secretOrNull() { return secret.orNull(); }
    public @NonNull Boolean requireSecret() { return secret.requireValue(); }
    public @Nullable V1SharedUiTrigger triggerOrNull() { return trigger.orNull(); }
    public @NonNull V1SharedUiTrigger requireTrigger() { return trigger.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "textinput");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            if (label.isValue()) obj.put("label", ProtocolJson.encodeAny(label.value()));
            else if (label.isNull()) throw new ProtocolException("Unexpected null: label");
            if (placeholder.isValue()) obj.put("placeholder", ProtocolJson.encodeAny(placeholder.value()));
            else if (placeholder.isNull()) throw new ProtocolException("Unexpected null: placeholder");
            if (value.isValue()) obj.put("value", ProtocolJson.encodeAny(value.value()));
            else if (value.isNull()) throw new ProtocolException("Unexpected null: value");
            if (multiline.isValue()) obj.put("multiline", ProtocolJson.encodeAny(multiline.value()));
            else if (multiline.isNull()) throw new ProtocolException("Unexpected null: multiline");
            if (secret.isValue()) obj.put("secret", ProtocolJson.encodeAny(secret.value()));
            else if (secret.isNull()) throw new ProtocolException("Unexpected null: secret");
            if (trigger.isValue()) obj.put("trigger", trigger.value().wireValue());
            else if (trigger.isNull()) throw new ProtocolException("Unexpected null: trigger");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiTextinput fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "id");
        if (obj.isNull("id")) throw new ProtocolException("Unexpected null: id");
        String id = ProtocolJson.requireString(obj, "id");
        Presence<@NonNull String> label;
        if (!obj.has("label")) {
            label = Presence.absent();
        } else if (obj.isNull("label")) {
            throw new ProtocolException("Unexpected null: label");
        } else {
            label = Presence.of(ProtocolJson.requireString(obj, "label"));
        }
        Presence<@NonNull String> placeholder;
        if (!obj.has("placeholder")) {
            placeholder = Presence.absent();
        } else if (obj.isNull("placeholder")) {
            throw new ProtocolException("Unexpected null: placeholder");
        } else {
            placeholder = Presence.of(ProtocolJson.requireString(obj, "placeholder"));
        }
        Presence<@NonNull String> value;
        if (!obj.has("value")) {
            value = Presence.absent();
        } else if (obj.isNull("value")) {
            throw new ProtocolException("Unexpected null: value");
        } else {
            value = Presence.of(ProtocolJson.requireString(obj, "value"));
        }
        Presence<@NonNull Boolean> multiline;
        if (!obj.has("multiline")) {
            multiline = Presence.absent();
        } else if (obj.isNull("multiline")) {
            throw new ProtocolException("Unexpected null: multiline");
        } else {
            multiline = Presence.of(ProtocolJson.requireBoolean(obj, "multiline"));
        }
        Presence<@NonNull Boolean> secret;
        if (!obj.has("secret")) {
            secret = Presence.absent();
        } else if (obj.isNull("secret")) {
            throw new ProtocolException("Unexpected null: secret");
        } else {
            secret = Presence.of(ProtocolJson.requireBoolean(obj, "secret"));
        }
        Presence<@NonNull V1SharedUiTrigger> trigger;
        if (!obj.has("trigger")) {
            trigger = Presence.absent();
        } else if (obj.isNull("trigger")) {
            throw new ProtocolException("Unexpected null: trigger");
        } else {
            trigger = Presence.of(V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger")));
        }
        return new V1SharedUiTextinput(id, label, placeholder, value, multiline, secret, trigger);
    }
    public static Builder builder(@NonNull String id) { return new Builder(id); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull Presence<@NonNull String> label = Presence.absent();
        private @NonNull Presence<@NonNull String> placeholder = Presence.absent();
        private @NonNull Presence<@NonNull String> value = Presence.absent();
        private @NonNull Presence<@NonNull Boolean> multiline = Presence.absent();
        private @NonNull Presence<@NonNull Boolean> secret = Presence.absent();
        private @NonNull Presence<@NonNull V1SharedUiTrigger> trigger = Presence.absent();
        private Builder(@NonNull String id) {
            this.id = java.util.Objects.requireNonNull(id, "id");
        }
        public Builder label(@NonNull Presence<@NonNull String> label) {
            java.util.Objects.requireNonNull(label, "label");
            if (label.isNull()) throw new IllegalArgumentException("label cannot be null");
            this.label = label;
            return this;
        }
        public Builder label(@Nullable String label) {
            this.label = label == null ? Presence.absent() : Presence.of(label);
            return this;
        }
        public Builder placeholder(@NonNull Presence<@NonNull String> placeholder) {
            java.util.Objects.requireNonNull(placeholder, "placeholder");
            if (placeholder.isNull()) throw new IllegalArgumentException("placeholder cannot be null");
            this.placeholder = placeholder;
            return this;
        }
        public Builder placeholder(@Nullable String placeholder) {
            this.placeholder = placeholder == null ? Presence.absent() : Presence.of(placeholder);
            return this;
        }
        public Builder value(@NonNull Presence<@NonNull String> value) {
            java.util.Objects.requireNonNull(value, "value");
            if (value.isNull()) throw new IllegalArgumentException("value cannot be null");
            this.value = value;
            return this;
        }
        public Builder value(@Nullable String value) {
            this.value = value == null ? Presence.absent() : Presence.of(value);
            return this;
        }
        public Builder multiline(@NonNull Presence<@NonNull Boolean> multiline) {
            java.util.Objects.requireNonNull(multiline, "multiline");
            if (multiline.isNull()) throw new IllegalArgumentException("multiline cannot be null");
            this.multiline = multiline;
            return this;
        }
        public Builder multiline(@Nullable Boolean multiline) {
            this.multiline = multiline == null ? Presence.absent() : Presence.of(multiline);
            return this;
        }
        public Builder secret(@NonNull Presence<@NonNull Boolean> secret) {
            java.util.Objects.requireNonNull(secret, "secret");
            if (secret.isNull()) throw new IllegalArgumentException("secret cannot be null");
            this.secret = secret;
            return this;
        }
        public Builder secret(@Nullable Boolean secret) {
            this.secret = secret == null ? Presence.absent() : Presence.of(secret);
            return this;
        }
        public Builder trigger(@NonNull Presence<@NonNull V1SharedUiTrigger> trigger) {
            java.util.Objects.requireNonNull(trigger, "trigger");
            if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
            this.trigger = trigger;
            return this;
        }
        public Builder trigger(@Nullable V1SharedUiTrigger trigger) {
            this.trigger = trigger == null ? Presence.absent() : Presence.of(trigger);
            return this;
        }
        public V1SharedUiTextinput build() { return new V1SharedUiTextinput(id, label, placeholder, value, multiline, secret, trigger); }
    }
}