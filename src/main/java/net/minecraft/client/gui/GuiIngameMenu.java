package net.minecraft.client.gui;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.CommandManager;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.ui.clickgui.GuiClickGui;
import intent.zeroday.ui.screen.GuiApi;
import intent.zeroday.ui.widget.GuiCheckboxButton;
import intent.zeroday.util.VertexFormatElementHelper;
import intent.zeroday.wdl.handler.WdlOnBlockEvent;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.resources.I18n;
import net.minecraft.realms.RealmsBridge;

public class GuiIngameMenu extends GuiScreen
{
    private int intValue;
    private int intValue2;
    public static String textValue = "";
    public static boolean staticFlag = false;

    public void initGui()
    {
        if (!SelfdestructCommand.hasShowGUISetting)
        {
            ZeroDayClient.updateState7();
            CommandManager.updateState2();
            GuiClickGui.updateState();
            VertexFormatElementHelper.updateState();
            this.intValue = 0;
            this.buttonList.clear();
            this.itemList9.clear();
            int yOffset = -16;

            if (this.mc.isSingleplayer())
            {
                this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + yOffset, I18n.format("menu.returnToMenu", new Object[0])));
            }
            else
            {
                this.buttonList.add(new GuiButton(1, this.width / 2 - 100 + 70, this.height / 4 + 120 + yOffset, 130, 20, I18n.format("menu.returnToMenu", new Object[0])));
                this.itemList9.add(new GuiCheckboxButton(1, this.width / 2 - 100 + 2, this.height / 4 + 120 + yOffset, "Shadow"));
            }

            if (!this.mc.isIntegratedServerRunning())
            {
                ((GuiButton)this.buttonList.get(0)).displayString = I18n.format("menu.disconnect", new Object[0]);
            }

