package uk.co.rebuttalchat.java.protocol;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;
public record UserId(UUID value) implements Serializable {
    public UserId { Objects.requireNonNull(value, "value"); }
    public static UserId random() { return new UserId(UUID.randomUUID()); }
    public static UserId of(UUID raw) { return raw != null ? new UserId(raw) : null; }
    public static UserId parse(String raw) { return new UserId(UUID.fromString(raw)); }
    @Override public String toString() { return value.toString(); }
}