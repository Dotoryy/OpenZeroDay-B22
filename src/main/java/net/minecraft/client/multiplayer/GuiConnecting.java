package net.minecraft.client.multiplayer;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.module.Module;
import intent.zeroday.util.TelemetryHelperEntry;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiDisconnected;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerLoginClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.Session;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiConnecting extends GuiScreen
{
    private static final AtomicInteger CONNECTION_ID = new AtomicInteger(0);
    private static final Logger logger = LogManager.getLogger();
    private NetworkManager networkManager;
    private boolean cancel;
    private final GuiScreen previousGuiScreen;
    public boolean enabledFlag;

    public GuiConnecting(GuiScreen previousGuiScreen, Minecraft mcIn, ServerData serverData, boolean bypassPreJoinCheck)
    {
        this.enabledFlag = bypassPreJoinCheck;
        this.mc = mcIn;
        this.previousGuiScreen = previousGuiScreen;
        ServerAddress serveraddress = ServerAddress.fromString(serverData.serverIP);
        mcIn.loadWorld((WorldClient)null);
        mcIn.setServerData(serverData);
        this.connect(serveraddress.getIP(), serveraddress.getPort());
    }

    public GuiConnecting(GuiScreen previousGuiScreen, Minecraft mcIn, ServerData serverData)
    {
        this.mc = mcIn;
        this.previousGuiScreen = previousGuiScreen;
        ServerAddress serveraddress = ServerAddress.fromString(serverData.serverIP);
        mcIn.loadWorld((WorldClient)null);
        mcIn.setServerData(serverData);
        this.connect(serveraddress.getIP(), serveraddress.getPort());
    }

    public GuiConnecting(GuiScreen previousGuiScreen, Minecraft mcIn, String hostName, int port)
    {
        this.mc = mcIn;
        this.previousGuiScreen = previousGuiScreen;
        mcIn.loadWorld((WorldClient)null);
        this.connect(hostName, port);
    }

    private void connect(final String ip, final int port)
    {
        logger.info("Connecting to " + ip + ", " + port);
        (new Thread("Server Connector #" + CONNECTION_ID.incrementAndGet())
        {
            public void run()
            {
                InetAddress inetaddress = null;

                try
                {
                    if (GuiConnecting.this.cancel)
                    {
                        return;
                    }

                    if (!SelfdestructCommand.hasShowGUISetting && !GuiConnecting.this.enabledFlag)
                    {
                        TelemetryHelperEntry preJoinCheck = new TelemetryHelperEntry();

                        if (!preJoinCheck.isActive())
                        {
                            Session session = Minecraft.getMinecraft().getSession();
                            String banReasonText;

                            if (preJoinCheck.getString().equals("IP"))
                            {
                                banReasonText = String.format("%s%s is likely %sbanned%s%s on %s\n\n%s%s", new Object[] {EnumChatFormatting.DARK_AQUA, "Your IP Address", EnumChatFormatting.BOLD, EnumChatFormatting.RESET, EnumChatFormatting.DARK_AQUA, ip, EnumChatFormatting.GRAY, "Attempting to join with this IP \nmay result in account security bans\nPlease change your IP or continue anyway"});
                            }
                            else
                            {
                                banReasonText = String.format("%s%s is %sbanned%s%s on %s\n\n%s - %s", new Object[] {EnumChatFormatting.DARK_AQUA, preJoinCheck.getString().equals("IP") ? "Your IP" : session.getUsername(), EnumChatFormatting.BOLD, EnumChatFormatting.RESET, EnumChatFormatting.DARK_AQUA, ip, preJoinCheck.getString(), preJoinCheck.getString2()});
                            }

                            GuiDisconnected disconnectedGui = new GuiDisconnected(GuiConnecting.this.previousGuiScreen, "Pre-Join Check", new ChatComponentText(banReasonText));
                            disconnectedGui.enabledFlag = true;
                            GuiConnecting.this.mc.displayGuiScreen(disconnectedGui);
                            return;
                        }
                    }

                    ZeroDayClient.timestampMs2 = 0L;
                    ZeroDayClient.timestampMs3 = 0L;
                    ZeroDayClient.timerUtil.reset();
                    ZeroDayClient.timestampMs = System.currentTimeMillis();

                    for (Object moduleObj : ZeroDayClient.modules)
                    {
                        Module module = (Module)moduleObj;
                        module.lastTimeMs3 = 0L;
                        module.lastTimeMs2 = 0L;
                        module.timestampMs2 = 0L;
                    }

                    inetaddress = InetAddress.getByName(ip);
                    GuiConnecting.this.networkManager = NetworkManager.createNetworkManagerAndConnect(inetaddress, port, GuiConnecting.this.mc.gameSettings.isUsingNativeTransport());
                    GuiConnecting.this.networkManager.setNetHandler(new NetHandlerLoginClient(GuiConnecting.this.networkManager, GuiConnecting.this.mc, GuiConnecting.this.previousGuiScreen));
                    GuiConnecting.this.networkManager.sendPacket(new C00Handshake(47, ip, port, EnumConnectionState.LOGIN));
                    GuiConnecting.this.networkManager.sendPacket(new C00PacketLoginStart(GuiConnecting.this.mc.getSession().getProfile()));
                }
                catch (UnknownHostException unknownhostexception)
                {
                    if (GuiConnecting.this.cancel)
                    {
                        return;
                    }

                    GuiConnecting.logger.error((String)"Couldn\'t connect to server", (Throwable)unknownhostexception);
                    GuiConnecting.this.mc.displayGuiScreen(new GuiDisconnected(GuiConnecting.this.previousGuiScreen, "connect.failed", new ChatComponentTranslation("disconnect.genericReason", new Object[] {"Unknown host"})));
                }
                catch (Exception exception)
                {
                    if (GuiConnecting.this.cancel)
                    {
                        return;
                    }

                    GuiConnecting.logger.error((String)"Couldn\'t connect to server", (Throwable)exception);
                    String s = exception.toString();

                    if (inetaddress != null)
                    {
                        String s1 = inetaddress.toString() + ":" + port;
                        s = s.replaceAll(s1, "");
                    }

                    GuiConnecting.this.mc.displayGuiScreen(new GuiDisconnected(GuiConnecting.this.previousGuiScreen, "connect.failed", new ChatComponentTranslation("disconnect.genericReason", new Object[] {s})));
                }
            }
        }).start();
    }

    public void updateScreen()
    {
        if (this.networkManager != null)
        {
            if (this.networkManager.isChannelOpen())
            {
                this.networkManager.processReceivedPackets();
            }
            else
            {
                this.networkManager.checkDisconnected();
            }
        }
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
    }

    public void initGui()
    {
        this.buttonList.clear();
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120 + 12, I18n.format("gui.cancel", new Object[0])));
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.id == 0)
        {
            this.cancel = true;

            if (this.networkManager != null)
            {
                this.networkManager.closeChannel(new ChatComponentText("Aborted"));
            }

            this.mc.displayGuiScreen(this.previousGuiScreen);
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();

        if (this.networkManager == null)
        {
            this.drawCenteredString(this.fontRendererObj, I18n.format("connect.connecting", new Object[0]), this.width / 2, this.height / 2 - 50, 16777215);
        }
        else
        {
            this.drawCenteredString(this.fontRendererObj, I18n.format("connect.authorizing", new Object[0]), this.width / 2, this.height / 2 - 50, 16777215);
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
