package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiSlider(@NonNull String id, @NonNull Presence<@NonNull String> label, @NonNull Double value, @NonNull Double min, @NonNull Double max, @NonNull Presence<@NonNull Double> step, @NonNull Presence<@NonNull Boolean> showValue, @NonNull Presence<@NonNull V1SharedUiTrigger> trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiSlider {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        if (label.isNull()) throw new IllegalArgumentException("label cannot be null");
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(min, "min");
        java.util.Objects.requireNonNull(max, "max");
        java.util.Objects.requireNonNull(step, "step");
        if (step.isNull()) throw new IllegalArgumentException("step cannot be null");
        java.util.Objects.requireNonNull(showValue, "show_value");
        if (showValue.isNull()) throw new IllegalArgumentException("show_value cannot be null");
        java.util.Objects.requireNonNull(trigger, "trigger");
        if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
    }
    public @Nullable String labelOrNull() { return label.orNull(); }
    public @NonNull String requireLabel() { return label.requireValue(); }
    public @Nullable Double stepOrNull() { return step.orNull(); }
    public @NonNull Double requireStep() { return step.requireValue(); }
    public @Nullable Boolean showValueOrNull() { return showValue.orNull(); }
    public @NonNull Boolean requireShowValue() { return showValue.requireValue(); }
    public @Nullable V1SharedUiTrigger triggerOrNull() { return trigger.orNull(); }
    public @NonNull V1SharedUiTrigger requireTrigger() { return trigger.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "slider");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            if (label.isValue()) obj.put("label", ProtocolJson.encodeAny(label.value()));
            else if (label.isNull()) throw new ProtocolException("Unexpected null: label");
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
            java.util.Objects.requireNonNull(min, "min"); obj.put("min", ProtocolJson.encodeAny(min));
            java.util.Objects.requireNonNull(max, "max"); obj.put("max", ProtocolJson.encodeAny(max));
            if (step.isValue()) obj.put("step", ProtocolJson.encodeAny(step.value()));
            else if (step.isNull()) throw new ProtocolException("Unexpected null: step");
            if (showValue.isValue()) obj.put("show_value", ProtocolJson.encodeAny(showValue.value()));
            else if (showValue.isNull()) throw new ProtocolException("Unexpected null: show_value");
            if (trigger.isValue()) obj.put("trigger", trigger.value().wireValue());
            else if (trigger.isNull()) throw new ProtocolException("Unexpected null: trigger");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiSlider fromJson(JSONObject obj) {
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
        Double value = ProtocolJson.requireDouble(obj, "value");
        ProtocolJson.requireKey(obj, "min");
        if (obj.isNull("min")) throw new ProtocolException("Unexpected null: min");
        Double min = ProtocolJson.requireDouble(obj, "min");
        ProtocolJson.requireKey(obj, "max");
        if (obj.isNull("max")) throw new ProtocolException("Unexpected null: max");
        Double max = ProtocolJson.requireDouble(obj, "max");
        Presence<@NonNull Double> step;
        if (!obj.has("step")) {
            step = Presence.absent();
        } else if (obj.isNull("step")) {
            throw new ProtocolException("Unexpected null: step");
        } else {
            step = Presence.of(ProtocolJson.requireDouble(obj, "step"));
        }
        Presence<@NonNull Boolean> showValue;
        if (!obj.has("show_value")) {
            showValue = Presence.absent();
        } else if (obj.isNull("show_value")) {
            throw new ProtocolException("Unexpected null: show_value");
        } else {
            showValue = Presence.of(ProtocolJson.requireBoolean(obj, "show_value"));
        }
        Presence<@NonNull V1SharedUiTrigger> trigger;
        if (!obj.has("trigger")) {
            trigger = Presence.absent();
        } else if (obj.isNull("trigger")) {
            throw new ProtocolException("Unexpected null: trigger");
        } else {
            trigger = Presence.of(V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger")));
        }
        return new V1SharedUiSlider(id, label, value, min, max, step, showValue, trigger);
    }
    public static Builder builder(@NonNull String id, @NonNull Double value, @NonNull Double min, @NonNull Double max) { return new Builder(id, value, min, max); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull Presence<@NonNull String> label = Presence.absent();
        private @NonNull Double value;
        private @NonNull Double min;
        private @NonNull Double max;
        private @NonNull Presence<@NonNull Double> step = Presence.absent();
        private @NonNull Presence<@NonNull Boolean> showValue = Presence.absent();
        private @NonNull Presence<@NonNull V1SharedUiTrigger> trigger = Presence.absent();
        private Builder(@NonNull String id, @NonNull Double value, @NonNull Double min, @NonNull Double max) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.value = java.util.Objects.requireNonNull(value, "value");
            this.min = java.util.Objects.requireNonNull(min, "min");
            this.max = java.util.Objects.requireNonNull(max, "max");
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
        public Builder showValue(@NonNull Presence<@NonNull Boolean> showValue) {
            java.util.Objects.requireNonNull(showValue, "show_value");
            if (showValue.isNull()) throw new IllegalArgumentException("show_value cannot be null");
            this.showValue = showValue;
            return this;
        }
        public Builder showValue(@Nullable Boolean showValue) {
            this.showValue = showValue == null ? Presence.absent() : Presence.of(showValue);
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
        public V1SharedUiSlider build() { return new V1SharedUiSlider(id, label, value, min, max, step, showValue, trigger); }
    }
}