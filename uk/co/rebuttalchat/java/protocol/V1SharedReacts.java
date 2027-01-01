package uk.co.rebuttalchat.java.protocol;
import org.jspecify.annotations.NonNull;
import org.json.JSONObject;
import java.util.*;
public record V1SharedReacts(Map<UserId, String> entries) {
    public JSONObject toJson() { return ProtocolJson.toJsonObject(entries, k -> k.toString(), val -> ProtocolJson.encodeAny(val)); }
    public static V1SharedReacts fromJson(JSONObject obj) {
        Map<UserId, String> map = new LinkedHashMap<>();
        Iterator<String> keys = obj.keys();
        while (keys.hasNext()) { String rawKey = keys.next(); map.put(UserId.of(ProtocolJson.parseUuid(rawKey)), ProtocolJson.requireString(obj, rawKey)); }
        return new V1SharedReacts(Collections.unmodifiableMap(map));
    }
}