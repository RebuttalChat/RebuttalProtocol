package uk.co.rebuttalchat.java.protocol;
import java.util.Objects;
public record Presence<T>(State state, T value) {
    public enum State { ABSENT, NULL, VALUE }
    public Presence {
        Objects.requireNonNull(state, "state");
        if (state == State.VALUE) Objects.requireNonNull(value, "value");
        else if (value != null) throw new IllegalArgumentException("Only VALUE may carry a value");
    }
    public static <T> Presence<T> absent() { return new Presence<>(State.ABSENT, null); }
    public static <T> Presence<T> nullValue() { return new Presence<>(State.NULL, null); }
    public static <T> Presence<T> of(T value) { return new Presence<>(State.VALUE, value); }
    public boolean isAbsent() { return state == State.ABSENT; }
    public boolean isNull() { return state == State.NULL; }
    public boolean isValue() { return state == State.VALUE; }
    public T orNull() { return value; }
    public T requireValue() { if (state != State.VALUE) throw new IllegalStateException("Expected VALUE, got " + state); return value; }
}