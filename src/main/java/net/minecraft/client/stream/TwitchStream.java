package net.minecraft.client.stream;

import com.google.common.base.Strings;
import com.google.common.collect.Maps;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.properties.Property;
import java.io.IOException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.HttpUtil;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Util;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import org.lwjgl.opengl.GL11;
import tv.twitch.AuthToken;
import tv.twitch.ErrorCode;
import tv.twitch.broadcast.EncodingCpuUsage;
import tv.twitch.broadcast.FrameBuffer;
import tv.twitch.broadcast.GameInfo;
import tv.twitch.broadcast.IngestList;
import tv.twitch.broadcast.IngestServer;
import tv.twitch.broadcast.StreamInfo;
import tv.twitch.broadcast.VideoParams;
import tv.twitch.chat.ChatRawMessage;
import tv.twitch.chat.ChatTokenizedMessage;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.ChatUserMode;
import tv.twitch.chat.ChatUserSubscription;

public class TwitchStream implements BroadcastController.BroadcastListener, ChatController.ChatListener, IngestServerTester.IngestTestListener, IStream
{
    private static final Logger LOGGER = LogManager.getLogger();
    public static final Marker STREAM_MARKER = MarkerManager.getMarker("STREAM");
    private final BroadcastController broadcastController;
    private final ChatController chatController;
    private String textValue;
    private final Minecraft mc;
    private final IChatComponent twitchComponent = new ChatComponentText("Twitch");
    private final Map<String, ChatUserInfo> entryMap = Maps.<String, ChatUserInfo>newHashMap();
    private Framebuffer framebuffer;
    private boolean enabledFlag;
    private int targetFPS = 30;
    private long longTimestamp = 0L;
    private boolean enabledFlag2 = false;
    private boolean loggedIn;
    private boolean enabledFlag3;
    private boolean enabledFlag4;
    private IStream.AuthFailureReason authFailureReason = IStream.AuthFailureReason.ERROR;
    private static boolean libmfxsw32Field;

    public TwitchStream(Minecraft mcIn, final Property streamProperty)
    {
        this.mc = mcIn;
        this.broadcastController = new BroadcastController();
        this.chatController = new ChatController();
        this.broadcastController.setBroadcastListener(this);
        this.chatController.applyChatControllerChatListener(this);
        this.broadcastController.applyString("nmt37qblda36pvonovdkbopzfzw3wlq");
        this.chatController.applyString8("nmt37qblda36pvonovdkbopzfzw3wlq");
        this.twitchComponent.getChatStyle().setColor(EnumChatFormatting.DARK_PURPLE);

        if (streamProperty != null && !Strings.isNullOrEmpty(streamProperty.getValue()) && OpenGlHelper.framebufferSupported)
        {
            Thread thread = new Thread("Twitch authenticator")
            {
                public void run()
                {
                    try
                    {
                        URL url = new URL("https://api.twitch.tv/kraken?oauth_token=" + URLEncoder.encode(streamProperty.getValue(), "UTF-8"));
                        String s = HttpUtil.get(url);
                        JsonObject jsonobject = JsonUtils.getJsonObject((new JsonParser()).parse(s), "Response");
                        JsonObject jsonobject1 = JsonUtils.getJsonObject(jsonobject, "token");

                        if (JsonUtils.getBoolean(jsonobject1, "valid"))
                        {
                            String s1 = JsonUtils.getString(jsonobject1, "user_name");
                            TwitchStream.LOGGER.debug(TwitchStream.STREAM_MARKER, "Authenticated with twitch; username is {}", new Object[] {s1});
                            AuthToken authtoken = new AuthToken();
                            authtoken.data = streamProperty.getValue();
                            TwitchStream.this.broadcastController.checkString(s1, authtoken);
                            TwitchStream.this.chatController.applyString9(s1);
                            TwitchStream.this.chatController.applyAuthToken(authtoken);
                            Runtime.getRuntime().addShutdownHook(new Thread("Twitch shutdown hook")
                            {
                                public void run()
                                {
                                    TwitchStream.this.shutdownStream();
                                }
                            });
                            TwitchStream.this.broadcastController.checkState2();
                            TwitchStream.this.chatController.checkState2();
                        }
                        else
                        {
                            TwitchStream.this.authFailureReason = IStream.AuthFailureReason.INVALID_TOKEN;
                            TwitchStream.LOGGER.error(TwitchStream.STREAM_MARKER, "Given twitch access token is invalid");
                        }
                    }
                    catch (IOException ioexception)
                    {
                        TwitchStream.this.authFailureReason = IStream.AuthFailureReason.ERROR;
                        TwitchStream.LOGGER.error(TwitchStream.STREAM_MARKER, (String)"Could not authenticate with twitch", (Throwable)ioexception);
                    }
                }
            };
            thread.setDaemon(true);
            thread.start();
        }
    }

