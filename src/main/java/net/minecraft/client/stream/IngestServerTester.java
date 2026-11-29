package net.minecraft.client.stream;

import com.google.common.collect.Lists;
import java.util.List;
import tv.twitch.AuthToken;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.ArchivingState;
import tv.twitch.broadcast.AudioParams;
import tv.twitch.broadcast.ChannelInfo;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfoList;
import tv.twitch.broadcast.IStatCallbacks;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.PixelFormat;
import tv.twitch.broadcast.RTMPState;
import tv.twitch.broadcast.StartFlags;
import tv.twitch.broadcast.StatType;
import tv.twitch.broadcast.Stream;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.UserInfo;
import tv.twitch.broadcast.VideoParams;

public class IngestServerTester
{
    protected IngestServerTester.IngestTestListener ingestTestListener = null;
    protected Stream stream = null;
    protected IngestList ingestList = null;
    protected IngestServerTester.IngestTestState ingestTestState = IngestServerTester.IngestTestState.Uninitalized;
    protected long longTimestamp = 8000L;
    protected long longTimestamp2 = 2000L;
    protected long longTimestamp3 = 0L;
    protected RTMPState rtmpState = RTMPState.Invalid;
    protected VideoParams videoParams = null;
    protected AudioParams audioParameters = null;
    protected long longTimestamp4 = 0L;
    protected List<FrameBuffer> itemList = null;
    protected boolean enabledFlag = false;
    protected IStreamCallbacks iStreamCallbacks = null;
    protected IStatCallbacks iStatCallbacks = null;
    protected IngestServer ingestServer = null;
    protected boolean enabledFlag2 = false;
    protected boolean enabledFlag3 = false;
    protected int intValue = -1;
    protected int intValue2 = 0;
    protected long longTimestamp5 = 0L;
    protected float floatValue = 0.0F;
    protected float floatValue2 = 0.0F;
    protected boolean enabledFlag4 = false;
    protected boolean enabledFlag5 = false;
    protected boolean enabledFlag6 = false;
    protected IStreamCallbacks iStreamCallbacks2 = new IStreamCallbacks()
    {
        public void requestAuthTokenCallback(ErrorCode p_requestAuthTokenCallback_1_, AuthToken p_requestAuthTokenCallback_2_)
        {
        }
        public void loginCallback(ErrorCode p_loginCallback_1_, ChannelInfo p_loginCallback_2_)
        {
        }
        public void getIngestServersCallback(ErrorCode p_getIngestServersCallback_1_, IngestList p_getIngestServersCallback_2_)
        {
        }
        public void getUserInfoCallback(ErrorCode p_getUserInfoCallback_1_, UserInfo p_getUserInfoCallback_2_)
        {
        }
        public void getStreamInfoCallback(ErrorCode p_getStreamInfoCallback_1_, StreamInfo p_getStreamInfoCallback_2_)
        {
        }
        public void getArchivingStateCallback(ErrorCode p_getArchivingStateCallback_1_, ArchivingState p_getArchivingStateCallback_2_)
        {
        }
        public void runCommercialCallback(ErrorCode p_runCommercialCallback_1_)
        {
        }
        public void setStreamInfoCallback(ErrorCode p_setStreamInfoCallback_1_)
        {
        }
        public void getGameNameListCallback(ErrorCode p_getGameNameListCallback_1_, GameInfoList p_getGameNameListCallback_2_)
        {
        }
        public void bufferUnlockCallback(long p_bufferUnlockCallback_1_)
        {
        }
        public void startCallback(ErrorCode p_startCallback_1_)
        {
            IngestServerTester.this.enabledFlag5 = false;

            if (ErrorCode.succeeded(p_startCallback_1_))
            {
                IngestServerTester.this.enabledFlag4 = true;
                IngestServerTester.this.longTimestamp4 = System.currentTimeMillis();
                IngestServerTester.this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.ConnectingToServer);
            }
            else
            {
                IngestServerTester.this.enabledFlag = false;
                IngestServerTester.this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.DoneTestingServer);
            }
        }
        public void stopCallback(ErrorCode p_stopCallback_1_)
        {
            if (ErrorCode.failed(p_stopCallback_1_))
            {
                System.out.println("IngestTester.stopCallback failed to stop - " + IngestServerTester.this.ingestServer.serverName + ": " + p_stopCallback_1_.toString());
            }

            IngestServerTester.this.enabledFlag6 = false;
            IngestServerTester.this.enabledFlag4 = false;
            IngestServerTester.this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.DoneTestingServer);
            IngestServerTester.this.ingestServer = null;

            if (IngestServerTester.this.enabledFlag2)
            {
                IngestServerTester.this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.Cancelling);
            }
        }
        public void sendActionMetaDataCallback(ErrorCode p_sendActionMetaDataCallback_1_)
        {
        }
        public void sendStartSpanMetaDataCallback(ErrorCode p_sendStartSpanMetaDataCallback_1_)
        {
        }
        public void sendEndSpanMetaDataCallback(ErrorCode p_sendEndSpanMetaDataCallback_1_)
        {
        }
    };
    protected IStatCallbacks iStatCallbacks2 = new IStatCallbacks()
    {
        public void statCallback(StatType p_statCallback_1_, long p_statCallback_2_)
        {
            switch (p_statCallback_1_)
            {
                case TTV_ST_RTMPSTATE:
                    IngestServerTester.this.rtmpState = RTMPState.lookupValue((int)p_statCallback_2_);
                    break;

                case TTV_ST_RTMPDATASENT:
                    IngestServerTester.this.longTimestamp3 = p_statCallback_2_;
            }
        }
    };

    public void applyIngestServerTesterIngestTestListener(IngestServerTester.IngestTestListener ingestTestListener)
    {
        this.ingestTestListener = ingestTestListener;
    }

    public IngestServer getIngestServer()
    {
        return this.ingestServer;
    }

    public int getIntValue()
    {
        return this.intValue;
    }

    public boolean checkState()
    {
        return this.ingestTestState == IngestServerTester.IngestTestState.Finished || this.ingestTestState == IngestServerTester.IngestTestState.Cancelled || this.ingestTestState == IngestServerTester.IngestTestState.Failed;
    }

    public float getFloatValue2()
    {
        return this.floatValue2;
    }

    public IngestServerTester(Stream stream, IngestList ingestList)
    {
        this.stream = stream;
        this.ingestList = ingestList;
    }

    public void handleAction()
    {
        if (this.ingestTestState == IngestServerTester.IngestTestState.Uninitalized)
        {
            this.intValue = 0;
            this.enabledFlag2 = false;
            this.enabledFlag3 = false;
            this.enabledFlag4 = false;
            this.enabledFlag5 = false;
            this.enabledFlag6 = false;
            this.iStatCallbacks = this.stream.getStatCallbacks();
            this.stream.setStatCallbacks(this.iStatCallbacks2);
            this.iStreamCallbacks = this.stream.getStreamCallbacks();
            this.stream.setStreamCallbacks(this.iStreamCallbacks2);
            this.videoParams = new VideoParams();
            this.videoParams.targetFps = 60;
            this.videoParams.maxKbps = 3500;
            this.videoParams.outputWidth = 1280;
            this.videoParams.outputHeight = 720;
            this.videoParams.pixelFormat = PixelFormat.TTV_PF_BGRA;
            this.videoParams.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
            this.videoParams.disableAdaptiveBitrate = true;
            this.videoParams.verticalFlip = false;
            this.stream.getDefaultParams(this.videoParams);
            this.audioParameters = new AudioParams();
            this.audioParameters.audioEnabled = false;
            this.audioParameters.enableMicCapture = false;
            this.audioParameters.enablePlaybackCapture = false;
            this.audioParameters.enablePassthroughAudio = false;
            this.itemList = Lists.<FrameBuffer>newArrayList();
            int i = 3;

            for (int j = 0; j < i; ++j)
            {
                FrameBuffer framebuffer = this.stream.allocateFrameBuffer(this.videoParams.outputWidth * this.videoParams.outputHeight * 4);

                if (!framebuffer.getIsValid())
                {
                    this.handleAction5();
                    this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.Failed);
                    return;
                }

                this.itemList.add(framebuffer);
                this.stream.randomizeFrameBuffer(framebuffer);
            }

            this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.Starting);
            this.longTimestamp4 = System.currentTimeMillis();
        }
    }

    @SuppressWarnings("incomplete-switch")
    public void handleAction2()
    {
        if (!this.checkState() && this.ingestTestState != IngestServerTester.IngestTestState.Uninitalized)
        {
            if (!this.enabledFlag5 && !this.enabledFlag6)
            {
                switch (this.ingestTestState)
                {
                    case Starting:
                    case DoneTestingServer:
                        if (this.ingestServer != null)
                        {
                            if (this.enabledFlag3 || !this.enabledFlag)
                            {
                                this.ingestServer.bitrateKbps = 0.0F;
                            }

                            this.applyIngestServer(this.ingestServer);
                        }
                        else
                        {
                            this.longTimestamp4 = 0L;
                            this.enabledFlag3 = false;
                            this.enabledFlag = true;

                            if (this.ingestTestState != IngestServerTester.IngestTestState.Starting)
                            {
                                ++this.intValue;
                            }

                            if (this.intValue < this.ingestList.getServers().length)
                            {
                                this.ingestServer = this.ingestList.getServers()[this.intValue];
                                this.checkIngestServer(this.ingestServer);
                            }
                            else
                            {
                                this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.Finished);
                            }
                        }

                        break;

                    case ConnectingToServer:
                    case TestingServer:
                        this.checkIngestServer2(this.ingestServer);
                        break;

                    case Cancelling:
                        this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.Cancelled);
                }

                this.handleAction4();

                if (this.ingestTestState == IngestServerTester.IngestTestState.Cancelled || this.ingestTestState == IngestServerTester.IngestTestState.Finished)
                {
                    this.handleAction5();
                }
            }
        }
    }

    public void handleAction3()
    {
        if (!this.checkState() && !this.enabledFlag2)
        {
            this.enabledFlag2 = true;

            if (this.ingestServer != null)
            {
                this.ingestServer.bitrateKbps = 0.0F;
            }
        }
    }

    protected boolean checkIngestServer(IngestServer ingestServer)
    {
        this.enabledFlag = true;
        this.longTimestamp3 = 0L;
        this.rtmpState = RTMPState.Idle;
        this.ingestServer = ingestServer;
        this.enabledFlag5 = true;
        this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.ConnectingToServer);
        ErrorCode errorcode = this.stream.start(this.videoParams, this.audioParameters, ingestServer, StartFlags.TTV_Start_BandwidthTest, true);

        if (ErrorCode.failed(errorcode))
        {
            this.enabledFlag5 = false;
            this.enabledFlag = false;
            this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.DoneTestingServer);
            return false;
        }
        else
        {
            this.longTimestamp5 = this.longTimestamp3;
            ingestServer.bitrateKbps = 0.0F;
            this.intValue2 = 0;
            return true;
        }
    }

    protected void applyIngestServer(IngestServer ingestServer)
    {
        if (this.enabledFlag5)
        {
            this.enabledFlag3 = true;
        }
        else if (this.enabledFlag4)
        {
            this.enabledFlag6 = true;
            ErrorCode errorcode = this.stream.stop(true);

            if (ErrorCode.failed(errorcode))
            {
                this.iStreamCallbacks2.stopCallback(ErrorCode.TTV_EC_SUCCESS);
                System.out.println("Stop failed: " + errorcode.toString());
            }

            this.stream.pollStats();
        }
        else
        {
            this.iStreamCallbacks2.stopCallback(ErrorCode.TTV_EC_SUCCESS);
        }
    }

    protected long fetchLong()
    {
        return System.currentTimeMillis() - this.longTimestamp4;
    }

    protected void handleAction4()
    {
        float f = (float)this.fetchLong();

        switch (this.ingestTestState)
        {
            case Starting:
            case ConnectingToServer:
            case Uninitalized:
            case Finished:
            case Cancelled:
            case Failed:
                this.floatValue2 = 0.0F;
                break;

            case DoneTestingServer:
                this.floatValue2 = 1.0F;
                break;

            case TestingServer:
            case Cancelling:
            default:
                this.floatValue2 = f / (float)this.longTimestamp;
        }

        switch (this.ingestTestState)
        {
            case Finished:
            case Cancelled:
            case Failed:
                this.floatValue = 1.0F;
                break;

            default:
                this.floatValue = (float)this.intValue / (float)this.ingestList.getServers().length;
                this.floatValue += this.floatValue2 / (float)this.ingestList.getServers().length;
        }
    }

    protected boolean checkIngestServer2(IngestServer ingestServer)
    {
        if (!this.enabledFlag3 && !this.enabledFlag2 && this.fetchLong() < this.longTimestamp)
        {
            if (!this.enabledFlag5 && !this.enabledFlag6)
            {
                ErrorCode errorcode = this.stream.submitVideoFrame((FrameBuffer)this.itemList.get(this.intValue2));

                if (ErrorCode.failed(errorcode))
                {
                    this.enabledFlag = false;
                    this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.DoneTestingServer);
                    return false;
                }
                else
                {
                    this.intValue2 = (this.intValue2 + 1) % this.itemList.size();
                    this.stream.pollStats();

                    if (this.rtmpState == RTMPState.SendVideo)
                    {
                        this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.TestingServer);
                        long i = this.fetchLong();

                        if (i > 0L && this.longTimestamp3 > this.longTimestamp5)
                        {
                            ingestServer.bitrateKbps = (float)(this.longTimestamp3 * 8L) / (float)this.fetchLong();
                            this.longTimestamp5 = this.longTimestamp3;
                        }
                    }

                    return true;
                }
            }
            else
            {
                return true;
            }
        }
        else
        {
            this.applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState.DoneTestingServer);
            return true;
        }
    }

    protected void handleAction5()
    {
        this.ingestServer = null;

        if (this.itemList != null)
        {
            for (int i = 0; i < this.itemList.size(); ++i)
            {
                ((FrameBuffer)this.itemList.get(i)).free();
            }

            this.itemList = null;
        }

        if (this.stream.getStatCallbacks() == this.iStatCallbacks2)
        {
            this.stream.setStatCallbacks(this.iStatCallbacks);
            this.iStatCallbacks = null;
        }

        if (this.stream.getStreamCallbacks() == this.iStreamCallbacks2)
        {
            this.stream.setStreamCallbacks(this.iStreamCallbacks);
            this.iStreamCallbacks = null;
        }
    }

    protected void applyIngestServerTesterIngestTestState(IngestServerTester.IngestTestState ingestTestState)
    {
        if (ingestTestState != this.ingestTestState)
        {
            this.ingestTestState = ingestTestState;

            if (this.ingestTestListener != null)
            {
                this.ingestTestListener.processIngestServerTester(this, ingestTestState);
            }
        }
    }

    public interface IngestTestListener
    {
        void processIngestServerTester(IngestServerTester ingestServerTester, IngestServerTester.IngestTestState ingestTestState);
    }

    public static enum IngestTestState
    {
        Uninitalized,
        Starting,
        ConnectingToServer,
        TestingServer,
        DoneTestingServer,
        Finished,
        Cancelling,
        Cancelled,
        Failed;
    }
}
