package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V1SharedUiButtonStyle {
    DEFAULT("default"),
    SUGGESTED("suggested"),
    DESTRUCTIVE("destructive");
    private final String wire;
    V1SharedUiButtonStyle(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V1SharedUiButtonStyle fromWire(String raw) { for (V1SharedUiButtonStyle v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v1_shared_ui_button_style: " + raw); }
}