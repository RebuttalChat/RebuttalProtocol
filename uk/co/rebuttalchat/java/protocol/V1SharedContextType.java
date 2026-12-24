package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V1SharedContextType {
    USER("user"),
    VOICE_ROOM("voice_room"),
    TEXT_ROOM("text_room"),
    PRIVATE_VOICE_ROOM("private_voice_room"),
    PRIVATE_TEXT_ROOM("private_text_room"),
    STAGE_ROOM("stage_room"),
    ANNOUNCEMENT_ROOM("announcement_room"),
    MESSAGE("message");
    private final String wire;
    V1SharedContextType(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V1SharedContextType fromWire(String raw) { for (V1SharedContextType v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v1_shared_context_type: " + raw); }
}