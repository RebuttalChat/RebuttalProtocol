package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1CtsUpload(String fileName, String rawFile, String reqId) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "upload");
            java.util.Objects.requireNonNull(fileName, "file_name"); obj.put("file_name", fileName);
            java.util.Objects.requireNonNull(rawFile, "raw_file"); obj.put("raw_file", rawFile);
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", reqId);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpload fromJson(JSONObject obj) {
        String fileName = ProtocolJson.requireString(obj, "file_name");
        String rawFile = ProtocolJson.requireString(obj, "raw_file");
        String reqId = ProtocolJson.requireString(obj, "req_id");
        return new V1CtsUpload(fileName, rawFile, reqId);
    }
    public static Builder builder(String fileName, String rawFile, String reqId) { return new Builder(fileName, rawFile, reqId); }
    public static final class Builder {
        private String fileName;
        private String rawFile;
        private String reqId;
        private Builder(String fileName, String rawFile, String reqId) {
            this.fileName = java.util.Objects.requireNonNull(fileName, "file_name");
            this.rawFile = java.util.Objects.requireNonNull(rawFile, "raw_file");
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }

        public V1CtsUpload build() { return new V1CtsUpload(fileName, rawFile, reqId); }
    }
}