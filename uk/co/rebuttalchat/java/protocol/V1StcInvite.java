package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcInvite(@NonNull String inviteCode) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcInvite {
        java.util.Objects.requireNonNull(inviteCode, "invite_code");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "invite");
            java.util.Objects.requireNonNull(inviteCode, "invite_code"); obj.put("invite_code", ProtocolJson.encodeAny(inviteCode));
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcInvite fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "invite_code");
        if (obj.isNull("invite_code")) throw new ProtocolException("Unexpected null: invite_code");
        String inviteCode = ProtocolJson.requireString(obj, "invite_code");
        return new V1StcInvite(inviteCode);
    }
    public static Builder builder(@NonNull String inviteCode) { return new Builder(inviteCode); }
    public static final class Builder {
        private @NonNull String inviteCode;
        private Builder(@NonNull String inviteCode) {
            this.inviteCode = java.util.Objects.requireNonNull(inviteCode, "invite_code");
        }

        public V1StcInvite build() { return new V1StcInvite(inviteCode); }
    }
}