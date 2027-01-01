package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1StcWelcome(@NonNull V1SharedContextMenuCollection contextMenus) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public V1StcWelcome {
        java.util.Objects.requireNonNull(contextMenus, "context_menus");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "welcome");
            java.util.Objects.requireNonNull(contextMenus, "context_menus"); obj.put("context_menus", contextMenus.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcWelcome fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "context_menus");
        if (obj.isNull("context_menus")) throw new ProtocolException("Unexpected null: context_menus");
        V1SharedContextMenuCollection contextMenus = V1SharedContextMenuCollection.fromJson(ProtocolJson.requireObject(obj, "context_menus"));
        return new V1StcWelcome(contextMenus);
    }
    public static Builder builder(@NonNull V1SharedContextMenuCollection contextMenus) { return new Builder(contextMenus); }
    public static final class Builder {
        private @NonNull V1SharedContextMenuCollection contextMenus;
        private Builder(@NonNull V1SharedContextMenuCollection contextMenus) {
            this.contextMenus = java.util.Objects.requireNonNull(contextMenus, "context_menus");
        }

        public V1StcWelcome build() { return new V1StcWelcome(contextMenus); }
    }
}