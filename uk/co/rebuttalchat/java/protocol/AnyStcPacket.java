package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public sealed interface AnyStcPacket permits uk.co.rebuttalchat.java.protocol.V0StcPacket, uk.co.rebuttalchat.java.protocol.V1StcPacket {
    JSONObject toJson();
    static AnyStcPacket parse(String rawJson) { try { return fromJson(new JSONObject(rawJson)); } catch (Exception e) { if (e instanceof ProtocolException pe) throw pe; throw new ProtocolException("Malformed JSON: " + e.getMessage()); } }
    static AnyStcPacket fromJson(JSONObject obj) {
        String type = ProtocolJson.requireString(obj, "type");
        return switch (type) {
            case "connect" -> uk.co.rebuttalchat.java.protocol.V0StcConnectPacket.fromJson(obj);
            case "login_challenge" -> uk.co.rebuttalchat.java.protocol.V0StcLoginChallenge.fromJson(obj);
            case "refresh_now" -> uk.co.rebuttalchat.java.protocol.V0StcRefreshNow.fromJson(obj);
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