    public void shutdownStream()
    {
        LOGGER.debug(STREAM_MARKER, "Shutdown streaming");
        this.broadcastController.statCallback();
        this.chatController.handleAction7();
    }

    public void handleAction4()
    {
        int i = this.mc.gameSettings.streamChatEnabled;
        boolean flag = this.textValue != null && this.chatController.checkString2(this.textValue);
        boolean flag1 = this.chatController.getChatState() == ChatController.ChatState.Initialized && (this.textValue == null || this.chatController.computeChatControllerEnumChannelStateFromString(this.textValue) == ChatController.EnumChannelState.Disconnected);

        if (i == 2)
        {
            if (flag)
            {
                LOGGER.debug(STREAM_MARKER, "Disconnecting from twitch chat per user options");
                this.chatController.checkString5(this.textValue);
            }
        }
        else if (i == 1)
        {
            if (flag1 && this.broadcastController.isEnabledFlag3())
            {
                LOGGER.debug(STREAM_MARKER, "Connecting to twitch chat per user options");
                this.handleAction10();
            }
        }
        else if (i == 0)
        {
            if (flag && !this.isBroadcasting())
            {
                LOGGER.debug(STREAM_MARKER, "Disconnecting from twitch chat as user is no longer streaming");
                this.chatController.checkString5(this.textValue);
            }
            else if (flag1 && this.isBroadcasting())
            {
                LOGGER.debug(STREAM_MARKER, "Connecting to twitch chat as user is streaming");
                this.handleAction10();
            }
        }

        this.broadcastController.handleAction4();
        this.chatController.handleAction8();
    }

    protected void handleAction10()
    {
        ChatController.ChatState chatcontroller$chatstate = this.chatController.getChatState();
        String s = this.broadcastController.getChannelInfo().name;
        this.textValue = s;

        if (chatcontroller$chatstate != ChatController.ChatState.Initialized)
        {
            LOGGER.warn("Invalid twitch chat state {}", new Object[] {chatcontroller$chatstate});
        }
        else if (this.chatController.computeChatControllerEnumChannelStateFromString(this.textValue) == ChatController.EnumChannelState.Disconnected)
        {
            this.chatController.checkString3(s);
        }
        else
        {
            LOGGER.warn("Invalid twitch chat state {}", new Object[] {chatcontroller$chatstate});
        }
    }

