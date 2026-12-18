package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcPresentCustomWindow(V1SharedCustomWindow window) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "present_custom_window");
            java.util.Objects.requireNonNull(window, "window"); obj.put("window", window.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPresentCustomWindow fromJson(JSONObject obj) {
        V1SharedCustomWindow window = V1SharedCustomWindow.fromJson(ProtocolJson.requireObject(obj, "window"));
        return new V1StcPresentCustomWindow(window);
    }
    public static Builder builder(V1SharedCustomWindow window) { return new Builder(window); }
    public static final class Builder {
        private V1SharedCustomWindow window;
        private Builder(V1SharedCustomWindow window) {
            this.window = java.util.Objects.requireNonNull(window, "window");
        }

        public V1StcPresentCustomWindow build() { return new V1StcPresentCustomWindow(window); }
    }
}