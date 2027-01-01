package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiColor(@NonNull String id, @NonNull Presence<@NonNull String> label, @NonNull String value, @NonNull Presence<@NonNull Boolean> allowAlpha, @NonNull Presence<@NonNull V1SharedUiTrigger> trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiColor {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        if (label.isNull()) throw new IllegalArgumentException("label cannot be null");
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(allowAlpha, "allow_alpha");
        if (allowAlpha.isNull()) throw new IllegalArgumentException("allow_alpha cannot be null");
        java.util.Objects.requireNonNull(trigger, "trigger");
        if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
    }
    public @Nullable String labelOrNull() { return label.orNull(); }
    public @NonNull String requireLabel() { return label.requireValue(); }
    public @Nullable Boolean allowAlphaOrNull() { return allowAlpha.orNull(); }
    public @NonNull Boolean requireAllowAlpha() { return allowAlpha.requireValue(); }
    public @Nullable V1SharedUiTrigger triggerOrNull() { return trigger.orNull(); }
    public @NonNull V1SharedUiTrigger requireTrigger() { return trigger.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "color");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            if (label.isValue()) obj.put("label", ProtocolJson.encodeAny(label.value()));
            else if (label.isNull()) throw new ProtocolException("Unexpected null: label");
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
            if (allowAlpha.isValue()) obj.put("allow_alpha", ProtocolJson.encodeAny(allowAlpha.value()));
            else if (allowAlpha.isNull()) throw new ProtocolException("Unexpected null: allow_alpha");
            if (trigger.isValue()) obj.put("trigger", trigger.value().wireValue());
            else if (trigger.isNull()) throw new ProtocolException("Unexpected null: trigger");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiColor fromJson(JSONObject obj) {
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
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        String value = ProtocolJson.requireString(obj, "value");
        Presence<@NonNull Boolean> allowAlpha;
        if (!obj.has("allow_alpha")) {
            allowAlpha = Presence.absent();
        } else if (obj.isNull("allow_alpha")) {
            throw new ProtocolException("Unexpected null: allow_alpha");
        } else {
            allowAlpha = Presence.of(ProtocolJson.requireBoolean(obj, "allow_alpha"));
        }
        Presence<@NonNull V1SharedUiTrigger> trigger;
        if (!obj.has("trigger")) {
            trigger = Presence.absent();
        } else if (obj.isNull("trigger")) {
            throw new ProtocolException("Unexpected null: trigger");
        } else {
            trigger = Presence.of(V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger")));
        }
        return new V1SharedUiColor(id, label, value, allowAlpha, trigger);
    }
    public static Builder builder(@NonNull String id, @NonNull String value) { return new Builder(id, value); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull Presence<@NonNull String> label = Presence.absent();
        private @NonNull String value;
        private @NonNull Presence<@NonNull Boolean> allowAlpha = Presence.absent();
        private @NonNull Presence<@NonNull V1SharedUiTrigger> trigger = Presence.absent();
        private Builder(@NonNull String id, @NonNull String value) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.value = java.util.Objects.requireNonNull(value, "value");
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
        public Builder allowAlpha(@NonNull Presence<@NonNull Boolean> allowAlpha) {
            java.util.Objects.requireNonNull(allowAlpha, "allow_alpha");
            if (allowAlpha.isNull()) throw new IllegalArgumentException("allow_alpha cannot be null");
            this.allowAlpha = allowAlpha;
            return this;
        }
        public Builder allowAlpha(@Nullable Boolean allowAlpha) {
            this.allowAlpha = allowAlpha == null ? Presence.absent() : Presence.of(allowAlpha);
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
        public V1SharedUiColor build() { return new V1SharedUiColor(id, label, value, allowAlpha, trigger); }
    }
}