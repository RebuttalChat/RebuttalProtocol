package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiToggle(@NonNull String id, @NonNull String label, @NonNull Presence<@NonNull String> description, @NonNull Boolean value, @NonNull Presence<@NonNull V1SharedUiTrigger> trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiToggle {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        java.util.Objects.requireNonNull(description, "description");
        if (description.isNull()) throw new IllegalArgumentException("description cannot be null");
        java.util.Objects.requireNonNull(value, "value");
        java.util.Objects.requireNonNull(trigger, "trigger");
        if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
    }
    public @Nullable String descriptionOrNull() { return description.orNull(); }
    public @NonNull String requireDescription() { return description.requireValue(); }
    public @Nullable V1SharedUiTrigger triggerOrNull() { return trigger.orNull(); }
    public @NonNull V1SharedUiTrigger requireTrigger() { return trigger.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "toggle");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            java.util.Objects.requireNonNull(label, "label"); obj.put("label", ProtocolJson.encodeAny(label));
            if (description.isValue()) obj.put("description", ProtocolJson.encodeAny(description.value()));
            else if (description.isNull()) throw new ProtocolException("Unexpected null: description");
            java.util.Objects.requireNonNull(value, "value"); obj.put("value", ProtocolJson.encodeAny(value));
            if (trigger.isValue()) obj.put("trigger", trigger.value().wireValue());
            else if (trigger.isNull()) throw new ProtocolException("Unexpected null: trigger");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiToggle fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "id");
        if (obj.isNull("id")) throw new ProtocolException("Unexpected null: id");
        String id = ProtocolJson.requireString(obj, "id");
        ProtocolJson.requireKey(obj, "label");
        if (obj.isNull("label")) throw new ProtocolException("Unexpected null: label");
        String label = ProtocolJson.requireString(obj, "label");
        Presence<@NonNull String> description;
        if (!obj.has("description")) {
            description = Presence.absent();
        } else if (obj.isNull("description")) {
            throw new ProtocolException("Unexpected null: description");
        } else {
            description = Presence.of(ProtocolJson.requireString(obj, "description"));
        }
        ProtocolJson.requireKey(obj, "value");
        if (obj.isNull("value")) throw new ProtocolException("Unexpected null: value");
        Boolean value = ProtocolJson.requireBoolean(obj, "value");
        Presence<@NonNull V1SharedUiTrigger> trigger;
        if (!obj.has("trigger")) {
            trigger = Presence.absent();
        } else if (obj.isNull("trigger")) {
            throw new ProtocolException("Unexpected null: trigger");
        } else {
            trigger = Presence.of(V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger")));
        }
        return new V1SharedUiToggle(id, label, description, value, trigger);
    }
    public static Builder builder(@NonNull String id, @NonNull String label, @NonNull Boolean value) { return new Builder(id, label, value); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull String label;
        private @NonNull Presence<@NonNull String> description = Presence.absent();
        private @NonNull Boolean value;
        private @NonNull Presence<@NonNull V1SharedUiTrigger> trigger = Presence.absent();
        private Builder(@NonNull String id, @NonNull String label, @NonNull Boolean value) {
            this.id = java.util.Objects.requireNonNull(id, "id");
            this.label = java.util.Objects.requireNonNull(label, "label");
            this.value = java.util.Objects.requireNonNull(value, "value");
        }
        public Builder description(@NonNull Presence<@NonNull String> description) {
            java.util.Objects.requireNonNull(description, "description");
            if (description.isNull()) throw new IllegalArgumentException("description cannot be null");
            this.description = description;
            return this;
        }
        public Builder description(@Nullable String description) {
            this.description = description == null ? Presence.absent() : Presence.of(description);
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
        public V1SharedUiToggle build() { return new V1SharedUiToggle(id, label, description, value, trigger); }
    }
}