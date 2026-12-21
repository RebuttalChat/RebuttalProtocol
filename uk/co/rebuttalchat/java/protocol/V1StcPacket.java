package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public sealed interface V1StcPacket extends uk.co.rebuttalchat.java.protocol.AnyStcPacket permits uk.co.rebuttalchat.java.protocol.V1StcWelcome, uk.co.rebuttalchat.java.protocol.V1StcLogin, uk.co.rebuttalchat.java.protocol.V1StcUpdateRooms, uk.co.rebuttalchat.java.protocol.V1StcUpdateUsers, uk.co.rebuttalchat.java.protocol.V1StcPeerDeviceState, uk.co.rebuttalchat.java.protocol.V1StcJoinRoom, uk.co.rebuttalchat.java.protocol.V1StcUpdateText, uk.co.rebuttalchat.java.protocol.V1StcLeaveRoom, uk.co.rebuttalchat.java.protocol.V1StcVoiceSessionStarted, uk.co.rebuttalchat.java.protocol.V1StcVoiceSessionEnded, uk.co.rebuttalchat.java.protocol.V1StcUpdatePerms, uk.co.rebuttalchat.java.protocol.V1StcUpdateGroups, uk.co.rebuttalchat.java.protocol.V1StcInvite, uk.co.rebuttalchat.java.protocol.V1StcSendMessage, uk.co.rebuttalchat.java.protocol.V1StcServerMute, uk.co.rebuttalchat.java.protocol.V1StcPresentCustomWindow, uk.co.rebuttalchat.java.protocol.V1StcCloseCustomWindow, uk.co.rebuttalchat.java.protocol.V1StcUpdateDevices, uk.co.rebuttalchat.java.protocol.V1StcTwoFactorSetupChallenge, uk.co.rebuttalchat.java.protocol.V1StcTwoFactorStatus, uk.co.rebuttalchat.java.protocol.V1StcUpdateUploads, uk.co.rebuttalchat.java.protocol.V1StcUpdateServer, uk.co.rebuttalchat.java.protocol.V1StcServerConfig, uk.co.rebuttalchat.java.protocol.V1StcDisconnect, uk.co.rebuttalchat.java.protocol.V1StcPeerVideo, uk.co.rebuttalchat.java.protocol.V1StcUploadReceipt, uk.co.rebuttalchat.java.protocol.V1StcMessageReceipt, uk.co.rebuttalchat.java.protocol.V1StcMessageReacts, uk.co.rebuttalchat.java.protocol.V1StcSeen, uk.co.rebuttalchat.java.protocol.V1StcWarning, uk.co.rebuttalchat.java.protocol.V1StcPrivateRoomReceipt, uk.co.rebuttalchat.java.protocol.V1StcPrivateRoomOverview {
    JSONObject toJson();
    static V1StcPacket parse(String rawJson) { try { return fromJson(new JSONObject(rawJson)); } catch (Exception e) { if (e instanceof ProtocolException pe) throw pe; throw new ProtocolException("Malformed JSON: " + e.getMessage()); } }
    static V1StcPacket fromJson(JSONObject obj) {
        String type = ProtocolJson.requireString(obj, "type");
        return switch (type) {
            case "welcome" -> uk.co.rebuttalchat.java.protocol.V1StcWelcome.fromJson(obj);
            case "login" -> uk.co.rebuttalchat.java.protocol.V1StcLogin.fromJson(obj);
            case "update_rooms" -> uk.co.rebuttalchat.java.protocol.V1StcUpdateRooms.fromJson(obj);
            case "update_users" -> uk.co.rebuttalchat.java.protocol.V1StcUpdateUsers.fromJson(obj);
            case "peer_device_state" -> uk.co.rebuttalchat.java.protocol.V1StcPeerDeviceState.fromJson(obj);
            case "join_room" -> uk.co.rebuttalchat.java.protocol.V1StcJoinRoom.fromJson(obj);
            case "update_text" -> uk.co.rebuttalchat.java.protocol.V1StcUpdateText.fromJson(obj);
            case "leave_room" -> uk.co.rebuttalchat.java.protocol.V1StcLeaveRoom.fromJson(obj);
            case "voice_session_started" -> uk.co.rebuttalchat.java.protocol.V1StcVoiceSessionStarted.fromJson(obj);
            case "voice_session_ended" -> uk.co.rebuttalchat.java.protocol.V1StcVoiceSessionEnded.fromJson(obj);
            case "update_perms" -> uk.co.rebuttalchat.java.protocol.V1StcUpdatePerms.fromJson(obj);
            case "update_groups" -> uk.co.rebuttalchat.java.protocol.V1StcUpdateGroups.fromJson(obj);
            case "invite" -> uk.co.rebuttalchat.java.protocol.V1StcInvite.fromJson(obj);
            case "send_message" -> uk.co.rebuttalchat.java.protocol.V1StcSendMessage.fromJson(obj);
            case "server_mute" -> uk.co.rebuttalchat.java.protocol.V1StcServerMute.fromJson(obj);
            case "present_custom_window" -> uk.co.rebuttalchat.java.protocol.V1StcPresentCustomWindow.fromJson(obj);
            case "close_custom_window" -> uk.co.rebuttalchat.java.protocol.V1StcCloseCustomWindow.fromJson(obj);
            case "update_devices" -> uk.co.rebuttalchat.java.protocol.V1StcUpdateDevices.fromJson(obj);
            case "two_factor_setup_challenge" -> uk.co.rebuttalchat.java.protocol.V1StcTwoFactorSetupChallenge.fromJson(obj);
            case "two_factor_status" -> uk.co.rebuttalchat.java.protocol.V1StcTwoFactorStatus.fromJson(obj);
            case "update_uploads" -> uk.co.rebuttalchat.java.protocol.V1StcUpdateUploads.fromJson(obj);
            case "update_server" -> uk.co.rebuttalchat.java.protocol.V1StcUpdateServer.fromJson(obj);
            case "server_config" -> uk.co.rebuttalchat.java.protocol.V1StcServerConfig.fromJson(obj);
            case "disconnect" -> uk.co.rebuttalchat.java.protocol.V1StcDisconnect.fromJson(obj);
            case "peer_video" -> uk.co.rebuttalchat.java.protocol.V1StcPeerVideo.fromJson(obj);
            case "upload_receipt" -> uk.co.rebuttalchat.java.protocol.V1StcUploadReceipt.fromJson(obj);
            case "message_receipt" -> uk.co.rebuttalchat.java.protocol.V1StcMessageReceipt.fromJson(obj);
            case "message_react" -> uk.co.rebuttalchat.java.protocol.V1StcMessageReacts.fromJson(obj);
            case "update_seen" -> uk.co.rebuttalchat.java.protocol.V1StcSeen.fromJson(obj);
            case "warning" -> uk.co.rebuttalchat.java.protocol.V1StcWarning.fromJson(obj);
            case "private_room_receipt" -> uk.co.rebuttalchat.java.protocol.V1StcPrivateRoomReceipt.fromJson(obj);
            case "private_room_overview" -> uk.co.rebuttalchat.java.protocol.V1StcPrivateRoomOverview.fromJson(obj);
            default -> throw new ProtocolException("Unknown packet type: " + type);
        };
    }
}