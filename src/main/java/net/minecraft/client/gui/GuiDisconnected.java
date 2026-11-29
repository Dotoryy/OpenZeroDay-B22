package net.minecraft.client.gui;

import intent.zeroday.alt.AltAccountManager;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.ui.screen.GuiApi;
import intent.zeroday.ui.screen.GuiConnectionMask;
import intent.zeroday.ui.widget.GuiCheckboxButton;
import intent.zeroday.auth.model.GuiApiAltsUtil;
import intent.zeroday.util.GuiFeaturesUtilHelper;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.util.ServerUtil;
import intent.zeroday.util.TimerUtil;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.Main;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StringUtils;

public class GuiDisconnected extends GuiScreen
{
    private String reason;
    private IChatComponent message;
    private List<String> multilineMessage;
    private final GuiScreen parentScreen;
    private int intValue;
    public static GuiCheckboxButton autoGuiCheckboxButton = new GuiCheckboxButton(1, 0, 0, "Auto");
    public static GuiButton reconnectGuiButton = new GuiButton(2, 0, 0, 145, 20, "Reconnect");
    public TimerUtil timerUtil = new TimerUtil();
    public boolean enabledFlag;

    public GuiDisconnected(GuiScreen screen, String reasonLocalizationKey, IChatComponent chatComp)
    {
        this.parentScreen = screen;
        this.reason = I18n.format(reasonLocalizationKey, new Object[0]);
        this.message = chatComp;
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
    }

    public void processFloat(float partialTicks)
    {
        if (!SelfdestructCommand.hasShowGUISetting)
        {
            GuiZeroCustomUtil.updateGuiScreen(this);

            if (this.mc.currentScreen == this)
            {
                if (autoGuiCheckboxButton.expanded && this.timerUtil.getElapsedMs() < 5000L)
                {
                    reconnectGuiButton.displayString = (this.enabledFlag ? "Join Anyway" : "Reconnect") + " (" + (float)((5000L - this.timerUtil.getElapsedMs()) / 100L) / 10.0F + "s)";
                }
                else if (!autoGuiCheckboxButton.expanded)
                {
                    reconnectGuiButton.displayString = this.enabledFlag ? "Join Anyway" : "Reconnect";
                }
                else if (autoGuiCheckboxButton.expanded && this.timerUtil.getElapsedMs() > 5000L)
                {
                    ServerUtil.handleGuiScreen(this, this.enabledFlag);
                }
            }
        }
    }

    public void applyAltAccountManager(AltAccountManager account)
    {
        if (account != null && account.email != null && !account.email.contains("@alt.com"))
        {
            GuiZeroCustomUtil.handleString("Alt Manager", "Failed to login " + account.email, 2000L, GuiZeroModeType.IMPORTANT, GuiApi.class);
        }
        else if (account == null)
        {
            GuiZeroCustomUtil.handleString("Alt Manager", "No alts to login", 2000L, GuiZeroModeType.IMPORTANT, GuiApi.class);
        }
        else if (account.email != null)
        {
            GuiZeroCustomUtil.handleString("Alt Manager", "Invalid alt", 2000L, GuiZeroModeType.IMPORTANT, GuiApi.class);
        }
    }

    public void initGui()
    {
        GuiFeaturesUtilHelper.updateString("Disconnected");
        this.buttonList.clear();
        this.itemList9.clear();
        this.multilineMessage = this.fontRendererObj.listFormattedStringToWidth(this.message.getFormattedText(), this.width - 50);

        if (Main.AMwtKG)
        {
            System.out.println(StringUtils.stripControlCodes(this.message.getUnformattedText()));
        }

        if (!this.enabledFlag)
        {
            GuiApiAltsUtil.writeString(ServerUtil.getV125565Text(), StringUtils.stripControlCodes(this.message.getUnformattedText()), Minecraft.getMinecraft().thePlayer != null);
        }

        this.intValue = this.multilineMessage.size() * this.fontRendererObj.FONT_HEIGHT;
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 2 + this.intValue / 2 + this.fontRendererObj.FONT_HEIGHT, I18n.format("gui.toMenu", new Object[0])));

        if (!SelfdestructCommand.hasShowGUISetting)
        {
            this.buttonList.add(new GuiButton(1, this.width / 2 - 100, this.height / 2 + this.intValue / 2 + this.fontRendererObj.FONT_HEIGHT + 24, 98, 20, I18n.format("Alt Manager", new Object[0])));
            this.buttonList.add(new GuiButton(4, this.width / 2 + 2, this.height / 2 + this.intValue / 2 + this.fontRendererObj.FONT_HEIGHT + 24, 98, 20, I18n.format("Proxies", new Object[0])));
            reconnectGuiButton.xPosition = this.width / 2 - 100 + 55;
            reconnectGuiButton.yPosition = this.height / 2 + this.intValue / 2 + this.fontRendererObj.FONT_HEIGHT + 48;
            reconnectGuiButton.displayString = this.enabledFlag ? "Join Anyway" : "Reconnect";
            this.buttonList.add(reconnectGuiButton);
            autoGuiCheckboxButton.offsetPx3 = this.width / 2 - 100 + 2;
            autoGuiCheckboxButton.offsetPx4 = this.height / 2 + this.intValue / 2 + this.fontRendererObj.FONT_HEIGHT + 48;
            this.itemList9.add(autoGuiCheckboxButton);
            this.timerUtil.reset();

            if (!GuiApiAltsUtil.isActive())
            {
                this.buttonList.add(new GuiButton(3, this.width / 2 - 100, this.height / 2 + this.intValue / 2 + this.fontRendererObj.FONT_HEIGHT + 72, "Reconnect with a Random Alt"));
            }
        }
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.id == 0)
        {
            this.mc.displayGuiScreen(new GuiMainMenu());
        }

        if (button.id == 1)
        {
            this.mc.displayGuiScreen(new GuiApi(this));
        }

        if (button.id == 2)
        {
            ServerUtil.handleGuiScreen(this, this.enabledFlag);
        }

        if (button.id == 4)
        {
            this.mc.displayGuiScreen(new GuiConnectionMask(this));
        }

        if (button.id == 3)
        {
            AltAccountManager account = GuiApiAltsUtil.getAltAccountManager2();

            if (account != null && !account.active2)
            {
                ServerUtil.handleGuiScreen(this, this.enabledFlag);
            }
            else
            {
                this.applyAltAccountManager(account);
            }
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.processFontRenderer2(this.fontRendererObj, this.reason, (float)(this.width / 2), (float)(this.height / 2 - this.intValue / 2 - this.fontRendererObj.FONT_HEIGHT * 2), 11184810);
        int lineY = this.height / 2 - this.intValue / 2;

        if (this.multilineMessage != null)
        {
            for (String line : this.multilineMessage)
            {
                this.processFontRenderer2(this.fontRendererObj, line, (float)(this.width / 2), (float)lineY, 16777215);
                lineY += this.fontRendererObj.FONT_HEIGHT;
            }
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
        GuiZeroCustomUtil.renderGuiScreen(this, 1.0F);
    }
}
