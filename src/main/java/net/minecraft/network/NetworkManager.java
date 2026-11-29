package net.minecraft.network;

import com.google.common.collect.Queues;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.viaversion.viaversion.connection.UserConnectionImpl;
import com.viaversion.viaversion.protocol.ProtocolPipelineImpl;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.event.impl.EventPacket;
import intent.zeroday.module.impl.zerodays.IgnoreKick;
import intent.zeroday.ui.screen.GuiConnectionMask;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import baritone.api.event.BaritoneEventState;
import intent.zeroday.auth.model.GuiApiAltsUtil;
import intent.zeroday.ui.component.GuiBackViaMCP;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import baritone.api.utils.IBaritone;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.MessageDeserializer2Ext;
import intent.zeroday.util.NetworkSystemExt;
import intent.zeroday.util.PacketHelper;
import intent.zeroday.util.RuntimeExceptionHelper;
import intent.zeroday.util.ServerUtil;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.local.LocalChannel;
import io.netty.channel.local.LocalEventLoopGroup;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.proxy.HttpProxyHandler;
import io.netty.handler.proxy.Socks4ProxyHandler;
import io.netty.handler.proxy.Socks5ProxyHandler;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.TimeoutException;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.SecretKey;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.CryptManager;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ITickable;
import net.minecraft.util.LazyLoadBase;
import net.minecraft.util.MessageDeserializer;
import net.minecraft.util.MessageSerializer;
import net.minecraft.util.MessageSerializer2;
import net.minecraft.util.StringUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import viamcp.MCPDecodeHandler;
import viamcp.MCPEncodeHandler;

public class NetworkManager extends SimpleChannelInboundHandler<Packet>
{
    private static final Logger logger = LogManager.getLogger();
    public static final Marker logMarkerNetwork = MarkerManager.getMarker("NETWORK");
    public static final Marker logMarkerPackets = MarkerManager.getMarker("NETWORK_PACKETS", logMarkerNetwork);
    public static final AttributeKey<EnumConnectionState> attrKeyConnectionState = AttributeKey.<EnumConnectionState>valueOf("protocol");
    public static final LazyLoadBase<NioEventLoopGroup> CLIENT_NIO_EVENTLOOP = new LazyLoadBase<NioEventLoopGroup>()
    {
        protected NioEventLoopGroup load()
        {
            return new NioEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Client IO #%d").setDaemon(true).build());
        }
    };
    public static final LazyLoadBase<EpollEventLoopGroup> CLIENT_EPOLL_EVENTLOOP = new LazyLoadBase<EpollEventLoopGroup>()
    {
        protected EpollEventLoopGroup load()
        {
            return new EpollEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Epoll Client IO #%d").setDaemon(true).build());
        }
    };
    public static final LazyLoadBase<LocalEventLoopGroup> CLIENT_LOCAL_EVENTLOOP = new LazyLoadBase<LocalEventLoopGroup>()
    {
        protected LocalEventLoopGroup load()
        {
            return new LocalEventLoopGroup(0, (new ThreadFactoryBuilder()).setNameFormat("Netty Local Client IO #%d").setDaemon(true).build());
        }
    };
    private final EnumPacketDirection direction;
    private final Queue<NetworkManager.InboundHandlerTuplePacketListener> outboundPacketsQueue = Queues.<NetworkManager.InboundHandlerTuplePacketListener>newConcurrentLinkedQueue();
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private Channel channel;
    private SocketAddress socketAddress;
    private INetHandler packetListener;
    private IChatComponent terminationReason;
    private boolean isEncrypted;
    private boolean disconnected;

    public NetworkManager(EnumPacketDirection packetDirection)
    {
        this.direction = packetDirection;
    }

    public void channelActive(ChannelHandlerContext p_channelActive_1_) throws Exception
    {
        super.channelActive(p_channelActive_1_);
        this.channel = p_channelActive_1_.channel();
        this.socketAddress = this.channel.remoteAddress();

        try
        {
            this.setConnectionState(EnumConnectionState.HANDSHAKING);
        }
        catch (Throwable throwable)
        {
            logger.fatal((Object)throwable);
        }
    }

    public void setConnectionState(EnumConnectionState newState)
    {
        this.channel.attr(attrKeyConnectionState).set(newState);
        this.channel.config().setAutoRead(true);
        logger.debug("Enabled auto read");
    }

