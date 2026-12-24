package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V1SharedRoomType {
    VOICE("voice"),
    TEXT("text"),
    STAGE("stage"),
    ANNOUNCEMENT("announcement");
    private final String wire;
    V1SharedRoomType(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V1SharedRoomType fromWire(String raw) { for (V1SharedRoomType v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v1_shared_room_type: " + raw); }
}