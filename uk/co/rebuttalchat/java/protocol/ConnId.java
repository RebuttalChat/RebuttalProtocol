package uk.co.rebuttalchat.java.protocol;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;
public record ConnId(UUID value) implements Serializable {
    public ConnId { Objects.requireNonNull(value, "value"); }
    public static ConnId random() { return new ConnId(UUID.randomUUID()); }
    public static ConnId of(UUID raw) { return raw != null ? new ConnId(raw) : null; }
    public static ConnId parse(String raw) { return new ConnId(UUID.fromString(raw)); }
    @Override public String toString() { return value.toString(); }
}