    public void channelInactive(ChannelHandlerContext p_channelInactive_1_) throws Exception
    {
        this.closeChannel(new ChatComponentTranslation("disconnect.endOfStream", new Object[0]));
    }

    public void exceptionCaught(ChannelHandlerContext p_exceptionCaught_1_, Throwable p_exceptionCaught_2_) throws Exception
    {
        ChatComponentTranslation chatcomponenttranslation;

        if (p_exceptionCaught_2_ instanceof TimeoutException)
        {
            chatcomponenttranslation = new ChatComponentTranslation("disconnect.timeout", new Object[0]);
        }
        else
        {
            chatcomponenttranslation = new ChatComponentTranslation("disconnect.genericReason", new Object[] {"Internal Exception: " + p_exceptionCaught_2_});
        }

        this.closeChannel(chatcomponenttranslation);
    }

    protected void channelRead0(ChannelHandlerContext p_channelRead0_1_, Packet p_channelRead0_2_) throws Exception
    {
        if (this.channel.isOpen())
        {
            try
            {
                this.preReceivePacket(p_channelRead0_1_, p_channelRead0_2_);
                EventPacket eventPacket = new EventPacket();
                eventPacket.setPacket(p_channelRead0_2_);
                ZeroDayClient.onPacket(eventPacket);
                eventPacket.fire();

                if (eventPacket.isCancelled())
                {
                    return;
                }

                p_channelRead0_2_.processPacket(this.packetListener);
            }
            catch (ThreadQuickExitException | RuntimeExceptionHelper ignored)
            {
                ;
            }
        }

        this.postReceivePacket(p_channelRead0_1_, p_channelRead0_2_);
    }

    private void preReceivePacket(ChannelHandlerContext context, Packet packet)
    {
        if (this.direction == EnumPacketDirection.CLIENTBOUND)
        {
            for (IBaritone baritone : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries())
            {
                if (baritone.getBaritoneApiUtil().player() != null && baritone.getBaritoneApiUtil().player().sendQueue.getNetworkManager() == this)
                {
                    baritone.getGameEventHandler().updatePacketHelper(new PacketHelper(this, BaritoneEventState.PRE, packet));
                }
            }
        }
    }

    private void postReceivePacket(ChannelHandlerContext context, Packet packet)
    {
        if (this.channel.isOpen() && this.direction == EnumPacketDirection.CLIENTBOUND)
        {
            for (IBaritone baritone : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries())
            {
                if (baritone.getBaritoneApiUtil().player() != null && baritone.getBaritoneApiUtil().player().sendQueue.getNetworkManager() == this)
                {
                    baritone.getGameEventHandler().updatePacketHelper(new PacketHelper(this, BaritoneEventState.POST, packet));
                }
            }
        }
    }

    public void setNetHandler(INetHandler handler)
    {
        Validate.notNull(handler, "packetListener", new Object[0]);
        logger.debug("Set listener of {} to {}", new Object[] {this, handler});
        this.packetListener = handler;
    }

    public void sendPacket(Packet packetIn)
    {
        EventNetworkPacket event = new EventNetworkPacket(packetIn);
        ZeroDayClient.onNetworkPacket(event);
        event.fire();
        packetIn = event.getPacket();

        if (!event.isCancelled())
        {
            if (this.isChannelOpen())
            {
                this.flushOutboundQueue();
                this.dispatchPacket(packetIn, (GenericFutureListener <? extends Future <? super Void >> [])null);
                EventNetworkPacket postEvent = (new EventNetworkPacket(packetIn)).setPost();
                ZeroDayClient.onNetworkPacket(postEvent);
                postEvent.fire();
            }
            else
            {
                this.readWriteLock.writeLock().lock();

                try
                {
                    this.outboundPacketsQueue.add(new NetworkManager.InboundHandlerTuplePacketListener(packetIn, (GenericFutureListener[])null));
                }
                finally
                {
                    this.readWriteLock.writeLock().unlock();
                }
            }
        }
    }

    public void processPacket2(Packet packetIn)
    {
        if (this.channel != null && this.channel.isOpen())
        {
            this.flushOutboundQueue();
            this.dispatchPacket(packetIn, (GenericFutureListener <? extends Future <? super Void >> [])null);
        }
        else
        {
            this.outboundPacketsQueue.add(new NetworkManager.InboundHandlerTuplePacketListener(packetIn, (GenericFutureListener[])null));
        }
    }

