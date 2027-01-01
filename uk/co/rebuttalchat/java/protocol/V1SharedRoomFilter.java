package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V1SharedRoomFilter {
    VOICE("voice"),
    TEXT("text"),
    STAGE("stage"),
    ANNOUNCEMENT("announcement"),
    ANY("any");
    private final String wire;
    V1SharedRoomFilter(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V1SharedRoomFilter fromWire(String raw) { for (V1SharedRoomFilter v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v1_shared_room_filter: " + raw); }
}