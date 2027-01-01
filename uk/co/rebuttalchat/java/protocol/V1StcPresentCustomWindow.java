package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcPresentCustomWindow(@NonNull V1SharedCustomWindow window) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcPresentCustomWindow {
        java.util.Objects.requireNonNull(window, "window");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "present_custom_window");
            java.util.Objects.requireNonNull(window, "window"); obj.put("window", window.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcPresentCustomWindow fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "window");
        if (obj.isNull("window")) throw new ProtocolException("Unexpected null: window");
        V1SharedCustomWindow window = V1SharedCustomWindow.fromJson(ProtocolJson.requireObject(obj, "window"));
        return new V1StcPresentCustomWindow(window);
    }
    public static Builder builder(@NonNull V1SharedCustomWindow window) { return new Builder(window); }
    public static final class Builder {
        private @NonNull V1SharedCustomWindow window;
        private Builder(@NonNull V1SharedCustomWindow window) {
            this.window = java.util.Objects.requireNonNull(window, "window");
        }

        public V1StcPresentCustomWindow build() { return new V1StcPresentCustomWindow(window); }
    }
}