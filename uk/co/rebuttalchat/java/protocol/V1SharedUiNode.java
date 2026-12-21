package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public sealed interface V1SharedUiNode permits uk.co.rebuttalchat.java.protocol.V1SharedUiSection, uk.co.rebuttalchat.java.protocol.V1SharedUiHstack, uk.co.rebuttalchat.java.protocol.V1SharedUiVstack, uk.co.rebuttalchat.java.protocol.V1SharedUiText, uk.co.rebuttalchat.java.protocol.V1SharedUiImage, uk.co.rebuttalchat.java.protocol.V1SharedUiDivider, uk.co.rebuttalchat.java.protocol.V1SharedUiTextinput, uk.co.rebuttalchat.java.protocol.V1SharedUiNumberinput, uk.co.rebuttalchat.java.protocol.V1SharedUiSlider, uk.co.rebuttalchat.java.protocol.V1SharedUiColor, uk.co.rebuttalchat.java.protocol.V1SharedUiToggle, uk.co.rebuttalchat.java.protocol.V1SharedUiSelect, uk.co.rebuttalchat.java.protocol.V1SharedUiUserselect, uk.co.rebuttalchat.java.protocol.V1SharedUiRoomselect, uk.co.rebuttalchat.java.protocol.V1SharedUiButtonNode {
    JSONObject toJson();
    static V1SharedUiNode parse(String rawJson) { try { return fromJson(new JSONObject(rawJson)); } catch (Exception e) { if (e instanceof ProtocolException pe) throw pe; throw new ProtocolException("Malformed JSON: " + e.getMessage()); } }
    static V1SharedUiNode fromJson(JSONObject obj) {
        String type = ProtocolJson.requireString(obj, "type");
        return switch (type) {
            case "section" -> uk.co.rebuttalchat.java.protocol.V1SharedUiSection.fromJson(obj);
            case "hstack" -> uk.co.rebuttalchat.java.protocol.V1SharedUiHstack.fromJson(obj);
            case "vstack" -> uk.co.rebuttalchat.java.protocol.V1SharedUiVstack.fromJson(obj);
            case "text" -> uk.co.rebuttalchat.java.protocol.V1SharedUiText.fromJson(obj);
            case "image" -> uk.co.rebuttalchat.java.protocol.V1SharedUiImage.fromJson(obj);
            case "divider" -> uk.co.rebuttalchat.java.protocol.V1SharedUiDivider.fromJson(obj);
            case "textinput" -> uk.co.rebuttalchat.java.protocol.V1SharedUiTextinput.fromJson(obj);
            case "numberinput" -> uk.co.rebuttalchat.java.protocol.V1SharedUiNumberinput.fromJson(obj);
            case "slider" -> uk.co.rebuttalchat.java.protocol.V1SharedUiSlider.fromJson(obj);
            case "color" -> uk.co.rebuttalchat.java.protocol.V1SharedUiColor.fromJson(obj);
            case "toggle" -> uk.co.rebuttalchat.java.protocol.V1SharedUiToggle.fromJson(obj);
            case "select" -> uk.co.rebuttalchat.java.protocol.V1SharedUiSelect.fromJson(obj);
            case "userselect" -> uk.co.rebuttalchat.java.protocol.V1SharedUiUserselect.fromJson(obj);
            case "roomselect" -> uk.co.rebuttalchat.java.protocol.V1SharedUiRoomselect.fromJson(obj);
            case "button" -> uk.co.rebuttalchat.java.protocol.V1SharedUiButtonNode.fromJson(obj);
            default -> throw new ProtocolException("Unknown packet type: " + type);
        };
    }
}