    public void handleAction7()
    {
        if (this.broadcastController.isBroadcasting() && !this.broadcastController.isBroadcastPaused())
        {
            long i = System.nanoTime();
            long j = (long)(1000000000 / this.targetFPS);
            long k = i - this.longTimestamp;
            boolean flag = k >= j;

            if (flag)
            {
                FrameBuffer framebuffer = this.broadcastController.fetchFrameBuffer();
                Framebuffer framebuffer1 = this.mc.getFramebuffer();
                this.framebuffer.bindFramebuffer(true);
                GlStateManager.matrixMode(5889);
                GlStateManager.pushMatrix();
                GlStateManager.loadIdentity();
                GlStateManager.ortho(0.0D, (double)this.framebuffer.framebufferWidth, (double)this.framebuffer.framebufferHeight, 0.0D, 1000.0D, 3000.0D);
                GlStateManager.matrixMode(5888);
                GlStateManager.pushMatrix();
                GlStateManager.loadIdentity();
                GlStateManager.translate(0.0F, 0.0F, -2000.0F);
                GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
                GlStateManager.viewport(0, 0, this.framebuffer.framebufferWidth, this.framebuffer.framebufferHeight);
                GlStateManager.enableTexture2D();
                GlStateManager.disableAlpha();
                GlStateManager.disableBlend();
                float f = (float)this.framebuffer.framebufferWidth;
                float f1 = (float)this.framebuffer.framebufferHeight;
                float f2 = (float)framebuffer1.framebufferWidth / (float)framebuffer1.framebufferTextureWidth;
                float f3 = (float)framebuffer1.framebufferHeight / (float)framebuffer1.framebufferTextureHeight;
                framebuffer1.bindFramebufferTexture();
                GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, 9729.0F);
                GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, 9729.0F);
                Tessellator tessellator = Tessellator.getInstance();
                WorldRenderer worldrenderer = tessellator.getWorldRenderer();
                worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
                worldrenderer.pos(0.0D, (double)f1, 0.0D).tex(0.0D, (double)f3).endVertex();
                worldrenderer.pos((double)f, (double)f1, 0.0D).tex((double)f2, (double)f3).endVertex();
                worldrenderer.pos((double)f, 0.0D, 0.0D).tex((double)f2, 0.0D).endVertex();
                worldrenderer.pos(0.0D, 0.0D, 0.0D).tex(0.0D, 0.0D).endVertex();
                tessellator.draw();
                framebuffer1.unbindFramebufferTexture();
                GlStateManager.popMatrix();
                GlStateManager.matrixMode(5889);
                GlStateManager.popMatrix();
                GlStateManager.matrixMode(5888);
                this.broadcastController.captureFramebuffer(framebuffer);
                this.framebuffer.unbindFramebuffer();
                this.broadcastController.submitStreamFrame(framebuffer);
                this.longTimestamp = i;
            }
        }
    }

    public boolean checkState()
    {
        return this.broadcastController.isEnabledFlag3();
    }

    public boolean isReadyToBroadcast()
    {
        return this.broadcastController.isReadyToBroadcast();
    }

    public boolean isBroadcasting()
    {
        return this.broadcastController.isBroadcasting();
    }

    public void processMetadata(Metadata metadata, long timestampMs)
    {
        if (this.isBroadcasting() && this.enabledFlag)
        {
            long i = this.broadcastController.getStreamTime();

            if (!this.broadcastController.checkString3(metadata.getName(), i + timestampMs, metadata.fetchString(), metadata.fetchString2()))
            {
                LOGGER.warn(STREAM_MARKER, "Couldn\'t send stream metadata action at {}: {}", new Object[] {Long.valueOf(i + timestampMs), metadata});
            }
            else
            {
                LOGGER.debug(STREAM_MARKER, "Sent stream metadata action at {}: {}", new Object[] {Long.valueOf(i + timestampMs), metadata});
            }
        }
    }

    public void processMetadata2(Metadata metadata, long timestampMs, long timestampMs2)
    {
        if (this.isBroadcasting() && this.enabledFlag)
        {
            long i = this.broadcastController.getStreamTime();
            String s = metadata.fetchString();
            String s1 = metadata.fetchString2();
            long j = this.broadcastController.computeLongFromString(metadata.getName(), i + timestampMs, s, s1);

            if (j < 0L)
            {
                LOGGER.warn(STREAM_MARKER, "Could not send stream metadata sequence from {} to {}: {}", new Object[] {Long.valueOf(i + timestampMs), Long.valueOf(i + timestampMs2), metadata});
            }
            else if (this.broadcastController.checkString4(metadata.getName(), i + timestampMs2, j, s, s1))
            {
                LOGGER.debug(STREAM_MARKER, "Sent stream metadata sequence from {} to {}: {}", new Object[] {Long.valueOf(i + timestampMs), Long.valueOf(i + timestampMs2), metadata});
            }
            else
            {
                LOGGER.warn(STREAM_MARKER, "Half-sent stream metadata sequence from {} to {}: {}", new Object[] {Long.valueOf(i + timestampMs), Long.valueOf(i + timestampMs2), metadata});
            }
        }
    }

    public boolean isPaused()
    {
        return this.broadcastController.isBroadcastPaused();
    }

    public void requestCommercial()
    {
        if (this.broadcastController.requestCommercial())
        {
            LOGGER.debug(STREAM_MARKER, "Requested commercial from Twitch");
        }
        else
        {
            LOGGER.warn(STREAM_MARKER, "Could not request commercial from Twitch");
        }
    }

    public void pause()
    {
        this.broadcastController.checkState5();
        this.enabledFlag3 = true;
        this.updateStreamVolume();
    }

    public void unpause()
    {
        this.broadcastController.checkState6();
        this.enabledFlag3 = false;
        this.updateStreamVolume();
    }

    public void updateStreamVolume()
    {
        if (this.isBroadcasting())
        {
            float f = this.mc.gameSettings.streamGameVolume;
            boolean flag = this.enabledFlag3 || f <= 0.0F;
            this.broadcastController.setPlaybackDeviceVolume(flag ? 0.0F : f);
            this.broadcastController.setRecordingDeviceVolume(this.checkState6() ? 0.0F : this.mc.gameSettings.streamMicVolume);
        }
    }

    public void handleAction8()
    {
        GameSettings gamesettings = this.mc.gameSettings;
        VideoParams videoparams = this.broadcastController.computeVideoParamsFromInt(formatStreamKbps(gamesettings.streamKbps), formatStreamFps(gamesettings.streamFps), formatStreamBps(gamesettings.streamBytesPerPixel), (float)this.mc.displayWidth / (float)this.mc.displayHeight);

        switch (gamesettings.streamCompression)
        {
            case 0:
                videoparams.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_LOW;
                break;

            case 1:
                videoparams.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_MEDIUM;
                break;

            case 2:
                videoparams.encodingCpuUsage = EncodingCpuUsage.TTV_ECU_HIGH;
        }

        if (this.framebuffer == null)
        {
            this.framebuffer = new Framebuffer(videoparams.outputWidth, videoparams.outputHeight, false);
        }
        else
        {
            this.framebuffer.createBindFramebuffer(videoparams.outputWidth, videoparams.outputHeight);
        }

        if (gamesettings.streamPreferredServer != null && gamesettings.streamPreferredServer.length() > 0)
        {
            for (IngestServer ingestserver : this.fetchIngestServerArray())
            {
                if (ingestserver.serverUrl.equals(gamesettings.streamPreferredServer))
                {
                    this.broadcastController.setIngestServer(ingestserver);
                    break;
                }
            }
        }

        this.targetFPS = videoparams.targetFps;
        this.enabledFlag = gamesettings.streamSendMetadata;
        this.broadcastController.checkVideoParams(videoparams);
        LOGGER.info(STREAM_MARKER, "Streaming at {}/{} at {} kbps to {}", new Object[] {Integer.valueOf(videoparams.outputWidth), Integer.valueOf(videoparams.outputHeight), Integer.valueOf(videoparams.maxKbps), this.broadcastController.getIngestServer().serverUrl});
        this.broadcastController.checkString2((String)null, "Minecraft", (String)null);
    }

    public void stopBroadcasting()
    {
        if (this.broadcastController.stopBroadcasting())
        {
            LOGGER.info(STREAM_MARKER, "Stopped streaming to Twitch");
        }
        else
        {
            LOGGER.warn(STREAM_MARKER, "Could not stop streaming to Twitch");
        }
    }

    public void processErrorCode(ErrorCode errorCode, AuthToken authToken)
    {
    }

    public void applyErrorCode(ErrorCode errorCode)
    {
        if (ErrorCode.succeeded(errorCode))
        {
            LOGGER.debug(STREAM_MARKER, "Login attempt successful");
            this.loggedIn = true;
        }
        else
        {
            LOGGER.warn(STREAM_MARKER, "Login attempt unsuccessful: {} (error code {})", new Object[] {ErrorCode.getString(errorCode), Integer.valueOf(errorCode.getValue())});
            this.loggedIn = false;
        }
    }

    public void processErrorCode2(ErrorCode errorCode, GameInfo[] gameInfoArray)
    {
    }

    public void applyBroadcastControllerBroadcastState(BroadcastController.BroadcastState broadcastState)
    {
        LOGGER.debug(STREAM_MARKER, "Broadcast state changed to {}", new Object[] {broadcastState});

        if (broadcastState == BroadcastController.BroadcastState.Initialized)
        {
            this.broadcastController.applyBroadcastControllerBroadcastState2(BroadcastController.BroadcastState.Authenticated);
        }
    }

    public void handleAction()
    {
        LOGGER.info(STREAM_MARKER, "Logged out of twitch");
    }

    public void applyStreamInfo(StreamInfo streamInfo)
    {
        LOGGER.debug(STREAM_MARKER, "Stream info updated; {} viewers on stream ID {}", new Object[] {Integer.valueOf(streamInfo.viewers), Long.valueOf(streamInfo.streamId)});
    }

    public void applyIngestList(IngestList ingestList)
    {
    }

    public void applyErrorCode2(ErrorCode errorCode)
    {
        LOGGER.warn(STREAM_MARKER, "Issue submitting frame: {} (Error code {})", new Object[] {ErrorCode.getString(errorCode), Integer.valueOf(errorCode.getValue())});
        this.mc.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText("Issue streaming frame: " + errorCode + " (" + ErrorCode.getString(errorCode) + ")"), 2);
    }

    public void handleAction2()
    {
        this.updateStreamVolume();
        LOGGER.info(STREAM_MARKER, "Broadcast to Twitch has started");
    }

    public void handleAction3()
    {
        LOGGER.info(STREAM_MARKER, "Broadcast to Twitch has stopped");
    }

    public void applyErrorCode3(ErrorCode errorCode)
    {
        if (errorCode == ErrorCode.TTV_EC_SOUNDFLOWER_NOT_INSTALLED)
        {
            IChatComponent ichatcomponent = new ChatComponentTranslation("stream.unavailable.soundflower.chat.link", new Object[0]);
            ichatcomponent.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, "https://help.mojang.com/customer/portal/articles/1374877-configuring-soundflower-for-streaming-on-apple-computers"));
            ichatcomponent.getChatStyle().setUnderlined(Boolean.valueOf(true));
            IChatComponent ichatcomponent1 = new ChatComponentTranslation("stream.unavailable.soundflower.chat", new Object[] {ichatcomponent});
            ichatcomponent1.getChatStyle().setColor(EnumChatFormatting.DARK_RED);
            this.mc.ingameGUI.getChatGUI().printChatMessage(ichatcomponent1);
        }
        else
        {
            IChatComponent ichatcomponent2 = new ChatComponentTranslation("stream.unavailable.unknown.chat", new Object[] {ErrorCode.getString(errorCode)});
            ichatcomponent2.getChatStyle().setColor(EnumChatFormatting.DARK_RED);
            this.mc.ingameGUI.getChatGUI().printChatMessage(ichatcomponent2);
        }
    }

    public void processIngestServerTester(IngestServerTester ingestServerTester, IngestServerTester.IngestTestState ingestTestState)
    {
        LOGGER.debug(STREAM_MARKER, "Ingest test state changed to {}", new Object[] {ingestTestState});

        if (ingestTestState == IngestServerTester.IngestTestState.Finished)
        {
            this.enabledFlag2 = true;
        }
    }

    public static int formatStreamFps(float amountF)
    {
        return MathHelper.floor_float(10.0F + amountF * 50.0F);
    }

    public static int formatStreamKbps(float amountF)
    {
        return MathHelper.floor_float(230.0F + amountF * 3270.0F);
    }

    public static float formatStreamBps(float amountF)
    {
        return 0.1F + amountF * 0.1F;
    }

    public IngestServer[] fetchIngestServerArray()
    {
        return this.broadcastController.getIngestList().getServers();
    }

    public void handleAction9()
    {
        IngestServerTester ingestservertester = this.broadcastController.fetchIngestServerTester();

        if (ingestservertester != null)
        {
            ingestservertester.applyIngestServerTesterIngestTestListener(this);
        }
    }

    public IngestServerTester fetchIngestServerTester()
    {
        return this.broadcastController.isReady();
    }

    public boolean checkState2()
    {
        return this.broadcastController.isIngestTesting();
    }

    public int fetchInt()
    {
        return this.isBroadcasting() ? this.broadcastController.getStreamInfo().viewers : 0;
    }

    public void applyErrorCode4(ErrorCode errorCode)
    {
        if (ErrorCode.failed(errorCode))
        {
            LOGGER.error(STREAM_MARKER, "Chat failed to initialize");
        }
    }

    public void applyErrorCode5(ErrorCode errorCode)
    {
        if (ErrorCode.failed(errorCode))
        {
            LOGGER.error(STREAM_MARKER, "Chat failed to shutdown");
        }
    }

    public void applyChatControllerChatState(ChatController.ChatState chatState)
    {
    }

    public void processString2(String str, ChatRawMessage[] chatRawMessageArray)
    {
        for (ChatRawMessage chatrawmessage : chatRawMessageArray)
        {
            this.processString5(chatrawmessage.userName, chatrawmessage);

            if (this.checkSet(chatrawmessage.modes, chatrawmessage.subscriptions, this.mc.gameSettings.streamChatUserFilter))
            {
                IChatComponent ichatcomponent = new ChatComponentText(chatrawmessage.userName);
                IChatComponent ichatcomponent1 = new ChatComponentTranslation("chat.stream." + (chatrawmessage.action ? "emote" : "text"), new Object[] {this.twitchComponent, ichatcomponent, EnumChatFormatting.getTextWithoutFormattingCodes(chatrawmessage.message)});

                if (chatrawmessage.action)
                {
                    ichatcomponent1.getChatStyle().setItalic(Boolean.valueOf(true));
                }

                IChatComponent ichatcomponent2 = new ChatComponentText("");
                ichatcomponent2.appendSibling(new ChatComponentTranslation("stream.userinfo.chatTooltip", new Object[0]));

                for (IChatComponent ichatcomponent3 : GuiTwitchUserMode.computeListFromSet(chatrawmessage.modes, chatrawmessage.subscriptions, (IStream)null))
                {
                    ichatcomponent2.appendText("\n");
                    ichatcomponent2.appendSibling(ichatcomponent3);
                }

                ichatcomponent.getChatStyle().setChatHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, ichatcomponent2));
                ichatcomponent.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.TWITCH_USER_INFO, chatrawmessage.userName));
                this.mc.ingameGUI.getChatGUI().printChatMessage(ichatcomponent1);
            }
        }
    }

    public void processString(String str, ChatTokenizedMessage[] chatTokenizedMessageArray)
    {
    }

    private void processString5(String str, ChatRawMessage chatRawMessage)
    {
        ChatUserInfo chatuserinfo = (ChatUserInfo)this.entryMap.get(str);

        if (chatuserinfo == null)
        {
            chatuserinfo = new ChatUserInfo();
            chatuserinfo.displayName = str;
            this.entryMap.put(str, chatuserinfo);
        }

        chatuserinfo.subscriptions = chatRawMessage.subscriptions;
        chatuserinfo.modes = chatRawMessage.modes;
        chatuserinfo.nameColorARGB = chatRawMessage.nameColorARGB;
    }

    private boolean checkSet(Set<ChatUserMode> set, Set<ChatUserSubscription> set2, int value)
    {
        return set.contains(ChatUserMode.TTV_CHAT_USERMODE_BANNED) ? false : (set.contains(ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR) ? true : (set.contains(ChatUserMode.TTV_CHAT_USERMODE_MODERATOR) ? true : (set.contains(ChatUserMode.TTV_CHAT_USERMODE_STAFF) ? true : (value == 0 ? true : (value == 1 ? set2.contains(ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER) : false)))));
    }

    public void processString3(String str, ChatUserInfo[] chatUserInfoArray, ChatUserInfo[] chatUserInfoArray2, ChatUserInfo[] chatUserInfoArray3)
    {
        for (ChatUserInfo chatuserinfo : chatUserInfoArray2)
        {
            this.entryMap.remove(chatuserinfo.displayName);
        }

        for (ChatUserInfo chatuserinfo1 : chatUserInfoArray3)
        {
            this.entryMap.put(chatuserinfo1.displayName, chatuserinfo1);
        }

        for (ChatUserInfo chatuserinfo2 : chatUserInfoArray)
        {
            this.entryMap.put(chatuserinfo2.displayName, chatuserinfo2);
        }
    }

    public void applyString4(String str)
    {
        LOGGER.debug(STREAM_MARKER, "Chat connected");
    }

    public void applyString5(String str)
    {
        LOGGER.debug(STREAM_MARKER, "Chat disconnected");
        this.entryMap.clear();
    }

    public void processString4(String str, String str2)
    {
    }

    public void handleAction5()
    {
    }

    public void handleAction6()
    {
    }

    public void applyString6(String str)
    {
    }

    public void applyString7(String str)
    {
    }

    public boolean checkState3()
    {
        return this.textValue != null && this.textValue.equals(this.broadcastController.getChannelInfo().name);
    }

    public String fetchString()
    {
        return this.textValue;
    }

    public ChatUserInfo computeChatUserInfoFromString(String str)
    {
        return (ChatUserInfo)this.entryMap.get(str);
    }

    public void applyString(String str)
    {
        this.chatController.checkString6(this.textValue, str);
    }

    public boolean checkState4()
    {
        return libmfxsw32Field && this.broadcastController.isEnabledFlag2();
    }

    public ErrorCode fetchErrorCode()
    {
        return !libmfxsw32Field ? ErrorCode.TTV_EC_OS_TOO_OLD : this.broadcastController.getErrorCode();
    }

    public boolean checkState5()
    {
        return this.loggedIn;
    }

    public void muteMicrophone(boolean enabledFlag4)
    {
        this.enabledFlag4 = enabledFlag4;
        this.updateStreamVolume();
    }

    public boolean checkState6()
    {
        boolean flag = this.mc.gameSettings.streamMicToggleBehavior == 1;
        return this.enabledFlag3 || this.mc.gameSettings.streamMicVolume <= 0.0F || flag != this.enabledFlag4;
    }

    public IStream.AuthFailureReason fetchIStreamAuthFailureReason()
    {
        return this.authFailureReason;
    }

    static
    {
        try
        {
            if (Util.getOSType() == Util.EnumOS.WINDOWS)
            {
                System.loadLibrary("avutil-ttv-51");
                System.loadLibrary("swresample-ttv-0");
                System.loadLibrary("libmp3lame-ttv");

                if (System.getProperty("os.arch").contains("64"))
                {
                    System.loadLibrary("libmfxsw64");
                }
                else
                {
                    System.loadLibrary("libmfxsw32");
                }
            }

            libmfxsw32Field = true;
        }
        catch (Throwable throwable)
        {
            libmfxsw32Field = false;
        }
    }
}
