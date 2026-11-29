package net.minecraft.client.stream;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ThreadSafeBoundList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import tv.twitch.AuthToken;
import tv.twitch.Core;
import tv.twitch.ErrorCode;
import tv.twitch.MessageLevel;
import tv.twitch.StandardCoreAPI;
import tv.twitch.broadcast.ArchivingState;
import tv.twitch.broadcast.AudioDeviceType;
import tv.twitch.broadcast.AudioParams;
import tv.twitch.broadcast.ChannelInfo;
import tv.twitch.broadcast.DesktopStreamAPI;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfo;
import tv.twitch.broadcast.GameInfoList;
import tv.twitch.broadcast.IStatCallbacks;
import tv.twitch.broadcast.IStreamCallbacks;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.PixelFormat;
import tv.twitch.broadcast.StartFlags;
import tv.twitch.broadcast.StatType;
import tv.twitch.broadcast.Stream;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.StreamInfoForSetting;
import tv.twitch.broadcast.UserInfo;
import tv.twitch.broadcast.VideoParams;

public class BroadcastController
{
    private static final Logger logger = LogManager.getLogger();
    protected final int intValue = 30;
    protected final int intValue2 = 3;
    private static final ThreadSafeBoundList<String> threadSafeBoundList = new ThreadSafeBoundList(String.class, 50);
    private String lastError = null;
    protected BroadcastController.BroadcastListener broadcastListener = null;
    protected String textValue = "";
    protected String textValue2 = "";
    protected String textValue3 = "";
    protected boolean enabledFlag = true;
    protected Core streamCore = null;
    protected Stream theStream = null;
    protected List<FrameBuffer> itemList = Lists.<FrameBuffer>newArrayList();
    protected List<FrameBuffer> itemList2 = Lists.<FrameBuffer>newArrayList();
    protected boolean enabledFlag2 = false;
    protected boolean enabledFlag3 = false;
    protected boolean enabledFlag4 = false;
    protected BroadcastController.BroadcastState broadcastState = BroadcastController.BroadcastState.Uninitialized;
    protected String textValue4 = null;
    protected VideoParams videoParamaters = null;
    protected AudioParams audioParamaters = null;
    protected IngestList ingestList = new IngestList(new IngestServer[0]);
    protected IngestServer ingestServ = null;
    protected AuthToken authenticationToken = new AuthToken();
    protected ChannelInfo channelInfo = new ChannelInfo();
    protected UserInfo userInfo = new UserInfo();
    protected StreamInfo streamInfo = new StreamInfo();
    protected ArchivingState archivingState = new ArchivingState();
    protected long longTimestamp = 0L;
    protected IngestServerTester ingestServTester = null;
    private ErrorCode errorCode;
    protected IStreamCallbacks streamCallback = new IStreamCallbacks()
    {
        public void requestAuthTokenCallback(ErrorCode p_requestAuthTokenCallback_1_, AuthToken p_requestAuthTokenCallback_2_)
        {
            if (ErrorCode.succeeded(p_requestAuthTokenCallback_1_))
            {
                BroadcastController.this.authenticationToken = p_requestAuthTokenCallback_2_;
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Authenticated);
            }
            else
            {
                BroadcastController.this.authenticationToken.data = "";
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Initialized);
                String s = ErrorCode.getString(p_requestAuthTokenCallback_1_);
                BroadcastController.this.logError(String.format("RequestAuthTokenDoneCallback got failure: %s", new Object[] {s}));
            }

