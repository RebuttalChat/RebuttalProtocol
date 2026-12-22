package uk.co.rebuttalchat.java.protocol;
import org.json.JSONObject;
import java.util.*;
public record V1Reacts(Map<UserId, String> entries) {
    public JSONObject toJson() { return ProtocolJson.toJsonObject(entries, k -> k.toString(), val -> val); }
    public static V1Reacts fromJson(JSONObject obj) {
        Map<UserId, String> map = new LinkedHashMap<>();
        Iterator<String> keys = obj.keys();
        while (keys.hasNext()) { String rawKey = keys.next(); map.put((k -> UserId.of(ProtocolJson.parseUuid(k))).apply(rawKey), ProtocolJson.requireString(obj, rawKey)); }
        return new V1Reacts(Collections.unmodifiableMap(map));
    }
}