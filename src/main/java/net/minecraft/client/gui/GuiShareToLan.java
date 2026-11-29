package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.world.WorldSettings;

public class GuiShareToLan extends GuiScreen
{
    private final GuiScreen guiScreen;
    private GuiButton guiButton;
    private GuiButton guiButton2;
    private String survivalText = "survival";
    private boolean enabledFlag;

    public GuiShareToLan(GuiScreen guiScreen)
    {
        this.guiScreen = guiScreen;
    }

    public void initGui()
    {
        this.buttonList.clear();
        this.buttonList.add(new GuiButton(101, this.width / 2 - 155, this.height - 28, 150, 20, I18n.format("lanServer.start", new Object[0])));
        this.buttonList.add(new GuiButton(102, this.width / 2 + 5, this.height - 28, 150, 20, I18n.format("gui.cancel", new Object[0])));
        this.buttonList.add(this.guiButton2 = new GuiButton(104, this.width / 2 - 155, 100, 150, 20, I18n.format("selectWorld.gameMode", new Object[0])));
        this.buttonList.add(this.guiButton = new GuiButton(103, this.width / 2 + 5, 100, 150, 20, I18n.format("selectWorld.allowCommands", new Object[0])));
        this.handleAction();
    }

    private void handleAction()
    {
        this.guiButton2.displayString = I18n.format("selectWorld.gameMode", new Object[0]) + " " + I18n.format("selectWorld.gameMode." + this.survivalText, new Object[0]);
        this.guiButton.displayString = I18n.format("selectWorld.allowCommands", new Object[0]) + " ";

        if (this.enabledFlag)
        {
            this.guiButton.displayString = this.guiButton.displayString + I18n.format("options.on", new Object[0]);
        }
        else
        {
            this.guiButton.displayString = this.guiButton.displayString + I18n.format("options.off", new Object[0]);
        }
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.id == 102)
        {
            this.mc.displayGuiScreen(this.guiScreen);
        }
        else if (button.id == 104)
        {
            if (this.survivalText.equals("spectator"))
            {
                this.survivalText = "creative";
            }
            else if (this.survivalText.equals("creative"))
            {
                this.survivalText = "adventure";
            }
            else if (this.survivalText.equals("adventure"))
            {
                this.survivalText = "survival";
            }
            else
            {
                this.survivalText = "spectator";
            }

            this.handleAction();
        }
        else if (button.id == 103)
        {
            this.enabledFlag = !this.enabledFlag;
            this.handleAction();
        }
        else if (button.id == 101)
        {
            this.mc.displayGuiScreen((GuiScreen)null);
            String s = this.mc.getIntegratedServer().shareToLAN(WorldSettings.GameType.getByName(this.survivalText), this.enabledFlag);
            IChatComponent ichatcomponent;

            if (s != null)
            {
                ichatcomponent = new ChatComponentTranslation("commands.publish.started", new Object[] {s});
            }
            else
            {
                ichatcomponent = new ChatComponentText("commands.publish.failed");
            }

            this.mc.ingameGUI.getChatGUI().printChatMessage(ichatcomponent);
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, I18n.format("lanServer.title", new Object[0]), this.width / 2, 50, 16777215);
        this.drawCenteredString(this.fontRendererObj, I18n.format("lanServer.otherPlayers", new Object[0]), this.width / 2, 82, 16777215);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
