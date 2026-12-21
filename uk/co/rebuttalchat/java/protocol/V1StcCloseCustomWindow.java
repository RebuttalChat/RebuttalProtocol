package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcCloseCustomWindow(String windowId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "close_custom_window");
            java.util.Objects.requireNonNull(windowId, "window_id"); obj.put("window_id", windowId);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcCloseCustomWindow fromJson(JSONObject obj) {
        String windowId = ProtocolJson.requireString(obj, "window_id");
        return new V1StcCloseCustomWindow(windowId);
    }
    public static Builder builder(String windowId) { return new Builder(windowId); }
    public static final class Builder {
        private String windowId;
        private Builder(String windowId) {
            this.windowId = java.util.Objects.requireNonNull(windowId, "window_id");
        }

        public V1StcCloseCustomWindow build() { return new V1StcCloseCustomWindow(windowId); }
    }
}