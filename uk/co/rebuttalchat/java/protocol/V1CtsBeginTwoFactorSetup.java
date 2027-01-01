package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsBeginTwoFactorSetup() implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "begin_two_factor_setup");
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsBeginTwoFactorSetup fromJson(JSONObject obj) {
        return new V1CtsBeginTwoFactorSetup();
    }
    public static Builder builder() { return new Builder(); }
    public static final class Builder {

        private Builder() {

        }

        public V1CtsBeginTwoFactorSetup build() { return new V1CtsBeginTwoFactorSetup(); }
    }
}