    public void sendPacket(Packet packetIn, GenericFutureListener <? extends Future <? super Void >> listener, GenericFutureListener <? extends Future <? super Void >> ... listeners)
    {
        if (this.isChannelOpen())
        {
            this.flushOutboundQueue();
            this.dispatchPacket(packetIn, (GenericFutureListener[])ArrayUtils.add(listeners, 0, listener));
        }
        else
        {
            this.readWriteLock.writeLock().lock();

            try
            {
                this.outboundPacketsQueue.add(new NetworkManager.InboundHandlerTuplePacketListener(packetIn, (GenericFutureListener[])ArrayUtils.add(listeners, 0, listener)));
            }
            finally
            {
                this.readWriteLock.writeLock().unlock();
            }
        }
    }

    private void preDispatchPacket(Packet packet, GenericFutureListener <? extends Future <? super Void >> [] listeners)
    {
        if (this.direction == EnumPacketDirection.CLIENTBOUND)
        {
            for (IBaritone baritone : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries())
            {
                if (baritone.getBaritoneApiUtil().player() != null && baritone.getBaritoneApiUtil().player().sendQueue.getNetworkManager() == this)
                {
                    baritone.getGameEventHandler().updatePacketHelper2(new PacketHelper(this, BaritoneEventState.PRE, packet));
                }
            }
        }
    }

    private void postDispatchPacket(Packet packet, GenericFutureListener <? extends Future <? super Void >> [] listeners)
    {
        if (this.direction == EnumPacketDirection.CLIENTBOUND)
        {
            for (IBaritone baritone : BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().getEntries())
            {
                if (baritone.getBaritoneApiUtil().player() != null && baritone.getBaritoneApiUtil().player().sendQueue.getNetworkManager() == this)
                {
                    baritone.getGameEventHandler().updatePacketHelper2(new PacketHelper(this, BaritoneEventState.POST, packet));
                }
            }
        }
    }

    private void dispatchPacket(final Packet inPacket, final GenericFutureListener <? extends Future <? super Void >> [] futureListeners)
    {
        this.preDispatchPacket(inPacket, futureListeners);
        final EnumConnectionState enumconnectionstate = EnumConnectionState.getFromPacket(inPacket);
        final EnumConnectionState enumconnectionstate1 = (EnumConnectionState)this.channel.attr(attrKeyConnectionState).get();

        if (enumconnectionstate1 != enumconnectionstate)
        {
            logger.debug("Disabled auto read");
            this.channel.config().setAutoRead(false);
        }

        if (this.channel.eventLoop().inEventLoop())
        {
            if (enumconnectionstate != enumconnectionstate1)
            {
                this.setConnectionState(enumconnectionstate);
            }

            ChannelFuture channelfuture = this.channel.writeAndFlush(inPacket);

            if (futureListeners != null)
            {
                channelfuture.addListeners(futureListeners);
            }

            channelfuture.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
        }
        else
        {
            this.channel.eventLoop().execute(new Runnable()
            {
                public void run()
                {
                    if (enumconnectionstate != enumconnectionstate1)
                    {
                        NetworkManager.this.setConnectionState(enumconnectionstate);
                    }

                    ChannelFuture channelfuture1 = NetworkManager.this.channel.writeAndFlush(inPacket);

                    if (futureListeners != null)
                    {
                        channelfuture1.addListeners(futureListeners);
                    }

                    channelfuture1.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
                }
            });
        }

        this.postDispatchPacket(inPacket, futureListeners);
    }

    private void flushOutboundQueue()
    {
        if (this.channel != null && this.channel.isOpen())
        {
            this.readWriteLock.readLock().lock();

            try
            {
                while (!this.outboundPacketsQueue.isEmpty())
                {
                    NetworkManager.InboundHandlerTuplePacketListener networkmanager$inboundhandlertuplepacketlistener = (NetworkManager.InboundHandlerTuplePacketListener)this.outboundPacketsQueue.poll();
                    this.dispatchPacket(networkmanager$inboundhandlertuplepacketlistener.packet, networkmanager$inboundhandlertuplepacketlistener.futureListeners);
                }
            }
            finally
            {
                this.readWriteLock.readLock().unlock();
            }
        }
    }

