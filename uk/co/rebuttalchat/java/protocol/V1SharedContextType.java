package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V1SharedContextType {
    USER("user"),
    ROOM("room"),
    VOICE_ROOM("voice_room"),
    TEXT_ROOM("text_room"),
    MESSAGE("message");
    private final String wire;
    V1SharedContextType(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V1SharedContextType fromWire(String raw) { for (V1SharedContextType v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v1_shared_context_type: " + raw); }
}