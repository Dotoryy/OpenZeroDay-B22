package net.minecraft.client.stream;

import tv.twitch.ErrorCode;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.chat.ChatUserInfo;

public class NullStream implements IStream
{
    private final Throwable throwable;

    public NullStream(Throwable throwable)
    {
        this.throwable = throwable;
    }

    public void shutdownStream()
    {
    }

    public void handleAction4()
    {
    }

    public void handleAction7()
    {
    }

    public boolean checkState()
    {
        return false;
    }

    public boolean isReadyToBroadcast()
    {
        return false;
    }

    public boolean isBroadcasting()
    {
        return false;
    }

    public void processMetadata(Metadata metadata, long timestampMs)
    {
    }

    public void processMetadata2(Metadata metadata, long timestampMs, long timestampMs2)
    {
    }

    public boolean isPaused()
    {
        return false;
    }

    public void requestCommercial()
    {
    }

    public void pause()
    {
    }

    public void unpause()
    {
    }

    public void updateStreamVolume()
    {
    }

    public void handleAction8()
    {
    }

    public void stopBroadcasting()
    {
    }

    public IngestServer[] fetchIngestServerArray()
    {
        return new IngestServer[0];
    }

    public void handleAction9()
    {
    }

    public IngestServerTester fetchIngestServerTester()
    {
        return null;
    }

    public boolean checkState2()
    {
        return false;
    }

    public int fetchInt()
    {
        return 0;
    }

    public boolean checkState3()
    {
        return false;
    }

    public String fetchString()
    {
        return null;
    }

    public ChatUserInfo computeChatUserInfoFromString(String str)
    {
        return null;
    }

    public void applyString(String str)
    {
    }

    public boolean checkState4()
    {
        return false;
    }

    public ErrorCode fetchErrorCode()
    {
        return null;
    }

    public boolean checkState5()
    {
        return false;
    }

    public void muteMicrophone(boolean enabled)
    {
    }

    public boolean checkState6()
    {
        return false;
    }

    public IStream.AuthFailureReason fetchIStreamAuthFailureReason()
    {
        return IStream.AuthFailureReason.ERROR;
    }

    public Throwable getThrowable()
    {
        return this.throwable;
    }
}
