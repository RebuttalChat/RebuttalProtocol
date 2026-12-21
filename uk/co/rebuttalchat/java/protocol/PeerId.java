package uk.co.rebuttalchat.java.protocol;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;
public record PeerId(UUID value) implements Serializable {
    public PeerId { Objects.requireNonNull(value, "value"); }
    public static PeerId random() { return new PeerId(UUID.randomUUID()); }
    public static PeerId of(UUID raw) { return raw != null ? new PeerId(raw) : null; }
    public static PeerId parse(String raw) { return new PeerId(UUID.fromString(raw)); }
    @Override public String toString() { return value.toString(); }
}