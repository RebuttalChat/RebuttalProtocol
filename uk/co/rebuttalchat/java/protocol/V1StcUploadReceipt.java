package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public record V1StcUploadReceipt(String reqId, V1SharedUpload upload) implements uk.co.rebuttalchat.java.protocol.V1StcPacket {
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "upload_receipt");
            java.util.Objects.requireNonNull(reqId, "req_id"); obj.put("req_id", reqId);
            if (upload != null) obj.put("upload", upload.toJson());
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1StcUploadReceipt fromJson(JSONObject obj) {
        String reqId = ProtocolJson.requireString(obj, "req_id");
        V1SharedUpload upload = ProtocolJson.isAbsentOrNull(obj, "upload") ? null : V1SharedUpload.fromJson(ProtocolJson.requireObject(obj, "upload"));
        return new V1StcUploadReceipt(reqId, upload);
    }
    public static Builder builder(String reqId) { return new Builder(reqId); }
    public static final class Builder {
        private String reqId;
        private V1SharedUpload upload;
        private Builder(String reqId) {
            this.reqId = java.util.Objects.requireNonNull(reqId, "req_id");
        }
        public Builder upload(V1SharedUpload upload) { this.upload = upload; return this; }
        public V1StcUploadReceipt build() { return new V1StcUploadReceipt(reqId, upload); }
    }
}