package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiSelect(@NonNull String id, @NonNull Presence<@NonNull String> label, @NonNull Presence<@NonNull String> value, java.util.@NonNull List<@NonNull V1SharedUiSelectOption> options, @NonNull Presence<@NonNull V1SharedUiTrigger> trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiSelect {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        if (label.isNull()) throw new IllegalArgumentException("label cannot be null");
        java.util.Objects.requireNonNull(value, "value");
        if (value.isNull()) throw new IllegalArgumentException("value cannot be null");
        java.util.Objects.requireNonNull(options, "options");
        java.util.Objects.requireNonNull(trigger, "trigger");
        if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
    }
    public @Nullable String labelOrNull() { return label.orNull(); }
    public @NonNull String requireLabel() { return label.requireValue(); }
    public @Nullable String valueOrNull() { return value.orNull(); }
    public @NonNull String requireValue() { return value.requireValue(); }
    public @Nullable V1SharedUiTrigger triggerOrNull() { return trigger.orNull(); }
    public @NonNull V1SharedUiTrigger requireTrigger() { return trigger.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "select");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            if (label.isValue()) obj.put("label", ProtocolJson.encodeAny(label.value()));
            else if (label.isNull()) throw new ProtocolException("Unexpected null: label");
            if (value.isValue()) obj.put("value", ProtocolJson.encodeAny(value.value()));
            else if (value.isNull()) throw new ProtocolException("Unexpected null: value");
            java.util.Objects.requireNonNull(options, "options"); obj.put("options", ProtocolJson.toJsonArray(options, item -> item.toJson()));
            if (trigger.isValue()) obj.put("trigger", trigger.value().wireValue());
            else if (trigger.isNull()) throw new ProtocolException("Unexpected null: trigger");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSelect fromJson(JSONObject obj) {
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
        Presence<@NonNull String> value;
        if (!obj.has("value")) {
            value = Presence.absent();
        } else if (obj.isNull("value")) {
            throw new ProtocolException("Unexpected null: value");
        } else {
            value = Presence.of(ProtocolJson.requireString(obj, "value"));
        }
        ProtocolJson.requireKey(obj, "options");
        if (obj.isNull("options")) throw new ProtocolException("Unexpected null: options");
        java.util.List<@NonNull V1SharedUiSelectOption> options = ProtocolJson.requireList(obj, "options", (arr, i) -> V1SharedUiSelectOption.fromJson(ProtocolJson.requireArrayObject(arr, i)));
        Presence<@NonNull V1SharedUiTrigger> trigger;
        if (!obj.has("trigger")) {
            trigger = Presence.absent();
        } else if (obj.isNull("trigger")) {
            throw new ProtocolException("Unexpected null: trigger");
        } else {
            trigger = Presence.of(V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger")));
        }
        return new V1SharedUiSelect(id, label, value, options, trigger);
    }
    public static Builder builder(@NonNull String id, java.util.@NonNull List<@NonNull V1SharedUiSelectOption> options) { return new Builder(id, options); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull Presence<@NonNull String> label = Presence.absent();
        private @NonNull Presence<@NonNull String> value = Presence.absent();
        private java.util.@NonNull List<@NonNull V1SharedUiSelectOption> options;
        private @NonNull Presence<@NonNull V1SharedUiTrigger> trigger = Presence.absent();
        private Builder(@NonNull String id, java.util.@NonNull List<@NonNull V1SharedUiSelectOption> options) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.options = java.util.Objects.requireNonNull(options, "options");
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
        public V1SharedUiSelect build() { return new V1SharedUiSelect(id, label, value, options, trigger); }
    }
}