package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1SharedUiRoomselect(@NonNull String id, @NonNull Presence<@NonNull String> label, @NonNull Presence<@NonNull RoomId> value, @NonNull Presence<@NonNull V1SharedRoomFilter> roomType, @NonNull Presence<@NonNull Boolean> allowNone, @NonNull Presence<@NonNull V1SharedUiTrigger> trigger) implements uk.co.rebuttalchat.java.protocol.V1SharedUiNode {
    public V1SharedUiRoomselect {
        java.util.Objects.requireNonNull(id, "id");
        java.util.Objects.requireNonNull(label, "label");
        if (label.isNull()) throw new IllegalArgumentException("label cannot be null");
        java.util.Objects.requireNonNull(value, "value");
        if (value.isNull()) throw new IllegalArgumentException("value cannot be null");
        java.util.Objects.requireNonNull(roomType, "room_type");
        if (roomType.isNull()) throw new IllegalArgumentException("room_type cannot be null");
        java.util.Objects.requireNonNull(allowNone, "allow_none");
        if (allowNone.isNull()) throw new IllegalArgumentException("allow_none cannot be null");
        java.util.Objects.requireNonNull(trigger, "trigger");
        if (trigger.isNull()) throw new IllegalArgumentException("trigger cannot be null");
    }
    public @Nullable String labelOrNull() { return label.orNull(); }
    public @NonNull String requireLabel() { return label.requireValue(); }
    public @Nullable RoomId valueOrNull() { return value.orNull(); }
    public @NonNull RoomId requireValue() { return value.requireValue(); }
    public @Nullable V1SharedRoomFilter roomTypeOrNull() { return roomType.orNull(); }
    public @NonNull V1SharedRoomFilter requireRoomType() { return roomType.requireValue(); }
    public @Nullable Boolean allowNoneOrNull() { return allowNone.orNull(); }
    public @NonNull Boolean requireAllowNone() { return allowNone.requireValue(); }
    public @Nullable V1SharedUiTrigger triggerOrNull() { return trigger.orNull(); }
    public @NonNull V1SharedUiTrigger requireTrigger() { return trigger.requireValue(); }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "roomselect");
            java.util.Objects.requireNonNull(id, "id"); obj.put("id", ProtocolJson.encodeAny(id));
            if (label.isValue()) obj.put("label", ProtocolJson.encodeAny(label.value()));
            else if (label.isNull()) throw new ProtocolException("Unexpected null: label");
            if (value.isValue()) obj.put("value", value.value().toString());
            else if (value.isNull()) throw new ProtocolException("Unexpected null: value");
            if (roomType.isValue()) obj.put("room_type", roomType.value().wireValue());
            else if (roomType.isNull()) throw new ProtocolException("Unexpected null: room_type");
            if (allowNone.isValue()) obj.put("allow_none", ProtocolJson.encodeAny(allowNone.value()));
            else if (allowNone.isNull()) throw new ProtocolException("Unexpected null: allow_none");
            if (trigger.isValue()) obj.put("trigger", trigger.value().wireValue());
            else if (trigger.isNull()) throw new ProtocolException("Unexpected null: trigger");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1SharedUiRoomselect fromJson(JSONObject obj) {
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
        Presence<@NonNull RoomId> value;
        if (!obj.has("value")) {
            value = Presence.absent();
        } else if (obj.isNull("value")) {
            throw new ProtocolException("Unexpected null: value");
        } else {
            value = Presence.of(RoomId.of(ProtocolJson.requireUuid(obj, "value")));
        }
        Presence<@NonNull V1SharedRoomFilter> roomType;
        if (!obj.has("room_type")) {
            roomType = Presence.absent();
        } else if (obj.isNull("room_type")) {
            throw new ProtocolException("Unexpected null: room_type");
        } else {
            roomType = Presence.of(V1SharedRoomFilter.fromWire(ProtocolJson.requireString(obj, "room_type")));
        }
        Presence<@NonNull Boolean> allowNone;
        if (!obj.has("allow_none")) {
            allowNone = Presence.absent();
        } else if (obj.isNull("allow_none")) {
            throw new ProtocolException("Unexpected null: allow_none");
        } else {
            allowNone = Presence.of(ProtocolJson.requireBoolean(obj, "allow_none"));
        }
        Presence<@NonNull V1SharedUiTrigger> trigger;
        if (!obj.has("trigger")) {
            trigger = Presence.absent();
        } else if (obj.isNull("trigger")) {
            throw new ProtocolException("Unexpected null: trigger");
        } else {
            trigger = Presence.of(V1SharedUiTrigger.fromWire(ProtocolJson.requireString(obj, "trigger")));
        }
        return new V1SharedUiRoomselect(id, label, value, roomType, allowNone, trigger);
    }
    public static Builder builder(@NonNull String id) { return new Builder(id); }
    public static final class Builder {
        private @NonNull String id;
        private @NonNull Presence<@NonNull String> label = Presence.absent();
        private @NonNull Presence<@NonNull RoomId> value = Presence.absent();
        private @NonNull Presence<@NonNull V1SharedRoomFilter> roomType = Presence.absent();
        private @NonNull Presence<@NonNull Boolean> allowNone = Presence.absent();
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
        public Builder value(@NonNull Presence<@NonNull RoomId> value) {
            java.util.Objects.requireNonNull(value, "value");
            if (value.isNull()) throw new IllegalArgumentException("value cannot be null");
            this.value = value;
            return this;
        }
        public Builder value(@Nullable RoomId value) {
            this.value = value == null ? Presence.absent() : Presence.of(value);
            return this;
        }
        public Builder roomType(@NonNull Presence<@NonNull V1SharedRoomFilter> roomType) {
            java.util.Objects.requireNonNull(roomType, "room_type");
            if (roomType.isNull()) throw new IllegalArgumentException("room_type cannot be null");
            this.roomType = roomType;
            return this;
        }
        public Builder roomType(@Nullable V1SharedRoomFilter roomType) {
            this.roomType = roomType == null ? Presence.absent() : Presence.of(roomType);
            return this;
        }
        public Builder allowNone(@NonNull Presence<@NonNull Boolean> allowNone) {
            java.util.Objects.requireNonNull(allowNone, "allow_none");
            if (allowNone.isNull()) throw new IllegalArgumentException("allow_none cannot be null");
            this.allowNone = allowNone;
            return this;
        }
        public Builder allowNone(@Nullable Boolean allowNone) {
            this.allowNone = allowNone == null ? Presence.absent() : Presence.of(allowNone);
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
        public V1SharedUiRoomselect build() { return new V1SharedUiRoomselect(id, label, value, roomType, allowNone, trigger); }
    }
}