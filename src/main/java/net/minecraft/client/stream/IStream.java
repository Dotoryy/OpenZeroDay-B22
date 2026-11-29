package net.minecraft.client.stream;

import tv.twitch.ErrorCode;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.chat.ChatUserInfo;

public interface IStream
{
    void shutdownStream();

    void handleAction4();

    void handleAction7();

    boolean checkState();

    boolean isReadyToBroadcast();

    boolean isBroadcasting();

    void processMetadata(Metadata metadata, long timestampMs);

    void processMetadata2(Metadata metadata, long timestampMs, long timestampMs2);

    boolean isPaused();

    void requestCommercial();

    void pause();

    void unpause();

    void updateStreamVolume();

    void handleAction8();

    void stopBroadcasting();

    IngestServer[] fetchIngestServerArray();

    void handleAction9();

    IngestServerTester fetchIngestServerTester();

    boolean checkState2();

    int fetchInt();

    boolean checkState3();

    String fetchString();

    ChatUserInfo computeChatUserInfoFromString(String str);

    void applyString(String str);

    boolean checkState4();

    ErrorCode fetchErrorCode();

    boolean checkState5();

    void muteMicrophone(boolean enabled);

    boolean checkState6();

    IStream.AuthFailureReason fetchIStreamAuthFailureReason();

    public static enum AuthFailureReason
    {
        ERROR,
        INVALID_TOKEN;
    }
}
