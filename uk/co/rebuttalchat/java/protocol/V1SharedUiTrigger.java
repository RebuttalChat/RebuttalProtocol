package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V1SharedUiTrigger {
    CHANGE("change"),
    SUBMIT("submit");
    private final String wire;
    V1SharedUiTrigger(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V1SharedUiTrigger fromWire(String raw) { for (V1SharedUiTrigger v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v1_shared_ui_trigger: " + raw); }
}