    public void processReceivedPackets()
    {
        this.flushOutboundQueue();

        if (this.packetListener instanceof ITickable)
        {
            ((ITickable)this.packetListener).update();
        }

        this.channel.flush();
    }

    public SocketAddress getRemoteAddress()
    {
        return this.socketAddress;
    }

    public void closeChannel(IChatComponent message)
    {
        if (this.channel.isOpen())
        {
            this.channel.close().awaitUninterruptibly();
            this.terminationReason = message;
        }
    }

    public boolean isLocalChannel()
    {
        return this.channel instanceof LocalChannel || this.channel instanceof LocalServerChannel;
    }

    public static NetworkManager createNetworkManagerAndConnect(InetAddress address, int serverPort, boolean useNativeTransport)
    {
        final NetworkManager networkmanager = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
        Class <? extends SocketChannel > oclass;
        LazyLoadBase <? extends EventLoopGroup > lazyloadbase;

        if (Epoll.isAvailable() && useNativeTransport)
        {
            oclass = EpollSocketChannel.class;
            lazyloadbase = CLIENT_EPOLL_EVENTLOOP;
        }
        else
        {
            oclass = NioSocketChannel.class;
            lazyloadbase = CLIENT_NIO_EVENTLOOP;
        }

        ((Bootstrap)((Bootstrap)((Bootstrap)(new Bootstrap()).group((EventLoopGroup)lazyloadbase.getValue())).handler(new ChannelInitializer<Channel>()
        {
            protected void initChannel(Channel p_initChannel_1_) throws Exception
            {
                try
                {
                    p_initChannel_1_.config().setOption(ChannelOption.TCP_NODELAY, Boolean.valueOf(true));
                }
                catch (ChannelException ignored)
                {
                    ;
                }

                if (!GuiConnectionMask.text.isEmpty())
                {
                    String proxyHost = GuiConnectionMask.text.split(":")[0];
                    int proxyPort = Integer.valueOf(GuiConnectionMask.text.split(":")[1]).intValue();

                    switch (GuiConnectionMask.stateType)
                    {
                        case SOCKS5:
                            p_initChannel_1_.pipeline().addFirst(new ChannelHandler[] {new Socks5ProxyHandler(new InetSocketAddress(proxyHost, proxyPort))});
                            break;

                        case SOCKS4:
                            p_initChannel_1_.pipeline().addFirst(new ChannelHandler[] {new Socks4ProxyHandler(new InetSocketAddress(proxyHost, proxyPort))});
                            break;

                        case HTTP:
                            p_initChannel_1_.pipeline().addFirst(new ChannelHandler[] {new HttpProxyHandler(new InetSocketAddress(proxyHost, proxyPort))});
                            break;
                    }
                }

                p_initChannel_1_.pipeline().addLast((String)"timeout", (ChannelHandler)(new ReadTimeoutHandler(30))).addLast((String)"splitter", (ChannelHandler)(new MessageDeserializer2Ext())).addLast((String)"decoder", (ChannelHandler)(new MessageDeserializer(EnumPacketDirection.CLIENTBOUND))).addLast((String)"prepender", (ChannelHandler)(new MessageSerializer2())).addLast((String)"encoder", (ChannelHandler)(new MessageSerializer(EnumPacketDirection.SERVERBOUND))).addLast((String)"packet_handler", (ChannelHandler)networkmanager);

                if (ZeroDayClient.activeState2 && p_initChannel_1_ instanceof SocketChannel && GuiBackViaMCP.getGuiBackViaMCP().getOffsetPx() != 47)
                {
                    UserConnectionImpl userConnection = new UserConnectionImpl(p_initChannel_1_, true);
                    new ProtocolPipelineImpl(userConnection);
                    p_initChannel_1_.pipeline().addBefore("encoder", "via-encoder", new MCPEncodeHandler(userConnection)).addBefore("decoder", "via-decoder", new MCPDecodeHandler(userConnection));
                }
            }
        })).channel(oclass)).connect(address, serverPort).syncUninterruptibly();
        return networkmanager;
    }

