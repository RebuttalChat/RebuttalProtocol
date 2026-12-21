package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public sealed interface V0StcPacket extends uk.co.rebuttalchat.java.protocol.AnyStcPacket permits uk.co.rebuttalchat.java.protocol.V0StcConnectPacket, uk.co.rebuttalchat.java.protocol.V0StcLoginChallenge, uk.co.rebuttalchat.java.protocol.V0StcRefreshNow {
    JSONObject toJson();
    static V0StcPacket parse(String rawJson) { try { return fromJson(new JSONObject(rawJson)); } catch (Exception e) { if (e instanceof ProtocolException pe) throw pe; throw new ProtocolException("Malformed JSON: " + e.getMessage()); } }
    static V0StcPacket fromJson(JSONObject obj) {
        String type = ProtocolJson.requireString(obj, "type");
        return switch (type) {
            case "connect" -> uk.co.rebuttalchat.java.protocol.V0StcConnectPacket.fromJson(obj);
            case "login_challenge" -> uk.co.rebuttalchat.java.protocol.V0StcLoginChallenge.fromJson(obj);
            case "refresh_now" -> uk.co.rebuttalchat.java.protocol.V0StcRefreshNow.fromJson(obj);
            default -> throw new ProtocolException("Unknown packet type: " + type);
        };
    }
}