            try
            {
                if (BroadcastController.this.broadcastListener != null)
                {
                    BroadcastController.this.broadcastListener.processErrorCode(p_requestAuthTokenCallback_1_, p_requestAuthTokenCallback_2_);
                }
            }
            catch (Exception exception)
            {
                BroadcastController.this.logError(exception.toString());
            }
        }
        public void loginCallback(ErrorCode p_loginCallback_1_, ChannelInfo p_loginCallback_2_)
        {
            if (ErrorCode.succeeded(p_loginCallback_1_))
            {
                BroadcastController.this.channelInfo = p_loginCallback_2_;
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.LoggedIn);
                BroadcastController.this.enabledFlag3 = true;
            }
            else
            {
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Initialized);
                BroadcastController.this.enabledFlag3 = false;
                String s = ErrorCode.getString(p_loginCallback_1_);
                BroadcastController.this.logError(String.format("LoginCallback got failure: %s", new Object[] {s}));
            }

            try
            {
                if (BroadcastController.this.broadcastListener != null)
                {
                    BroadcastController.this.broadcastListener.applyErrorCode(p_loginCallback_1_);
                }
            }
            catch (Exception exception)
            {
                BroadcastController.this.logError(exception.toString());
            }
        }
        public void getIngestServersCallback(ErrorCode p_getIngestServersCallback_1_, IngestList p_getIngestServersCallback_2_)
        {
            if (ErrorCode.succeeded(p_getIngestServersCallback_1_))
            {
                BroadcastController.this.ingestList = p_getIngestServersCallback_2_;
                BroadcastController.this.ingestServ = BroadcastController.this.ingestList.getDefaultServer();
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.ReceivedIngestServers);

                try
                {
                    if (BroadcastController.this.broadcastListener != null)
                    {
                        BroadcastController.this.broadcastListener.applyIngestList(p_getIngestServersCallback_2_);
                    }
                }
                catch (Exception exception)
                {
                    BroadcastController.this.logError(exception.toString());
                }
            }
            else
            {
                String s = ErrorCode.getString(p_getIngestServersCallback_1_);
                BroadcastController.this.logError(String.format("IngestListCallback got failure: %s", new Object[] {s}));
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.LoggingIn);
            }
        }
        public void getUserInfoCallback(ErrorCode p_getUserInfoCallback_1_, UserInfo p_getUserInfoCallback_2_)
        {
            BroadcastController.this.userInfo = p_getUserInfoCallback_2_;

            if (ErrorCode.failed(p_getUserInfoCallback_1_))
            {
                String s = ErrorCode.getString(p_getUserInfoCallback_1_);
                BroadcastController.this.logError(String.format("UserInfoDoneCallback got failure: %s", new Object[] {s}));
            }
        }
        public void getStreamInfoCallback(ErrorCode p_getStreamInfoCallback_1_, StreamInfo p_getStreamInfoCallback_2_)
        {
            if (ErrorCode.succeeded(p_getStreamInfoCallback_1_))
            {
                BroadcastController.this.streamInfo = p_getStreamInfoCallback_2_;

                try
                {
                    if (BroadcastController.this.broadcastListener != null)
                    {
                        BroadcastController.this.broadcastListener.applyStreamInfo(p_getStreamInfoCallback_2_);
                    }
                }
                catch (Exception exception)
                {
                    BroadcastController.this.logError(exception.toString());
                }
            }
            else
            {
                String s = ErrorCode.getString(p_getStreamInfoCallback_1_);
                BroadcastController.this.logWarning(String.format("StreamInfoDoneCallback got failure: %s", new Object[] {s}));
            }
        }
        public void getArchivingStateCallback(ErrorCode p_getArchivingStateCallback_1_, ArchivingState p_getArchivingStateCallback_2_)
        {
            BroadcastController.this.archivingState = p_getArchivingStateCallback_2_;

            if (ErrorCode.failed(p_getArchivingStateCallback_1_))
            {
                ;
            }
        }
        public void runCommercialCallback(ErrorCode p_runCommercialCallback_1_)
        {
            if (ErrorCode.failed(p_runCommercialCallback_1_))
            {
                String s = ErrorCode.getString(p_runCommercialCallback_1_);
                BroadcastController.this.logWarning(String.format("RunCommercialCallback got failure: %s", new Object[] {s}));
            }
        }
        public void setStreamInfoCallback(ErrorCode p_setStreamInfoCallback_1_)
        {
            if (ErrorCode.failed(p_setStreamInfoCallback_1_))
            {
                String s = ErrorCode.getString(p_setStreamInfoCallback_1_);
                BroadcastController.this.logWarning(String.format("SetStreamInfoCallback got failure: %s", new Object[] {s}));
            }
        }
        public void getGameNameListCallback(ErrorCode p_getGameNameListCallback_1_, GameInfoList p_getGameNameListCallback_2_)
        {
            if (ErrorCode.failed(p_getGameNameListCallback_1_))
            {
                String s = ErrorCode.getString(p_getGameNameListCallback_1_);
                BroadcastController.this.logError(String.format("GameNameListCallback got failure: %s", new Object[] {s}));
            }

            try
            {
                if (BroadcastController.this.broadcastListener != null)
                {
                    BroadcastController.this.broadcastListener.processErrorCode2(p_getGameNameListCallback_1_, p_getGameNameListCallback_2_ == null ? new GameInfo[0] : p_getGameNameListCallback_2_.list);
                }
            }
            catch (Exception exception)
            {
                BroadcastController.this.logError(exception.toString());
            }
        }
        public void bufferUnlockCallback(long p_bufferUnlockCallback_1_)
        {
            FrameBuffer framebuffer = FrameBuffer.lookupBuffer(p_bufferUnlockCallback_1_);
            BroadcastController.this.itemList2.add(framebuffer);
        }
        public void startCallback(ErrorCode p_startCallback_1_)
        {
            if (ErrorCode.succeeded(p_startCallback_1_))
            {
                try
                {
                    if (BroadcastController.this.broadcastListener != null)
                    {
                        BroadcastController.this.broadcastListener.handleAction2();
                    }
                }
                catch (Exception exception1)
                {
                    BroadcastController.this.logError(exception1.toString());
                }

                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Broadcasting);
            }
            else
            {
                BroadcastController.this.videoParamaters = null;
                BroadcastController.this.audioParamaters = null;
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.ReadyToBroadcast);

                try
                {
                    if (BroadcastController.this.broadcastListener != null)
                    {
                        BroadcastController.this.broadcastListener.applyErrorCode3(p_startCallback_1_);
                    }
                }
                catch (Exception exception)
                {
                    BroadcastController.this.logError(exception.toString());
                }

                String s = ErrorCode.getString(p_startCallback_1_);
                BroadcastController.this.logError(String.format("startCallback got failure: %s", new Object[] {s}));
            }
        }
        public void stopCallback(ErrorCode p_stopCallback_1_)
        {
            if (ErrorCode.succeeded(p_stopCallback_1_))
            {
                BroadcastController.this.videoParamaters = null;
                BroadcastController.this.audioParamaters = null;
                BroadcastController.this.handleAction6();

                try
                {
                    if (BroadcastController.this.broadcastListener != null)
                    {
                        BroadcastController.this.broadcastListener.handleAction3();
                    }
                }
                catch (Exception exception)
                {
                    BroadcastController.this.logError(exception.toString());
                }

                if (BroadcastController.this.enabledFlag3)
                {
                    BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.ReadyToBroadcast);
                }
                else
                {
                    BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Initialized);
                }
            }
            else
            {
                BroadcastController.this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.ReadyToBroadcast);
                String s = ErrorCode.getString(p_stopCallback_1_);
                BroadcastController.this.logError(String.format("stopCallback got failure: %s", new Object[] {s}));
            }
        }
        public void sendActionMetaDataCallback(ErrorCode p_sendActionMetaDataCallback_1_)
        {
            if (ErrorCode.failed(p_sendActionMetaDataCallback_1_))
            {
                String s = ErrorCode.getString(p_sendActionMetaDataCallback_1_);
                BroadcastController.this.logError(String.format("sendActionMetaDataCallback got failure: %s", new Object[] {s}));
            }
        }
        public void sendStartSpanMetaDataCallback(ErrorCode p_sendStartSpanMetaDataCallback_1_)
        {
            if (ErrorCode.failed(p_sendStartSpanMetaDataCallback_1_))
            {
                String s = ErrorCode.getString(p_sendStartSpanMetaDataCallback_1_);
                BroadcastController.this.logError(String.format("sendStartSpanMetaDataCallback got failure: %s", new Object[] {s}));
            }
        }
        public void sendEndSpanMetaDataCallback(ErrorCode p_sendEndSpanMetaDataCallback_1_)
        {
            if (ErrorCode.failed(p_sendEndSpanMetaDataCallback_1_))
            {
                String s = ErrorCode.getString(p_sendEndSpanMetaDataCallback_1_);
                BroadcastController.this.logError(String.format("sendEndSpanMetaDataCallback got failure: %s", new Object[] {s}));
            }
        }
    };
    protected IStatCallbacks iStatCallbacks = new IStatCallbacks()
    {
        public void statCallback(StatType p_statCallback_1_, long p_statCallback_2_)
        {
        }
    };

    public void setBroadcastListener(BroadcastController.BroadcastListener broadcastListenerIn)
    {
        this.broadcastListener = broadcastListenerIn;
    }

    public boolean isEnabledFlag2()
    {
        return this.enabledFlag2;
    }

    public void applyString(String textValue)
    {
        this.textValue = textValue;
    }

    public StreamInfo getStreamInfo()
    {
        return this.streamInfo;
    }

    public ChannelInfo getChannelInfo()
    {
        return this.channelInfo;
    }

    public boolean isBroadcasting()
    {
        return this.broadcastState == BroadcastController.BroadcastState.Broadcasting || this.broadcastState == BroadcastController.BroadcastState.Paused;
    }

    public boolean isReadyToBroadcast()
    {
        return this.broadcastState == BroadcastController.BroadcastState.ReadyToBroadcast;
    }

    public boolean isIngestTesting()
    {
        return this.broadcastState == BroadcastController.BroadcastState.IngestTesting;
    }

    public boolean isBroadcastPaused()
    {
        return this.broadcastState == BroadcastController.BroadcastState.Paused;
    }

    public boolean isEnabledFlag3()
    {
        return this.enabledFlag3;
    }

    public IngestServer getIngestServer()
    {
        return this.ingestServ;
    }

    public void setIngestServer(IngestServer ingestServerSet)
    {
        this.ingestServ = ingestServerSet;
    }

    public IngestList getIngestList()
    {
        return this.ingestList;
    }

    public void setRecordingDeviceVolume(float volume)
    {
        this.theStream.setVolume(AudioDeviceType.TTV_RECORDER_DEVICE, volume);
    }

    public void setPlaybackDeviceVolume(float volume)
    {
        this.theStream.setVolume(AudioDeviceType.TTV_PLAYBACK_DEVICE, volume);
    }

    public IngestServerTester isReady()
    {
        return this.ingestServTester;
    }

    public long getStreamTime()
    {
        return this.theStream.getStreamTime();
    }

    protected boolean checkState()
    {
        return true;
    }

    public ErrorCode getErrorCode()
    {
        return this.errorCode;
    }

    public BroadcastController()
    {
        this.streamCore = Core.getInstance();

        if (Core.getInstance() == null)
        {
            this.streamCore = new Core(new StandardCoreAPI());
        }

        this.theStream = new Stream(new DesktopStreamAPI());
    }

    protected PixelFormat getPixelFormat()
    {
        return PixelFormat.TTV_PF_RGBA;
    }

    public boolean checkState2()
    {
        if (this.enabledFlag2)
        {
            return false;
        }
        else
        {
            this.theStream.setStreamCallbacks(this.streamCallback);
            ErrorCode errorcode = this.streamCore.initialize(this.textValue, System.getProperty("java.library.path"));

            if (!this.checkErrorCode(errorcode))
            {
                this.theStream.setStreamCallbacks((IStreamCallbacks)null);
                this.errorCode = errorcode;
                return false;
            }
            else
            {
                errorcode = this.streamCore.setTraceLevel(MessageLevel.TTV_ML_ERROR);

                if (!this.checkErrorCode(errorcode))
                {
                    this.theStream.setStreamCallbacks((IStreamCallbacks)null);
                    this.streamCore.shutdown();
                    this.errorCode = errorcode;
                    return false;
                }
                else if (ErrorCode.succeeded(errorcode))
                {
                    this.enabledFlag2 = true;
                    this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Initialized);
                    return true;
                }
                else
                {
                    this.errorCode = errorcode;
                    this.streamCore.shutdown();
                    return false;
                }
            }
        }
    }

    public boolean checkState3()
    {
        if (!this.enabledFlag2)
        {
            return true;
        }
        else if (this.isIngestTesting())
        {
            return false;
        }
        else
        {
            this.enabledFlag4 = true;
            this.checkState4();
            this.theStream.setStreamCallbacks((IStreamCallbacks)null);
            this.theStream.setStatCallbacks((IStatCallbacks)null);
            ErrorCode errorcode = this.streamCore.shutdown();
            this.checkErrorCode(errorcode);
            this.enabledFlag2 = false;
            this.enabledFlag4 = false;
            this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Uninitialized);
            return true;
        }
    }

    public void statCallback()
    {
        if (this.broadcastState != BroadcastController.BroadcastState.Uninitialized)
        {
            if (this.ingestServTester != null)
            {
                this.ingestServTester.handleAction3();
            }

            for (; this.ingestServTester != null; this.handleAction4())
            {
                try
                {
                    Thread.sleep(200L);
                }
                catch (Exception exception)
                {
                    this.logError(exception.toString());
                }
            }

            this.checkState3();
        }
    }

    public boolean checkString(String textValue4, AuthToken authenticationToken)
    {
        if (this.isIngestTesting())
        {
            return false;
        }
        else
        {
            this.checkState4();

            if (textValue4 != null && !textValue4.isEmpty())
            {
                if (authenticationToken != null && authenticationToken.data != null && !authenticationToken.data.isEmpty())
                {
                    this.textValue4 = textValue4;
                    this.authenticationToken = authenticationToken;

                    if (this.isEnabledFlag2())
                    {
                        this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Authenticated);
                    }

                    return true;
                }
                else
                {
                    this.logError("Auth token must be valid");
                    return false;
                }
            }
            else
            {
                this.logError("Username must be valid");
                return false;
            }
        }
    }

    public boolean checkState4()
    {
        if (this.isIngestTesting())
        {
            return false;
        }
        else
        {
            if (this.isBroadcasting())
            {
                this.theStream.stop(false);
            }

            this.textValue4 = "";
            this.authenticationToken = new AuthToken();

            if (!this.enabledFlag3)
            {
                return false;
            }
            else
            {
                this.enabledFlag3 = false;

                if (!this.enabledFlag4)
                {
                    try
                    {
                        if (this.broadcastListener != null)
                        {
                            this.broadcastListener.handleAction();
                        }
                    }
                    catch (Exception exception)
                    {
                        this.logError(exception.toString());
                    }
                }

                this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Initialized);
                return true;
            }
        }
    }

    public boolean checkString2(String textValue4, String str, String str2)
    {
        if (!this.enabledFlag3)
        {
            return false;
        }
        else
        {
            if (textValue4 == null || textValue4.equals(""))
            {
                textValue4 = this.textValue4;
            }

            if (str == null)
            {
                str = "";
            }

            if (str2 == null)
            {
                str2 = "";
            }

            StreamInfoForSetting streaminfoforsetting = new StreamInfoForSetting();
            streaminfoforsetting.streamTitle = str2;
            streaminfoforsetting.gameName = str;
            ErrorCode errorcode = this.theStream.setStreamInfo(this.authenticationToken, textValue4, streaminfoforsetting);
            this.checkErrorCode(errorcode);
            return ErrorCode.succeeded(errorcode);
        }
    }

    public boolean requestCommercial()
    {
        if (!this.isBroadcasting())
        {
            return false;
        }
        else
        {
            ErrorCode errorcode = this.theStream.runCommercial(this.authenticationToken);
            this.checkErrorCode(errorcode);
            return ErrorCode.succeeded(errorcode);
        }
    }

    public VideoParams computeVideoParamsFromInt(int maxKbps, int value, float amountF, float amountF2)
    {
        int[] aint = this.theStream.getMaxResolution(maxKbps, value, amountF, amountF2);
        VideoParams videoparams = new VideoParams();
        videoparams.maxKbps = maxKbps;
        videoparams.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
        videoparams.pixelFormat = this.getPixelFormat();
        videoparams.targetFps = value;
        videoparams.outputWidth = aint[0];
        videoparams.outputHeight = aint[1];
        videoparams.disableAdaptiveBitrate = false;
        videoparams.verticalFlip = false;
        return videoparams;
    }

    public boolean checkVideoParams(VideoParams videoParams)
    {
        if (videoParams != null && this.isReadyToBroadcast())
        {
            this.videoParamaters = videoParams.clone();
            this.audioParamaters = new AudioParams();
            this.audioParamaters.audioEnabled = this.enabledFlag && this.checkState();
            this.audioParamaters.enableMicCapture = this.audioParamaters.audioEnabled;
            this.audioParamaters.enablePlaybackCapture = this.audioParamaters.audioEnabled;
            this.audioParamaters.enablePassthroughAudio = false;

            if (!this.checkState7())
            {
                this.videoParamaters = null;
                this.audioParamaters = null;
                return false;
            }
            else
            {
                ErrorCode errorcode = this.theStream.start(videoParams, this.audioParamaters, this.ingestServ, StartFlags.None, true);

                if (ErrorCode.failed(errorcode))
                {
                    this.handleAction6();
                    String s = ErrorCode.getString(errorcode);
                    this.logError(String.format("Error while starting to broadcast: %s", new Object[] {s}));
                    this.videoParamaters = null;
                    this.audioParamaters = null;
                    return false;
                }
                else
                {
                    this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Starting);
                    return true;
                }
            }
        }
        else
        {
            return false;
        }
    }

    public boolean stopBroadcasting()
    {
        if (!this.isBroadcasting())
        {
            return false;
        }
        else
        {
            ErrorCode errorcode = this.theStream.stop(true);

            if (ErrorCode.failed(errorcode))
            {
                String s = ErrorCode.getString(errorcode);
                this.logError(String.format("Error while stopping the broadcast: %s", new Object[] {s}));
                return false;
            }
            else
            {
                this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Stopping);
                return ErrorCode.succeeded(errorcode);
            }
        }
    }

    public boolean checkState5()
    {
        if (!this.isBroadcasting())
        {
            return false;
        }
        else
        {
            ErrorCode errorcode = this.theStream.pauseVideo();

            if (ErrorCode.failed(errorcode))
            {
                this.stopBroadcasting();
                String s = ErrorCode.getString(errorcode);
                this.logError(String.format("Error pausing stream: %s\n", new Object[] {s}));
            }
            else
            {
                this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Paused);
            }

            return ErrorCode.succeeded(errorcode);
        }
    }

    public boolean checkState6()
    {
        if (!this.isBroadcastPaused())
        {
            return false;
        }
        else
        {
            this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Broadcasting);
            return true;
        }
    }

    public boolean checkString3(String str, long timestampMs, String str2, String str3)
    {
        ErrorCode errorcode = this.theStream.sendActionMetaData(this.authenticationToken, str, timestampMs, str2, str3);

        if (ErrorCode.failed(errorcode))
        {
            String s = ErrorCode.getString(errorcode);
            this.logError(String.format("Error while sending meta data: %s\n", new Object[] {s}));
            return false;
        }
        else
        {
            return true;
        }
    }

    public long computeLongFromString(String str, long timestampMs, String str2, String str3)
    {
        long i = this.theStream.sendStartSpanMetaData(this.authenticationToken, str, timestampMs, str2, str3);

        if (i == -1L)
        {
            this.logError(String.format("Error in SendStartSpanMetaData\n", new Object[0]));
        }

        return i;
    }

    public boolean checkString4(String str, long timestampMs, long timestampMs2, String str2, String str3)
    {
        if (timestampMs2 == -1L)
        {
            this.logError(String.format("Invalid sequence id: %d\n", new Object[] {Long.valueOf(timestampMs2)}));
            return false;
        }
        else
        {
            ErrorCode errorcode = this.theStream.sendEndSpanMetaData(this.authenticationToken, str, timestampMs, timestampMs2, str2, str3);

            if (ErrorCode.failed(errorcode))
            {
                String s = ErrorCode.getString(errorcode);
                this.logError(String.format("Error in SendStopSpanMetaData: %s\n", new Object[] {s}));
                return false;
            }
            else
            {
                return true;
            }
        }
    }

    protected void applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState broadcastState)
    {
        if (broadcastState != this.broadcastState)
        {
            this.broadcastState = broadcastState;

            try
            {
                if (this.broadcastListener != null)
                {
                    this.broadcastListener.applyBroadcastControllerBroadcastState(broadcastState);
                }
            }
            catch (Exception exception)
            {
                this.logError(exception.toString());
            }
        }
    }

    public void handleAction4()
    {
        if (this.theStream != null && this.enabledFlag2)
        {
            ErrorCode errorcode = this.theStream.pollTasks();
            this.checkErrorCode(errorcode);

            if (this.isIngestTesting())
            {
                this.ingestServTester.handleAction2();

                if (this.ingestServTester.checkState())
                {
                    this.ingestServTester = null;
                    this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.ReadyToBroadcast);
                }
            }

            switch (this.broadcastState)
            {
                case Authenticated:
                    this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.LoggingIn);
                    errorcode = this.theStream.login(this.authenticationToken);

                    if (ErrorCode.failed(errorcode))
                    {
                        String s3 = ErrorCode.getString(errorcode);
                        this.logError(String.format("Error in TTV_Login: %s\n", new Object[] {s3}));
                    }

                    break;

                case LoggedIn:
                    this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.FindingIngestServer);
                    errorcode = this.theStream.getIngestServers(this.authenticationToken);

                    if (ErrorCode.failed(errorcode))
                    {
                        this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.LoggedIn);
                        String s2 = ErrorCode.getString(errorcode);
                        this.logError(String.format("Error in TTV_GetIngestServers: %s\n", new Object[] {s2}));
                    }

                    break;

                case ReceivedIngestServers:
                    this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.ReadyToBroadcast);
                    errorcode = this.theStream.getUserInfo(this.authenticationToken);

                    if (ErrorCode.failed(errorcode))
                    {
                        String s = ErrorCode.getString(errorcode);
                        this.logError(String.format("Error in TTV_GetUserInfo: %s\n", new Object[] {s}));
                    }

                    this.handleAction5();
                    errorcode = this.theStream.getArchivingState(this.authenticationToken);

                    if (ErrorCode.failed(errorcode))
                    {
                        String s1 = ErrorCode.getString(errorcode);
                        this.logError(String.format("Error in TTV_GetArchivingState: %s\n", new Object[] {s1}));
                    }

                case Starting:
                case Stopping:
                case FindingIngestServer:
                case Authenticating:
                case Initialized:
                case Uninitialized:
                case IngestTesting:
                default:
                    break;

                case Paused:
                case Broadcasting:
                    this.handleAction5();
            }
        }
    }

    protected void handleAction5()
    {
        long i = System.nanoTime();
        long j = (i - this.longTimestamp) / 1000000000L;

        if (j >= 30L)
        {
            this.longTimestamp = i;
            ErrorCode errorcode = this.theStream.getStreamInfo(this.authenticationToken, this.textValue4);

            if (ErrorCode.failed(errorcode))
            {
                String s = ErrorCode.getString(errorcode);
                this.logError(String.format("Error in TTV_GetStreamInfo: %s", new Object[] {s}));
            }
        }
    }

    public IngestServerTester fetchIngestServerTester()
    {
        if (this.isReadyToBroadcast() && this.ingestList != null)
        {
            if (this.isIngestTesting())
            {
                return null;
            }
            else
            {
                this.ingestServTester = new IngestServerTester(this.theStream, this.ingestList);
                this.ingestServTester.handleAction();
                this.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.IngestTesting);
                return this.ingestServTester;
            }
        }
        else
        {
            return null;
        }
    }

    protected boolean checkState7()
    {
        for (int i = 0; i < 3; ++i)
        {
            FrameBuffer framebuffer = this.theStream.allocateFrameBuffer(this.videoParamaters.outputWidth * this.videoParamaters.outputHeight * 4);

            if (!framebuffer.getIsValid())
            {
                this.logError(String.format("Error while allocating frame buffer", new Object[0]));
                return false;
            }

            this.itemList.add(framebuffer);
            this.itemList2.add(framebuffer);
        }

        return true;
    }

    protected void handleAction6()
    {
        for (int i = 0; i < this.itemList.size(); ++i)
        {
            FrameBuffer framebuffer = (FrameBuffer)this.itemList.get(i);
            framebuffer.free();
        }

        this.itemList2.clear();
        this.itemList.clear();
    }

    public FrameBuffer fetchFrameBuffer()
    {
        if (this.itemList2.size() == 0)
        {
            this.logError(String.format("Out of free buffers, this should never happen", new Object[0]));
            return null;
        }
        else
        {
            FrameBuffer framebuffer = (FrameBuffer)this.itemList2.get(this.itemList2.size() - 1);
            this.itemList2.remove(this.itemList2.size() - 1);
            return framebuffer;
        }
    }

    public void captureFramebuffer(FrameBuffer frameBuffer)
    {
        try
        {
            this.theStream.captureFrameBuffer_ReadPixels(frameBuffer);
        }
        catch (Throwable throwable)
        {
            CrashReport crashreport = CrashReport.makeCrashReport(throwable, "Trying to submit a frame to Twitch");
            CrashReportCategory crashreportcategory = crashreport.makeCategory("Broadcast State");
            crashreportcategory.addCrashSection("Last reported errors", Arrays.toString(threadSafeBoundList.fetchObjectArray()));
            crashreportcategory.addCrashSection("Buffer", frameBuffer);
            crashreportcategory.addCrashSection("Free buffer count", Integer.valueOf(this.itemList2.size()));
            crashreportcategory.addCrashSection("Capture buffer count", Integer.valueOf(this.itemList.size()));
            throw new ReportedException(crashreport);
        }
    }

    public ErrorCode submitStreamFrame(FrameBuffer frame)
    {
        if (this.isBroadcastPaused())
        {
            this.checkState6();
        }
        else if (!this.isBroadcasting())
        {
            return ErrorCode.TTV_EC_STREAM_NOT_STARTED;
        }

        ErrorCode errorcode = this.theStream.submitVideoFrame(frame);

        if (errorcode != ErrorCode.TTV_EC_SUCCESS)
        {
            String s = ErrorCode.getString(errorcode);

            if (ErrorCode.succeeded(errorcode))
            {
                this.logWarning(String.format("Warning in SubmitTexturePointer: %s\n", new Object[] {s}));
            }
            else
            {
                this.logError(String.format("Error in SubmitTexturePointer: %s\n", new Object[] {s}));
                this.stopBroadcasting();
            }

            if (this.broadcastListener != null)
            {
                this.broadcastListener.applyErrorCode2(errorcode);
            }
        }

        return errorcode;
    }

    protected boolean checkErrorCode(ErrorCode errorCode)
    {
        if (ErrorCode.failed(errorCode))
        {
            this.logError(ErrorCode.getString(errorCode));
            return false;
        }
        else
        {
            return true;
        }
    }

    protected void logError(String error)
    {
        this.lastError = error;
        threadSafeBoundList.computeObjectFromObject("<Error> " + error);
        logger.error(TwitchStream.STREAM_MARKER, "[Broadcast controller] {}", new Object[] {error});
    }

    protected void logWarning(String warning)
    {
        threadSafeBoundList.computeObjectFromObject("<Warning> " + warning);
        logger.warn(TwitchStream.STREAM_MARKER, "[Broadcast controller] {}", new Object[] {warning});
    }

    public interface BroadcastListener
    {
        void processErrorCode(ErrorCode errorCode, AuthToken authToken);

        void applyErrorCode(ErrorCode errorCode);

        void processErrorCode2(ErrorCode errorCode, GameInfo[] gameInfoArray);

        void applyBroadcastControllerBroadcastState(BroadcastController.BroadcastState broadcastState);

        void handleAction();

        void applyStreamInfo(StreamInfo streamInfo);

        void applyIngestList(IngestList ingestList);

        void applyErrorCode2(ErrorCode errorCode);

        void handleAction2();

        void handleAction3();

        void applyErrorCode3(ErrorCode errorCode);
    }

    public static enum BroadcastState
    {
        Uninitialized,
        Initialized,
        Authenticating,
        Authenticated,
        LoggingIn,
        LoggedIn,
        FindingIngestServer,
        ReceivedIngestServers,
        ReadyToBroadcast,
        Starting,
        Broadcasting,
        Stopping,
        Paused,
        IngestTesting;
    }
}
