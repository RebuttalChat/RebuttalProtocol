package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcCloseCustomWindow(@NonNull String windowId) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcCloseCustomWindow {
        java.util.Objects.requireNonNull(windowId, "window_id");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "close_custom_window");
            java.util.Objects.requireNonNull(windowId, "window_id"); obj.put("window_id", ProtocolJson.encodeAny(windowId));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcCloseCustomWindow fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "window_id");
        if (obj.isNull("window_id")) throw new ProtocolException("Unexpected null: window_id");
        String windowId = ProtocolJson.requireString(obj, "window_id");
        return new V1StcCloseCustomWindow(windowId);
    }
    public static Builder builder(@NonNull String windowId) { return new Builder(windowId); }
    public static final class Builder {
        private @NonNull String windowId;
        private Builder(@NonNull String windowId) {
            this.windowId = java.util.Objects.requireNonNull(windowId, "window_id");
        }

        public V1StcCloseCustomWindow build() { return new V1StcCloseCustomWindow(windowId); }
    }
}