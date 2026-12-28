package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsLeaveRoom() implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "leave_room");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsLeaveRoom fromJson(JSONObject obj) {
        return new V1CtsLeaveRoom();
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {

        private Builder() {

        }

        public V1CtsLeaveRoom build() { return new V1CtsLeaveRoom(); }
    }
}