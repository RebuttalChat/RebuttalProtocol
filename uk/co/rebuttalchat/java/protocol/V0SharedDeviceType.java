package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V0SharedDeviceType {
    MOBILE("mobile"),
    DESKTOP("desktop"),
    BOT("bot"),
    OTHER("other");
    private final String wire;
    V0SharedDeviceType(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V0SharedDeviceType fromWire(String raw) { for (V0SharedDeviceType v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v0_shared_device_type: " + raw); }
}