package uk.co.rebuttalchat.java.protocol;
import uk.co.rebuttalchat.java.protocol.ProtocolException;
import uk.co.rebuttalchat.java.protocol.ProtocolJson;
import org.json.JSONObject;
public sealed interface AnyCtsPacket permits uk.co.rebuttalchat.java.protocol.V0CtsPacket, uk.co.rebuttalchat.java.protocol.V1CtsPacket {
    JSONObject toJson();
    static AnyCtsPacket parse(String rawJson) { try { return fromJson(new JSONObject(rawJson)); } catch (Exception e) { if (e instanceof ProtocolException pe) throw pe; throw new ProtocolException("Malformed JSON: " + e.getMessage()); } }
    static AnyCtsPacket fromJson(JSONObject obj) {
        String type = ProtocolJson.requireString(obj, "type");
        return switch (type) {
            case "login" -> uk.co.rebuttalchat.java.protocol.V0CtsLogin.fromJson(obj);
            case "signup" -> uk.co.rebuttalchat.java.protocol.V0CtsSignup.fromJson(obj);
            case "login_two_factor" -> uk.co.rebuttalchat.java.protocol.V0CtsLoginTwoFactor.fromJson(obj);
            case "invite" -> uk.co.rebuttalchat.java.protocol.V1CtsInvite.fromJson(obj);
            case "get_messages" -> uk.co.rebuttalchat.java.protocol.V1CtsGetMessages.fromJson(obj);
            case "message" -> uk.co.rebuttalchat.java.protocol.V1CtsMessage.fromJson(obj);
            case "message_react" -> uk.co.rebuttalchat.java.protocol.V1CtsMessageReact.fromJson(obj);
            case "seen" -> uk.co.rebuttalchat.java.protocol.V1CtsSeen.fromJson(obj);
            case "join_room" -> uk.co.rebuttalchat.java.protocol.V1CtsJoinRoom.fromJson(obj);
            case "leave_room" -> uk.co.rebuttalchat.java.protocol.V1CtsLeaveRoom.fromJson(obj);
            case "create_room" -> uk.co.rebuttalchat.java.protocol.V1CtsCreateRoom.fromJson(obj);
            case "update_room" -> uk.co.rebuttalchat.java.protocol.V1CtsUpdateRoom.fromJson(obj);
            case "update_user" -> uk.co.rebuttalchat.java.protocol.V1CtsUpdateUser.fromJson(obj);
            case "remove_room" -> uk.co.rebuttalchat.java.protocol.V1CtsRemoveRoom.fromJson(obj);
            case "remove_user" -> uk.co.rebuttalchat.java.protocol.V1CtsRemoveUser.fromJson(obj);
            case "update_message" -> uk.co.rebuttalchat.java.protocol.V1CtsUpdateMessage.fromJson(obj);
            case "remove_message" -> uk.co.rebuttalchat.java.protocol.V1CtsRemoveMessage.fromJson(obj);
            case "create_group" -> uk.co.rebuttalchat.java.protocol.V1CtsCreateGroup.fromJson(obj);
            case "update_group" -> uk.co.rebuttalchat.java.protocol.V1CtsUpdateGroup.fromJson(obj);
            case "remove_group" -> uk.co.rebuttalchat.java.protocol.V1CtsRemoveGroup.fromJson(obj);
            case "set_user_group" -> uk.co.rebuttalchat.java.protocol.V1CtsSetUserGroup.fromJson(obj);
            case "server_mute" -> uk.co.rebuttalchat.java.protocol.V1CtsServerMute.fromJson(obj);
            case "context_option" -> uk.co.rebuttalchat.java.protocol.V1CtsContextOption.fromJson(obj);
            case "window_input" -> uk.co.rebuttalchat.java.protocol.V1CtsWindowInput.fromJson(obj);
            case "list_uploads" -> uk.co.rebuttalchat.java.protocol.V1CtsListUploads.fromJson(obj);
            case "delete_upload" -> uk.co.rebuttalchat.java.protocol.V1CtsDeleteUpload.fromJson(obj);
            case "set_avatar" -> uk.co.rebuttalchat.java.protocol.V1CtsSetAvatar.fromJson(obj);
            case "set_server_name" -> uk.co.rebuttalchat.java.protocol.V1CtsSetServerName.fromJson(obj);
            case "begin_two_factor_setup" -> uk.co.rebuttalchat.java.protocol.V1CtsBeginTwoFactorSetup.fromJson(obj);
            case "confirm_two_factor_setup" -> uk.co.rebuttalchat.java.protocol.V1CtsConfirmTwoFactorSetup.fromJson(obj);
            case "set_gravatar_fallback" -> uk.co.rebuttalchat.java.protocol.V1CtsSetGravatarFallback.fromJson(obj);
            case "set_infinite_signup" -> uk.co.rebuttalchat.java.protocol.V1CtsSetInfiniteSignup.fromJson(obj);
            case "set_external_address" -> uk.co.rebuttalchat.java.protocol.V1CtsSetExternalAddress.fromJson(obj);
            case "set_plugin_enabled" -> uk.co.rebuttalchat.java.protocol.V1CtsSetPluginEnabled.fromJson(obj);
            case "set_storage" -> uk.co.rebuttalchat.java.protocol.V1CtsSetStorage.fromJson(obj);
            case "set_server_motd" -> uk.co.rebuttalchat.java.protocol.V1CtsSetServerMotd.fromJson(obj);
            case "disable_two_factor" -> uk.co.rebuttalchat.java.protocol.V1CtsDisableTwoFactor.fromJson(obj);
            case "revoke_device" -> uk.co.rebuttalchat.java.protocol.V1CtsRevokeDevice.fromJson(obj);
            case "set_server_image" -> uk.co.rebuttalchat.java.protocol.V1CtsSetServerImage.fromJson(obj);
            case "change_password" -> uk.co.rebuttalchat.java.protocol.V1CtsChangePassword.fromJson(obj);
            case "delete_account" -> uk.co.rebuttalchat.java.protocol.V1CtsDeleteAccount.fromJson(obj);
            case "peer_video" -> uk.co.rebuttalchat.java.protocol.V1CtsPeerVideo.fromJson(obj);
            case "peer_device_state" -> uk.co.rebuttalchat.java.protocol.V1CtsPeerDeviceState.fromJson(obj);
            case "create_private_room" -> uk.co.rebuttalchat.java.protocol.V1CtsCreatePrivateRoom.fromJson(obj);
            case "invite_private_room" -> uk.co.rebuttalchat.java.protocol.V1CtsInvitePrivateRoom.fromJson(obj);
            case "leave_private_room" -> uk.co.rebuttalchat.java.protocol.V1CtsLeavePrivateRoom.fromJson(obj);
            case "public_seen" -> uk.co.rebuttalchat.java.protocol.V1CtsPublicSeen.fromJson(obj);
            case "stage_raise" -> uk.co.rebuttalchat.java.protocol.V1CtsStageRaise.fromJson(obj);
            case "stage_speaker" -> uk.co.rebuttalchat.java.protocol.V1CtsStageSpeaker.fromJson(obj);
            default -> throw new ProtocolException("Unknown packet type: " + type);
        };
    }
}