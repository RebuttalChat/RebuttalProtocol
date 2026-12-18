package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V1SharedUiTextStyle {
    BODY("body"),
    HEADING("heading"),
    CAPTION("caption"),
    MONOSPACE("monospace"),
    ERROR("error");
    private final String wire;
    V1SharedUiTextStyle(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V1SharedUiTextStyle fromWire(String raw) { for (V1SharedUiTextStyle v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v1_shared_ui_text_style: " + raw); }
}