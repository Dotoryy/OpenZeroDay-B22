package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.network.LanServerDetector;
import net.minecraft.client.resources.I18n;

public class ServerListEntryLanDetected implements GuiListExtended.IGuiListEntry
{
    private final GuiMultiplayer guiMultiplayer;
    protected final Minecraft mc;
    protected final LanServerDetector.LanServer lanServer;
    private long longTimestamp = 0L;

    protected ServerListEntryLanDetected(GuiMultiplayer guiMultiplayer, LanServerDetector.LanServer lanServer)
    {
        this.guiMultiplayer = guiMultiplayer;
        this.lanServer = lanServer;
        this.mc = Minecraft.getMinecraft();
    }

    public void drawEntry(int slotIndex, int x, int y, int listWidth, int slotHeight, int mouseX, int mouseY, boolean isSelected)
    {
        this.mc.fontRendererObj.drawString(I18n.format("lanServer.title", new Object[0]), x + 32 + 3, y + 1, 16777215);
        this.mc.fontRendererObj.drawString(this.lanServer.getServerMotd(), x + 32 + 3, y + 12, 8421504);

        if (this.mc.gameSettings.hideServerAddress)
        {
            this.mc.fontRendererObj.drawString(I18n.format("selectServer.hiddenAddress", new Object[0]), x + 32 + 3, y + 12 + 11, 3158064);
        }
        else
        {
            this.mc.fontRendererObj.drawString(this.lanServer.getServerIpPort(), x + 32 + 3, y + 12 + 11, 3158064);
        }
    }

    public boolean mousePressed(int slotIndex, int srcY, int srcZ, int destX, int destY, int destZ)
    {
        this.guiMultiplayer.selectServer(slotIndex);

        if (Minecraft.getSystemTime() - this.longTimestamp < 250L)
        {
            this.guiMultiplayer.connectToSelected();
        }

        this.longTimestamp = Minecraft.getSystemTime();
        return false;
    }

    public void setSelected(int posX, int posY, int posZ)
    {
    }

    public void mouseReleased(int slotIndex, int x, int y, int mouseEvent, int relativeX, int relativeY)
    {
    }

    public LanServerDetector.LanServer getLanServer()
    {
        return this.lanServer;
    }
}
