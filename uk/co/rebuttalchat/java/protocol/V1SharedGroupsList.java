package uk.co.rebuttalchat.java.protocol;
import org.json.JSONObject;
import java.util.*;
public record V1SharedGroupsList(Map<String, java.util.List<String>> entries) {
    public JSONObject toJson() { return ProtocolJson.toJsonObject(entries, k -> k, val -> ProtocolJson.toJsonArray(val, item -> item)); }
    public static V1SharedGroupsList fromJson(JSONObject obj) {
        Map<String, java.util.List<String>> map = new LinkedHashMap<>();
        Iterator<String> keys = obj.keys();
        while (keys.hasNext()) { String rawKey = keys.next(); map.put((k -> k).apply(rawKey), ProtocolJson.requireList(obj, rawKey, (arr, i) -> ProtocolJson.requireArrayString(arr, i))); }
        return new V1SharedGroupsList(Collections.unmodifiableMap(map));
    }
}