package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public sealed interface V0CtsPacket extends uk.co.rebuttalchat.java.protocol.AnyCtsPacket permits uk.co.rebuttalchat.java.protocol.V0CtsLogin, uk.co.rebuttalchat.java.protocol.V0CtsSignup, uk.co.rebuttalchat.java.protocol.V0CtsLoginTwoFactor {
    JSONObject toJson();
    static V0CtsPacket parse(String rawJson) { try { return fromJson(new JSONObject(rawJson)); } catch (Exception e) { if (e instanceof ProtocolException pe) throw pe; throw new ProtocolException("Malformed JSON: " + e.getMessage()); } }
    static V0CtsPacket fromJson(JSONObject obj) {
        String type = ProtocolJson.requireString(obj, "type");
        return switch (type) {
            case "login" -> uk.co.rebuttalchat.java.protocol.V0CtsLogin.fromJson(obj);
            case "signup" -> uk.co.rebuttalchat.java.protocol.V0CtsSignup.fromJson(obj);
            case "login_two_factor" -> uk.co.rebuttalchat.java.protocol.V0CtsLoginTwoFactor.fromJson(obj);
            default -> throw new ProtocolException("Unknown packet type: " + type);
        };
    }
}