    public static NetworkManager provideLocalClient(SocketAddress address)
    {
        final NetworkManager networkmanager = new NetworkManager(EnumPacketDirection.CLIENTBOUND);
        ((Bootstrap)((Bootstrap)((Bootstrap)(new Bootstrap()).group((EventLoopGroup)CLIENT_LOCAL_EVENTLOOP.getValue())).handler(new ChannelInitializer<Channel>()
        {
            protected void initChannel(Channel p_initChannel_1_) throws Exception
            {
                p_initChannel_1_.pipeline().addLast((String)"packet_handler", (ChannelHandler)networkmanager);
            }
        })).channel(LocalChannel.class)).connect(address).syncUninterruptibly();
        return networkmanager;
    }

    public void enableEncryption(SecretKey key)
    {
        this.isEncrypted = true;
        this.channel.pipeline().addBefore("splitter", "decrypt", new NettyEncryptingDecoder(CryptManager.createNetCipherInstance(2, key)));
        this.channel.pipeline().addBefore("prepender", "encrypt", new NettyEncryptingEncoder(CryptManager.createNetCipherInstance(1, key)));
    }

    public boolean getIsencrypted()
    {
        return this.isEncrypted;
    }

    public boolean isChannelOpen()
    {
        return this.channel != null && this.channel.isOpen();
    }

    public boolean hasNoChannel()
    {
        return this.channel == null;
    }

    public INetHandler getNetHandler()
    {
        return this.packetListener;
    }

    public IChatComponent getExitMessage()
    {
        return this.terminationReason;
    }

    public void disableAutoRead()
    {
        this.channel.config().setAutoRead(false);
    }

    public void setCompressionTreshold(int treshold)
    {
        if (treshold >= 0)
        {
            if (this.channel.pipeline().get("decompress") instanceof NettyCompressionDecoder)
            {
                ((NettyCompressionDecoder)this.channel.pipeline().get("decompress")).setCompressionTreshold(treshold);
            }
            else
            {
                NetworkSystemExt.transformChannelPipeline(this.channel.pipeline(), "decoder", "decompress", new NettyCompressionDecoder(treshold));
            }

            if (this.channel.pipeline().get("compress") instanceof NettyCompressionEncoder)
            {
                ((NettyCompressionEncoder)this.channel.pipeline().get("decompress")).setCompressionTreshold(treshold);
            }
            else
            {
                NetworkSystemExt.transformChannelPipeline(this.channel.pipeline(), "encoder", "compress", new NettyCompressionEncoder(treshold));
            }
        }
        else
        {
            if (this.channel.pipeline().get("decompress") instanceof NettyCompressionDecoder)
            {
                this.channel.pipeline().remove("decompress");
            }

            if (this.channel.pipeline().get("compress") instanceof NettyCompressionEncoder)
            {
                this.channel.pipeline().remove("compress");
            }
        }
    }

    public void checkDisconnected()
    {
        if (this.channel != null && !this.channel.isOpen() && !this.disconnected)
        {
            this.disconnected = true;

            if (this.getExitMessage() != null)
            {
                if (!this.getExitMessage().getUnformattedText().equals("Finished"))
                {
                    GuiApiAltsUtil.writeString(ServerUtil.getV125565Text(), StringUtils.stripControlCodes(this.getExitMessage().getUnformattedText()), Minecraft.getMinecraft().thePlayer != null);
                }

                if (IgnoreKick.activeState && Minecraft.getMinecraft().thePlayer != null)
                {
                    if (!this.getExitMessage().getUnformattedText().equals("Finished"))
                    {
                        GuiZeroCustomUtil.handleString("You were kicked", this.getExitMessage().getFormattedText(), 2000L, GuiZeroModeType.IMPORTANT);
                    }
                }
                else if (this.getExitMessage() != null)
                {
                    this.getNetHandler().onDisconnect(this.getExitMessage());
                }
            }
            else if (this.getNetHandler() != null)
            {
                this.getNetHandler().onDisconnect(new ChatComponentText("Disconnected"));
            }
        }
    }

    static class InboundHandlerTuplePacketListener
    {
        private final Packet packet;
        private final GenericFutureListener <? extends Future <? super Void >> [] futureListeners;

        public InboundHandlerTuplePacketListener(Packet inPacket, GenericFutureListener <? extends Future <? super Void >> ... inFutureListeners)
        {
            this.packet = inPacket;
            this.futureListeners = inFutureListeners;
        }
    }
}
