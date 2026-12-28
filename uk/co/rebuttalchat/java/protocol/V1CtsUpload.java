package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.json.JSONObject;
public record V1CtsUpload(@NonNull String fileName, @NonNull String rawFile) implements uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    public V1CtsUpload {
        java.util.Objects.requireNonNull(fileName, "file_name");
        java.util.Objects.requireNonNull(rawFile, "raw_file");
    }
    public JSONObject toJson() {
        JSONObject obj = new JSONObject();
        try {
            obj.put("type", "upload");
            java.util.Objects.requireNonNull(fileName, "file_name"); obj.put("file_name", fileName);
            java.util.Objects.requireNonNull(rawFile, "raw_file"); obj.put("raw_file", rawFile);
        } catch (org.json.JSONException e) { throw new uk.co.rebuttalchat.java.protocol.ProtocolException(e.getMessage()); }
        return obj;
    }
    public static V1CtsUpload fromJson(JSONObject obj) {
        ProtocolJson.requireKey(obj, "file_name");
        if (obj.isNull("file_name")) throw new ProtocolException("Unexpected null: file_name");
        String fileName = ProtocolJson.requireString(obj, "file_name");
        ProtocolJson.requireKey(obj, "raw_file");
        if (obj.isNull("raw_file")) throw new ProtocolException("Unexpected null: raw_file");
        String rawFile = ProtocolJson.requireString(obj, "raw_file");
        return new V1CtsUpload(fileName, rawFile);
    }
    public static Builder builder(@NonNull String fileName, @NonNull String rawFile) { return new Builder(fileName, rawFile); }
    public static final class Builder {
        private @NonNull String fileName;
        private @NonNull String rawFile;
        private Builder(@NonNull String fileName, @NonNull String rawFile) {
            this.fileName = java.util.Objects.requireNonNull(fileName, "file_name");
            this.rawFile = java.util.Objects.requireNonNull(rawFile, "raw_file");
        }

        public V1CtsUpload build() { return new V1CtsUpload(fileName, rawFile); }
    }
}