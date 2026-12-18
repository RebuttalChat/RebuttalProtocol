package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
public enum V0SharedLoginChallengeReason {
    RETRY_NEW_CONN_ID("retry_new_conn_id"),
    TWO_FACTOR_REQUIRED("two_factor_required");
    private final String wire;
    V0SharedLoginChallengeReason(String wire) { this.wire = wire; }
    public String wireValue() { return wire; }
    public static V0SharedLoginChallengeReason fromWire(String raw) { for (V0SharedLoginChallengeReason v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown v0_shared_login_challenge_reason: " + raw); }
}