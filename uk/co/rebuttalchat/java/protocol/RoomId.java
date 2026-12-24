package uk.co.rebuttalchat.java.protocol;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;
public record RoomId(UUID value) implements Serializable {
    public RoomId { Objects.requireNonNull(value, "value"); }
    public static RoomId random() { return new RoomId(UUID.randomUUID()); }
    public static RoomId of(UUID raw) { return raw != null ? new RoomId(raw) : null; }
    public static RoomId parse(String raw) { return new RoomId(UUID.fromString(raw)); }
    @Override public String toString() { return value.toString(); }
}