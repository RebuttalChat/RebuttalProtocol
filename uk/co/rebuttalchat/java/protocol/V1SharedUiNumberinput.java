package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiNumberinput(@NonNull String id, @NonNull Presence<@NonNull String> label, @NonNull Presence<@NonNull Double> value, @NonNull Presence<@NonNull Double> min, @NonNull Presence<@NonNull Double> max, @NonNull Presence<@NonNull Double> step, @NonNull Presence<@NonNull V1SharedUiTrigger> trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiNumberinput {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        if (label.isNull()) throw new IllegalArgumentException("label cannot be null");
        java.util.Objects.requireNonNull(value, "value");
        if (value.isNull()) throw new IllegalArgumentException("value cannot be null");
        java.util.Objects.requireNonNull(min, "min");
        if (min.isNull()) throw new IllegalArgumentException("min cannot be null");
        java.util.Objects.requireNonNull(max, "max");
        if (max.isNull()) throw new IllegalArgumentException("max cannot be null");
        java.util.Objects.requireNonNull(step, "step");
        if (step.isNull()) throw new IllegalArgumentException("step cannot be null");
        java.util.Objects.requireNonNull(trigger, "trigger");
        if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
    }
    public @Nullable String labelOrNull() { return label.orNull(); }
    public @NonNull String requireLabel() { return label.requireValue(); }
    public @Nullable Double valueOrNull() { return value.orNull(); }
    public @NonNull Double requireValue() { return value.requireValue(); }
    public @Nullable Double minOrNull() { return min.orNull(); }
    public @NonNull Double requireMin() { return min.requireValue(); }
    public @Nullable Double maxOrNull() { return max.orNull(); }
    public @NonNull Double requireMax() { return max.requireValue(); }
    public @Nullable Double stepOrNull() { return step.orNull(); }
    public @NonNull Double requireStep() { return step.requireValue(); }
    public @Nullable V1SharedUiTrigger triggerOrNull() { return trigger.orNull(); }
    public @NonNull V1SharedUiTrigger requireTrigger() { return trigger.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "numberinput");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            if (label.isValue()) obj.put("label", ProtocolJson.encodeAny(label.value()));
            else if (label.isNull()) throw new ProtocolException("Unexpected null: label");
            if (value.isValue()) obj.put("value", ProtocolJson.encodeAny(value.value()));
            else if (value.isNull()) throw new ProtocolException("Unexpected null: value");
            if (min.isValue()) obj.put("min", ProtocolJson.encodeAny(min.value()));
            else if (min.isNull()) throw new ProtocolException("Unexpected null: min");
            if (max.isValue()) obj.put("max", ProtocolJson.encodeAny(max.value()));
            else if (max.isNull()) throw new ProtocolException("Unexpected null: max");
            if (step.isValue()) obj.put("step", ProtocolJson.encodeAny(step.value()));
            else if (step.isNull()) throw new ProtocolException("Unexpected null: step");
            if (trigger.isValue()) obj.put("trigger", trigger.value().wireValue());
            else if (trigger.isNull()) throw new ProtocolException("Unexpected null: trigger");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiNumberinput fromJson(JSONObject obj) {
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
        Presence<@NonNull Double> value;
        if (!obj.has("value")) {
            value = Presence.absent();
        } else if (obj.isNull("value")) {
            throw new ProtocolException("Unexpected null: value");
        } else {
            value = Presence.of(ProtocolJson.requireDouble(obj, "value"));
        }
        Presence<@NonNull Double> min;
        if (!obj.has("min")) {
            min = Presence.absent();
        } else if (obj.isNull("min")) {
            throw new ProtocolException("Unexpected null: min");
        } else {
            min = Presence.of(ProtocolJson.requireDouble(obj, "min"));
        }
        Presence<@NonNull Double> max;
        if (!obj.has("max")) {
            max = Presence.absent();
        } else if (obj.isNull("max")) {
            throw new ProtocolException("Unexpected null: max");
        } else {
            max = Presence.of(ProtocolJson.requireDouble(obj, "max"));
        }
        Presence<@NonNull Double> step;
        if (!obj.has("step")) {
            step = Presence.absent();
        } else if (obj.isNull("step")) {
            throw new ProtocolException("Unexpected null: step");
        } else {
            step = Presence.of(ProtocolJson.requireDouble(obj, "step"));
        }
        Presence<@NonNull V1SharedUiTrigger> trigger;
        if (!obj.has("trigger")) {
            trigger = Presence.absent();
        } else if (obj.isNull("trigger")) {
            throw new ProtocolException("Unexpected null: trigger");
        } else {
            trigger = Presence.of(V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger")));
        }
        return new V1SharedUiNumberinput(id, label, value, min, max, step, trigger);
    }
    public static Builder builder(@NonNull String id) { return new Builder(id); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull Presence<@NonNull String> label = Presence.absent();
        private @NonNull Presence<@NonNull Double> value = Presence.absent();
        private @NonNull Presence<@NonNull Double> min = Presence.absent();
        private @NonNull Presence<@NonNull Double> max = Presence.absent();
        private @NonNull Presence<@NonNull Double> step = Presence.absent();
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
        public Builder value(@NonNull Presence<@NonNull Double> value) {
            java.util.Objects.requireNonNull(value, "value");
            if (value.isNull()) throw new IllegalArgumentException("value cannot be null");
            this.value = value;
            return this;
        }
        public Builder value(@Nullable Double value) {
            this.value = value == null ? Presence.absent() : Presence.of(value);
            return this;
        }
        public Builder min(@NonNull Presence<@NonNull Double> min) {
            java.util.Objects.requireNonNull(min, "min");
            if (min.isNull()) throw new IllegalArgumentException("min cannot be null");
            this.min = min;
            return this;
        }
        public Builder min(@Nullable Double min) {
            this.min = min == null ? Presence.absent() : Presence.of(min);
            return this;
        }
        public Builder max(@NonNull Presence<@NonNull Double> max) {
            java.util.Objects.requireNonNull(max, "max");
            if (max.isNull()) throw new IllegalArgumentException("max cannot be null");
            this.max = max;
            return this;
        }
        public Builder max(@Nullable Double max) {
            this.max = max == null ? Presence.absent() : Presence.of(max);
            return this;
        }
        public Builder step(@NonNull Presence<@NonNull Double> step) {
            java.util.Objects.requireNonNull(step, "step");
            if (step.isNull()) throw new IllegalArgumentException("step cannot be null");
            this.step = step;
            return this;
        }
        public Builder step(@Nullable Double step) {
            this.step = step == null ? Presence.absent() : Presence.of(step);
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
        public V1SharedUiNumberinput build() { return new V1SharedUiNumberinput(id, label, value, min, max, step, trigger); }
    }
}