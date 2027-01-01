package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V0StcRefreshNow() implements uk.co.rebuttalchat.java.protocol.V0StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "refresh_now");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V0StcRefreshNow fromJson(JSONObject obj) {
        return new V0StcRefreshNow();
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {

        private Builder() {

        }

        public V0StcRefreshNow build() { return new V0StcRefreshNow(); }
    }
}