            this.buttonList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 24 + yOffset, I18n.format("Resume", new Object[0])));
            this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + yOffset, 98, 20, I18n.format("menu.options", new Object[0])));
            GuiButton shareButton;
            this.buttonList.add(shareButton = new GuiButton(7, this.width / 2 + 2, this.height / 4 + 96 + yOffset, 98, 20, I18n.format("menu.shareToLan", new Object[0])));
            this.buttonList.add(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 48 + yOffset, 98, 20, I18n.format("gui.achievements", new Object[0])));
            this.buttonList.add(new GuiButton(6, this.width / 2 + 2, this.height / 4 + 48 + yOffset, 98, 20, I18n.format("gui.stats", new Object[0])));
            WdlOnBlockEvent.handleGuiIngameMenu(this, this.buttonList);
            this.buttonList.add(new GuiButton(10, this.width / 2 - 100, this.height / 4 + 144 + yOffset, this.mc.isSingleplayer() ? 200 : 98, 20, I18n.format("Alt Manager", new Object[0])));

            if (!this.mc.isSingleplayer())
            {
                this.buttonList.add(new GuiButton(11, this.width / 2 + 2, this.height / 4 + 144 + yOffset, 98, 20, I18n.format("Reconnect", new Object[0])));
            }

            shareButton.enabled = this.mc.isSingleplayer() && !this.mc.getIntegratedServer().getPublic();
        }
        else
        {
            this.intValue = 0;
            this.buttonList.clear();
            int yOffset = -16;
            this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120 + yOffset, I18n.format("menu.returnToMenu", new Object[0])));

            if (!this.mc.isIntegratedServerRunning())
            {
                ((GuiButton)this.buttonList.get(0)).displayString = I18n.format("menu.disconnect", new Object[0]);
            }

            this.buttonList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 24 + yOffset, I18n.format("menu.returnToGame", new Object[0])));
            this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96 + yOffset, 98, 20, I18n.format("menu.options", new Object[0])));
            GuiButton shareButton;
            this.buttonList.add(shareButton = new GuiButton(7, this.width / 2 + 2, this.height / 4 + 96 + yOffset, 98, 20, I18n.format("menu.shareToLan", new Object[0])));
            this.buttonList.add(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 48 + yOffset, 98, 20, I18n.format("gui.achievements", new Object[0])));
            this.buttonList.add(new GuiButton(6, this.width / 2 + 2, this.height / 4 + 48 + yOffset, 98, 20, I18n.format("gui.stats", new Object[0])));
            shareButton.enabled = this.mc.isSingleplayer() && !this.mc.getIntegratedServer().getPublic();
        }
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        WdlOnBlockEvent.handleGuiIngameMenu2(this, button);

        switch (button.id)
        {
            case 0:
                this.mc.displayGuiScreen(new GuiOptions(this, this.mc.gameSettings));
                break;

            case 1:
                boolean integratedRunning = this.mc.isIntegratedServerRunning();
                boolean connectedToRealms = this.mc.isConnectedToRealms();
                button.enabled = false;

                if (this.itemList9 != null && !this.itemList9.isEmpty() && this.itemList9.get(0).expanded)
                {
                    staticFlag = true;
                }
                else
                {
                    textValue = "";
                    staticFlag = false;
                    this.mc.theWorld.sendQuittingDisconnectingPacket();
                }

                this.mc.loadWorld((WorldClient)null);

                if (integratedRunning)
                {
                    this.mc.displayGuiScreen(new GuiMainMenu());
                }
                else if (connectedToRealms)
                {
                    RealmsBridge realmsBridge = new RealmsBridge();
                    realmsBridge.switchToRealms(new GuiMainMenu());
                }
                else
                {
                    this.mc.displayGuiScreen(new GuiMainMenu());
                }

            case 9:
                boolean integratedRunningShadow = this.mc.isIntegratedServerRunning();
                boolean connectedToRealmsShadow = this.mc.isConnectedToRealms();
                button.enabled = false;
                staticFlag = true;
                this.mc.loadWorld((WorldClient)null);

                if (integratedRunningShadow)
                {
                    this.mc.displayGuiScreen(new GuiMainMenu());
                }
                else if (connectedToRealmsShadow)
                {
                    RealmsBridge realmsBridgeShadow = new RealmsBridge();
                    realmsBridgeShadow.switchToRealms(new GuiMainMenu());
                }
                else
                {
                    this.mc.displayGuiScreen(new GuiMainMenu());
                }

            case 2:
            case 3:
            case 8:
            default:
                break;

            case 4:
                this.mc.displayGuiScreen((GuiScreen)null);
                this.mc.setIngameFocus();
                break;

            case 5:
                this.mc.displayGuiScreen(new GuiAchievements(this, this.mc.thePlayer.getStatFileWriter()));
                break;

            case 6:
                this.mc.displayGuiScreen(new GuiStats(this, this.mc.thePlayer.getStatFileWriter()));
                break;

            case 7:
                this.mc.displayGuiScreen(new GuiShareToLan(this));
                break;

            case 10:
                this.mc.displayGuiScreen(new GuiApi(this));
                break;

            case 11:
                Minecraft.getMinecraft().serverData = Minecraft.getMinecraft().getCurrentServerData();
                Minecraft.getMinecraft().enabledFlag5 = true;
        }
    }

    public void updateScreen()
    {
        super.updateScreen();
        ++this.intValue2;
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        new ScaledResolution(this.mc);

        if (!SelfdestructCommand.hasShowGUISetting
            && this.mc.thePlayer != null
            && this.mc.thePlayer.getClientBrand() != null
            && !this.mc.thePlayer.getClientBrand().isEmpty()
            && this.mc.thePlayer.getClientBrand().length() < 100)
        {
            Gui.gui.processFontRenderer(this.mc.fontRendererObj, this.mc.thePlayer.getClientBrand(), 2.0F, (float)(this.height - this.mc.fontRendererObj.FONT_HEIGHT - 2), -1);
        }

        Gui.gui.processFontRenderer2(this.fontRendererObj, I18n.format("menu.game", new Object[0]), (float)(this.width / 2), 40.0F, 16777215);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
