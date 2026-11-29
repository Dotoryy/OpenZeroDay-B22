package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.command.impl.SelfdestructCommand;
import intent.zeroday.module.impl.ghost.SelfDestruct;
import intent.zeroday.module.impl.player.Browser;
import intent.zeroday.module.impl.player.IRC;
import intent.zeroday.module.impl.render.CustomSky;
import intent.zeroday.module.impl.render.ESP;
import intent.zeroday.module.impl.render.Keystrokes;
import intent.zeroday.module.impl.render.Radar;
import intent.zeroday.module.impl.render.RearViewMirror;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.hud.HudRenderer;
import intent.zeroday.ui.screen.GuiClientScreenGui;
import intent.zeroday.ui.screen.GuiCustomWidget;
import intent.zeroday.ui.screen.GuiRender2DUtilScreen;
import intent.zeroday.ui.screen.GuiRender2DUtilScreen$StateType;
import intent.zeroday.util.ChatComponentTextHelper;
import intent.zeroday.ui.component.GuiCustomAnimationTimer;
import intent.zeroday.ui.component.GuiCustomGuiCustom;
import intent.zeroday.irc.protocol.IRCChatHelper;
import intent.zeroday.util.render.Render2DUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiChat extends GuiScreen
{
    private static final Logger logger = LogManager.getLogger();
    public String historyBuffer = "";
    public int sentHistoryCursor = -1;
    private boolean playerNamesFound;
    private boolean waitingOnAutocomplete;
    private int autocompleteIndex;
    private List<String> foundPlayerNames = Lists.<String>newArrayList();
    public GuiTextField inputField;
    public String defaultInputFieldText = "";
    public static int intValue;
    public static int intValue2;
    public static int intValue3;
    public static int intValue4;
    public static int intValue5;
    public static int intValue6;
    public static float floatValue;
    public static boolean staticFlag;
    public static boolean staticFlag2;
    public static AnimationTimer animationTimer = new AnimationTimer();
    public static String[] intentField = new String[] {"Chat", "ZeroDay", "Intent"};
    public static String chatText = "Chat";

    public GuiChat()
    {
    }

    public GuiChat(String defaultText)
    {
        this.defaultInputFieldText = defaultText;
    }

    public static final boolean checkState()
    {
        return chatText.equals("ZeroDay");
    }

    public static final boolean checkState2()
    {
        return chatText.equals("Intent");
    }

    public static final void setChatText(String channel)
    {
        chatText = channel;
    }

    private static boolean checkChatLine(ChatLine chatLine)
    {
        if (checkState2())
        {
            return chatLine.getChatComponent() instanceof ChatComponentTextHelper && ((ChatComponentTextHelper)chatLine.getChatComponent()).active;
        }
        else
        {
            return checkState()
                ? chatLine.getChatComponent() instanceof ChatComponentTextHelper && !((ChatComponentTextHelper)chatLine.getChatComponent()).active
                : !(chatLine.getChatComponent() instanceof ChatComponentTextHelper);
        }
    }

    public void initGui()
    {
        if (GuiClientScreenGui.guiClientSubScreen != null)
        {
            GuiClientScreenGui.guiClientSubScreen.hasEventKey = true;
        }

        staticFlag2 = false;
        intValue = 0;
        intValue5 = 0;
        intValue2 = 0;
        intValue4 = 0;
        GuiIngame.staticFlag2 = false;
        GuiIngame.intValue5 = 0;
        GuiIngame.intValue6 = 0;
        HudRenderer.activeState6 = false;
        HudRenderer.offsetPx8 = 0;
        HudRenderer.offsetPx21 = 0;
        Radar.activeState2 = false;
        Radar.count3 = 0;
        Radar.count2 = 0;
        HudRenderer.activeState = false;
        HudRenderer.offsetPx9 = 0;
        HudRenderer.offsetPx17 = 0;
        HudRenderer.activeState4 = false;
        HudRenderer.offsetPx14 = 0;
        HudRenderer.offsetPx16 = 0;

        for (GuiCustomAnimationTimer widgetTimer : GuiCustomWidget.entries2)
        {
            if (!widgetTimer.expanded3)
            {
                widgetTimer.offsetPx3 = 0;
                widgetTimer.offsetPx4 = 0;
                widgetTimer.offsetPx2 = 0;
                widgetTimer.offsetPx = 0;
                widgetTimer.expanded = false;
            }
        }

        Keyboard.enableRepeatEvents(true);
        staticFlag = true;
        this.sentHistoryCursor = this.mc.ingameGUI.getChatGUI().getSentMessages().size();
        this.inputField = new GuiTextField(0, this.fontRendererObj, 4, this.height - 12, this.width - 4, 12);
        this.inputField.setMaxStringLength(100);
        this.inputField.setEnableBackgroundDrawing(false);
        this.inputField.setFocused(true);
        this.inputField.setText(this.defaultInputFieldText);
        this.inputField.setCanLoseFocus(false);
    }

    public void onGuiClosed()
    {
        Keyboard.enableRepeatEvents(false);
        staticFlag = false;
        this.mc.ingameGUI.getChatGUI().resetScroll();

        if (GuiClientScreenGui.guiClientSubScreen != null)
        {
            GuiClientScreenGui.guiClientSubScreen.hasEventKey = false;
        }

        if (Browser.guiBrowserShadowHelper != null)
        {
            Browser.guiBrowserShadowHelper.renderIndex(intValue3, intValue6, GuiRender2DUtilScreen$StateType.RELEASE, 0, ' ', 0);
        }
    }

    public void updateScreen()
    {
        this.inputField.updateCursorCounter();
    }

    public void processFloat2(float partialTicks)
    {
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
        if (Browser.guiBrowserShadowHelper != null)
        {
            Browser.guiBrowserShadowHelper.renderIndex(0, 0, GuiRender2DUtilScreen$StateType.TYPE, 0, typedChar, keyCode);
        }

        if ((Browser.guiBrowserShadowHelper == null || !Browser.guiBrowserShadowHelper.hasHeight && !GuiScreen.isAltKeyDown())
            && (Browser.guiBrowserShadowHelper == null
                || Browser.guiBrowserShadowHelper.customGuiTextField == null
                || !Browser.guiBrowserShadowHelper.customGuiTextField.isFocused()))
        {
            this.waitingOnAutocomplete = false;

            if (keyCode == 15)
            {
                this.autocompletePlayerNames();
            }
            else
            {
                this.playerNamesFound = false;
            }

            if (keyCode == 1)
            {
                this.mc.displayGuiScreen((GuiScreen)null);
            }
            else if (keyCode != 28 && keyCode != 156)
            {
                if (keyCode == 200)
                {
                    this.getSentHistory(-1);
                }
                else if (keyCode == 208)
                {
                    this.getSentHistory(1);
                }
                else if (keyCode == 201)
                {
                    this.mc.ingameGUI.getChatGUI().scroll(this.mc.ingameGUI.getChatGUI().getLineCount() - 1);
                }
                else if (keyCode == 209)
                {
                    this.mc.ingameGUI.getChatGUI().scroll(-this.mc.ingameGUI.getChatGUI().getLineCount() + 1);
                }
                else
                {
                    this.inputField.textboxKeyTyped(typedChar, keyCode);
                }
            }
            else
            {
                String trimmedMessage = this.inputField.getText().trim();

                if (trimmedMessage.length() > 0)
                {
                    this.sendChatMessage(trimmedMessage);
                }

                this.mc.displayGuiScreen((GuiScreen)null);
            }
        }
    }

    public void handleMouseInput() throws IOException
    {
        super.handleMouseInput();
        int wheelDelta = Mouse.getEventDWheel();

        if (wheelDelta != 0)
        {
            if (wheelDelta > 1)
            {
                wheelDelta = 1;
            }

            if (wheelDelta < -1)
            {
                wheelDelta = -1;
            }

            if (!isShiftKeyDown())
            {
                wheelDelta *= 7;
            }

            this.mc.ingameGUI.getChatGUI().scroll(wheelDelta);
        }
    }

    boolean checkInt(int mouseX, int mouseY, int mouseButton)
    {
        if (mouseButton == 2)
        {
            chatText = chatText.equals("ZeroDay") ? "Chat" : "ZeroDay";
        }

        List<ChatLine> visibleLines = this.mc.ingameGUI.getChatGUI().drawnChatLines;

        if (!SelfDestruct.activeState && IRC.irC != null && !IRC.irC.mergeChannelsSetting.isActive())
        {
            visibleLines = new ArrayList<ChatLine>(visibleLines).stream().filter(GuiChat::checkChatLine).collect(Collectors.toList());
        }

        int chatHeightOffset = visibleLines.size() * 9;
        int tabIndex = 0;
        int tabY = this.height - 40 - chatHeightOffset;
        int xOffset = 0;

        for (String channelName : intentField)
        {
            String countSuffix = channelName.equals("Chat") || IRCChatHelper.connectedPropertiesExt == null
                ? ""
                : (channelName.equals("ZeroDay")
                    ? " (" + IRCChatHelper.connectedPropertiesExt.getAsInt4() + ")"
                    : " (" + IRCChatHelper.connectedPropertiesExt.getAsInt3() + ")");
            int tabWidth = countSuffix.isEmpty() ? 30 : 45;
            int tabX = 2 + tabIndex * 2 + xOffset;

            if (Render2DUtil.a_((float)tabX, (float)tabY, (float)tabWidth, 10.0F, mouseX, mouseY))
            {
                chatText = channelName;
                return true;
            }

            ++tabIndex;
            xOffset += tabWidth;
        }

        return false;
    }

    void handleAction()
    {
        int tabIndex = 0;
        List<ChatLine> visibleLines = this.mc.ingameGUI.getChatGUI().drawnChatLines;

        if (!SelfDestruct.activeState && IRC.irC != null && !IRC.irC.mergeChannelsSetting.isActive())
        {
            visibleLines = new ArrayList<ChatLine>(visibleLines).stream().filter(GuiChat::checkChatLine).collect(Collectors.toList());
        }

        int chatHeightOffset = visibleLines.size() * 9;
        int tabY = this.height - 40 - chatHeightOffset;
        int xOffset = 0;

        for (String channelName : intentField)
        {
            String countSuffix = channelName.equals("Chat") || IRCChatHelper.connectedPropertiesExt == null
                ? ""
                : (channelName.equals("ZeroDay")
                    ? " (" + IRCChatHelper.connectedPropertiesExt.getAsInt4() + ")"
                    : " (" + IRCChatHelper.connectedPropertiesExt.getAsInt3() + ")");
            int tabWidth = countSuffix.isEmpty() ? 30 : 45;
            int tabX = 2 + tabIndex * 2 + xOffset;
            boolean selected = chatText.equals(channelName);
            int fillColor = selected ? -1141969170 : 1962934272;
            int borderColor = selected ? -286331154 : 1962934272;
            ESP.handleDistance((double)tabX, (double)tabY, (double)(tabX + tabWidth), (double)(tabY + 10), 1.0D, fillColor, borderColor);
            String label = channelName + countSuffix;
            CustomFontRenderer fontRenderer = FontManager.customFontRenderer13;
            fontRenderer.resolveAngle5(label, (float)tabX + (float)tabWidth / 2.0F + 0.5F, (float)tabY + 3.5F, selected ? -56764 : -1);
            ++tabIndex;
            xOffset += tabWidth;
        }
    }

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException
    {
        if (Browser.guiBrowserShadowHelper != null)
        {
            Browser.guiBrowserShadowHelper.renderIndex(mouseX, mouseY, GuiRender2DUtilScreen$StateType.CLICK, mouseButton, ' ', 0);
        }

        if (GuiCustomGuiCustom.guiCustomGuiCustom.expanded2 && GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomGuiShaders != null)
        {
            GuiCustomGuiCustom.guiCustomGuiCustom.guiCustomGuiShaders.handleIndex4(
                (int)((double)mouseX * ZeroDayClient.computeObjectFromClass(CustomSky.class).resolutionSetting.getValue()),
                (int)((double)mouseY * ZeroDayClient.computeObjectFromClass(CustomSky.class).resolutionSetting.getValue()),
                mouseButton + 1
            );
        }

        if (mouseButton == 1)
        {
            for (GuiCustomAnimationTimer widgetTimer : GuiCustomWidget.entries2)
            {
                if (GuiRender2DUtilScreen.checkFloat2((float)widgetTimer.renderPos5, (float)widgetTimer.renderPos4, (float)widgetTimer.renderPos2, (float)widgetTimer.renderPos, mouseX, mouseY))
                {
                    GuiCustomWidget.entries2.remove(widgetTimer);
                }
            }
        }

        if (SelfdestructCommand.hasShowGUISetting || !this.checkInt(mouseX, mouseY, mouseButton))
        {
            if (mouseButton == 0)
            {
                IChatComponent ichatcomponent = this.mc.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());

                if (this.handleComponentClick(ichatcomponent))
                {
                    return;
                }

                if (RearViewMirror.activeState)
                {
                    int padding = 2;
                    int mirrorWidth = 160;
                    int mirrorHeight = 90;
                    int mirrorX = (int)(((RearViewMirror)ZeroDayClient.resolveModule("RearViewMirror")).rearViewMirrorSetting.getValue() - (double)(mirrorWidth / 2) + (double)padding);
                    int mirrorY = (int)(((RearViewMirror)ZeroDayClient.resolveModule("RearViewMirror")).numberSetting.getValue() + (double)padding);

                    if (mouseX >= mirrorX && mouseY >= mirrorY && mouseX <= mirrorX + mirrorWidth && mouseY <= mirrorY + mirrorHeight)
                    {
                        intValue = mouseX;
                        intValue5 = mouseY;
                        intValue2 = (int)((RearViewMirror)ZeroDayClient.resolveModule("RearViewMirror")).rearViewMirrorSetting.getValue();
                        intValue4 = (int)((RearViewMirror)ZeroDayClient.resolveModule("RearViewMirror")).numberSetting.getValue();
                        staticFlag2 = true;
                    }
                }

                ScaledResolution scaledResolution = new ScaledResolution(this.mc);

                if (mouseX >= GuiIngame.intValue2 - 2
                    && (float)mouseY >= (float)(scaledResolution.getScaledHeight() / 2) - (float)GuiIngame.intValue3 / 1.5F - (float)this.mc.fontRendererObj.FONT_HEIGHT - 1.0F + (float)GuiIngame.intValue
                    && mouseX <= scaledResolution.getScaledWidth()
                    && mouseY <= scaledResolution.getScaledHeight() / 2 + GuiIngame.intValue3 / 3 + GuiIngame.intValue)
                {
                    GuiIngame.intValue5 = mouseY;
                    GuiIngame.intValue6 = GuiIngame.intValue;
                    GuiIngame.staticFlag2 = true;
                }

                int keystrokesX = (int)((Keystrokes)ZeroDayClient.resolveModule("Keystrokes")).keystrokesSetting.getValue();
                int keystrokesY = (int)((Keystrokes)ZeroDayClient.resolveModule("Keystrokes")).numberSetting.getValue();

                if (mouseX >= keystrokesX && mouseY >= keystrokesY && mouseX <= keystrokesX + 100 && mouseY <= keystrokesY + 100)
                {
                    HudRenderer.offsetPx6 = mouseX;
                    HudRenderer.offsetPx8 = mouseY;
                    HudRenderer.offsetPx12 = keystrokesX;
                    HudRenderer.offsetPx21 = keystrokesY;
                    HudRenderer.activeState6 = true;
                }

                float armorX = (float)ZeroDayClient.hotbar.armorXSetting.getValue();
                float armorY = (float)ZeroDayClient.hotbar.armorYSetting.getValue();

                if ((float)mouseX >= armorX + (float)(HudRenderer.hudRendererGuiWidget.getIndex() / 2) + 9.0F
                    && (float)mouseY >= armorY + (float)(HudRenderer.hudRendererGuiWidget.getIndex2() - 56)
                    && (float)mouseX <= armorX + 80.0F + (float)(HudRenderer.hudRendererGuiWidget.getIndex() / 2) + 9.0F
                    && (float)mouseY <= armorY + 18.0F + (float)(HudRenderer.hudRendererGuiWidget.getIndex2() - 56))
                {
                    HudRenderer.offsetPx11 = mouseX;
                    HudRenderer.offsetPx9 = mouseY;
                    HudRenderer.offsetPx5 = (int)armorX;
                    HudRenderer.offsetPx17 = (int)armorY;
                    HudRenderer.activeState = true;
                }

                for (GuiCustomAnimationTimer widgetTimer : GuiCustomWidget.entries2)
                {
                    if (GuiRender2DUtilScreen.checkFloat2((float)widgetTimer.renderPos5, (float)widgetTimer.renderPos4, (float)widgetTimer.renderPos2, (float)widgetTimer.renderPos, mouseX, mouseY))
                    {
                        widgetTimer.offsetPx3 = mouseX;
                        widgetTimer.offsetPx4 = mouseY;
                        widgetTimer.offsetPx2 = (int)widgetTimer.renderPos5;
                        widgetTimer.offsetPx = (int)widgetTimer.renderPos4;
                        widgetTimer.expanded = true;
                    }
                }

                if (mouseX >= HudRenderer.offsetPx20 + (HudRenderer.hudRendererGuiWidget.getIndex() - 150)
                    && mouseY >= HudRenderer.offsetPx23
                        + HudRenderer.hudRendererGuiWidget.getIndex2()
                        - (FontManager.customFontRenderer20.getHeight() + 2)
                        - this.mc.thePlayer.getActivePotionEffects().size() * (FontManager.customFontRenderer20.getHeight() + 5)
                        - 14
                    && mouseX <= HudRenderer.offsetPx20 + HudRenderer.hudRendererGuiWidget.getIndex()
                    && mouseY <= HudRenderer.offsetPx23 + HudRenderer.hudRendererGuiWidget.getIndex2() - (FontManager.customFontRenderer20.getHeight() + 2) - 12)
                {
                    HudRenderer.offsetPx = mouseX;
                    HudRenderer.offsetPx14 = mouseY;
                    HudRenderer.offsetPx7 = HudRenderer.offsetPx20;
                    HudRenderer.offsetPx16 = HudRenderer.offsetPx23;
                    HudRenderer.activeState4 = true;
                }

                int radarX = (int)((Radar)ZeroDayClient.resolveModule("Radar")).numberSetting.getValue();
                int radarY = (int)((Radar)ZeroDayClient.resolveModule("Radar")).numberSetting2.getValue();

                if (mouseX >= radarX && mouseY >= radarY && mouseX <= radarX + 145 && mouseY <= radarY + 145)
                {
                    Radar.count = mouseX;
                    Radar.count3 = mouseY;
                    Radar.count4 = radarX;
                    Radar.count2 = radarY;
                    Radar.activeState2 = true;
                }
            }
            else if (mouseButton == 1)
            {
                if (mouseX >= HudRenderer.offsetPx20 + (HudRenderer.hudRendererGuiWidget.getIndex() - 150)
                    && mouseY >= HudRenderer.offsetPx23
                        + HudRenderer.hudRendererGuiWidget.getIndex2()
                        - (FontManager.customFontRenderer20.getHeight() + 2)
                        - this.mc.thePlayer.getActivePotionEffects().size() * (FontManager.customFontRenderer20.getHeight() + 5)
                        - 14
                    && mouseX <= HudRenderer.offsetPx20 + HudRenderer.hudRendererGuiWidget.getIndex()
                    && mouseY <= HudRenderer.offsetPx23 + HudRenderer.hudRendererGuiWidget.getIndex2() - (FontManager.customFontRenderer20.getHeight() + 2) - 12)
                {
                    HudRenderer.offsetPx20 = 0;
                    HudRenderer.offsetPx23 = 0;
                }
            }

            this.inputField.mouseClicked(mouseX, mouseY, mouseButton);
            super.mouseClicked(mouseX, mouseY, mouseButton);
        }
    }

    public void mouseReleased(int mouseX, int mouseY, int state)
    {
        if (Browser.guiBrowserShadowHelper != null)
        {
            Browser.guiBrowserShadowHelper.renderIndex(mouseX, mouseY, GuiRender2DUtilScreen$StateType.RELEASE, state, ' ', 0);
        }

        if (state == 0)
        {
            if (RearViewMirror.activeState)
            {
                staticFlag2 = false;
            }

            GuiIngame.staticFlag2 = false;
            HudRenderer.activeState6 = false;
            HudRenderer.activeState = false;
            HudRenderer.activeState4 = false;
            Radar.activeState2 = false;

            for (GuiCustomAnimationTimer widgetTimer : GuiCustomWidget.entries2)
            {
                widgetTimer.expanded = false;
            }
        }
    }

    protected void setText(String newChatText, boolean shouldOverwrite)
    {
        if (shouldOverwrite)
        {
            this.inputField.setText(newChatText);
        }
        else
        {
            this.inputField.writeText(newChatText);
        }
    }

    public void autocompletePlayerNames()
    {
        if (this.playerNamesFound)
        {
            this.inputField.deleteFromCursor(this.inputField.computeIntFromInt(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());

            if (this.autocompleteIndex >= this.foundPlayerNames.size())
            {
                this.autocompleteIndex = 0;
            }
        }
        else
        {
            int wordStart = this.inputField.computeIntFromInt(-1, this.inputField.getCursorPosition(), false);
            this.foundPlayerNames.clear();
            this.autocompleteIndex = 0;
            String currentWord = this.inputField.getText().substring(wordStart).toLowerCase();
            String beforeCursor = this.inputField.getText().substring(0, this.inputField.getCursorPosition());
            this.sendAutocompleteRequest(beforeCursor, currentWord);

            if (this.foundPlayerNames.isEmpty())
            {
                return;
            }

            this.playerNamesFound = true;
            this.inputField.deleteFromCursor(wordStart - this.inputField.getCursorPosition());
        }

        if (this.foundPlayerNames.size() > 1)
        {
            StringBuilder stringbuilder = new StringBuilder();

            for (String playerName : this.foundPlayerNames)
            {
                if (stringbuilder.length() > 0)
                {
                    stringbuilder.append(", ");
                }

                stringbuilder.append(playerName);
            }

            this.mc.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(stringbuilder.toString()), 1);
        }

        this.inputField.writeText(this.foundPlayerNames.get(this.autocompleteIndex++));
    }

    private void sendAutocompleteRequest(String beforeCursor, String currentWord)
    {
        if (beforeCursor.length() >= 1)
        {
            BlockPos blockpos = null;

            if (this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK)
            {
                blockpos = this.mc.objectMouseOver.getBlockPos();
            }

            this.mc.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete(beforeCursor, blockpos));
            this.waitingOnAutocomplete = true;
        }
    }

    public void getSentHistory(int msgPos)
    {
        int newCursor = this.sentHistoryCursor + msgPos;
        int sentCount = this.mc.ingameGUI.getChatGUI().getSentMessages().size();
        newCursor = MathHelper.clamp_int(newCursor, 0, sentCount);

        if (newCursor != this.sentHistoryCursor)
        {
            if (newCursor == sentCount)
            {
                this.sentHistoryCursor = sentCount;
                this.inputField.setText(this.historyBuffer);
            }
            else
            {
                if (this.sentHistoryCursor == sentCount)
                {
                    this.historyBuffer = this.inputField.getText();
                }

                this.inputField.setText(this.mc.ingameGUI.getChatGUI().getSentMessages().get(newCursor));
                this.sentHistoryCursor = newCursor;
            }
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        if (GuiClientScreenGui.guiClientSubScreen != null)
        {
            GuiClientScreenGui.guiClientSubScreen.drawScreen(mouseX, mouseY, partialTicks);
        }

        intValue3 = mouseX;
        intValue6 = mouseY;

        if (RearViewMirror.activeState && staticFlag2)
        {
            ((RearViewMirror)ZeroDayClient.resolveModule("RearViewMirror")).rearViewMirrorSetting.setValue((double)(intValue2 + mouseX - intValue));
            ((RearViewMirror)ZeroDayClient.resolveModule("RearViewMirror")).numberSetting.setValue((double)(intValue4 + mouseY - intValue5));
        }

        if (GuiIngame.staticFlag2)
        {
            GuiIngame.intValue = GuiIngame.intValue6 + mouseY - GuiIngame.intValue5;
        }

        if (HudRenderer.activeState6)
        {
            ((Keystrokes)ZeroDayClient.resolveModule("Keystrokes")).numberSetting.setValue((double)(HudRenderer.offsetPx21 + mouseY - HudRenderer.offsetPx8));
            ((Keystrokes)ZeroDayClient.resolveModule("Keystrokes")).keystrokesSetting.setValue((double)(HudRenderer.offsetPx12 + mouseX - HudRenderer.offsetPx6));
        }

        if (HudRenderer.activeState)
        {
            ZeroDayClient.hotbar.armorYSetting.setValue((double)(HudRenderer.offsetPx17 + mouseY - HudRenderer.offsetPx9));
            ZeroDayClient.hotbar.armorXSetting.setValue((double)(HudRenderer.offsetPx5 + mouseX - HudRenderer.offsetPx11));
        }

        for (GuiCustomAnimationTimer widgetTimer : GuiCustomWidget.entries2)
        {
            if (widgetTimer.expanded)
            {
                widgetTimer.renderPos5 = (float)(widgetTimer.offsetPx2 + mouseX - widgetTimer.offsetPx3);
                widgetTimer.renderPos4 = (float)(widgetTimer.offsetPx + mouseY - widgetTimer.offsetPx4);
            }
        }

        if (HudRenderer.activeState4)
        {
            HudRenderer.offsetPx23 = HudRenderer.offsetPx16 + mouseY - HudRenderer.offsetPx14;
            HudRenderer.offsetPx20 = HudRenderer.offsetPx7 + mouseX - HudRenderer.offsetPx;
        }

        if (Radar.activeState2)
        {
            ((Radar)ZeroDayClient.resolveModule("Radar")).numberSetting2.setValue((double)(Radar.count2 + mouseY - Radar.count3));
            ((Radar)ZeroDayClient.resolveModule("Radar")).numberSetting.setValue((double)(Radar.count4 + mouseX - Radar.count));
        }

        float armorX = (float)ZeroDayClient.hotbar.armorXSetting.getValue();
        float armorY = (float)ZeroDayClient.hotbar.armorYSetting.getValue();

        if ((float)mouseX >= armorX + (float)(HudRenderer.hudRendererGuiWidget.getIndex() / 2) + 9.0F
            && (float)mouseY >= armorY + (float)(HudRenderer.hudRendererGuiWidget.getIndex2() - 56)
            && (float)mouseX <= armorX + 80.0F + (float)(HudRenderer.hudRendererGuiWidget.getIndex() / 2) + 9.0F
            && (float)mouseY <= armorY + 18.0F + (float)(HudRenderer.hudRendererGuiWidget.getIndex2() - 56))
        {
            Gui.processDouble9(
                (double)(armorX + (float)(HudRenderer.hudRendererGuiWidget.getIndex() / 2 + 9)),
                (double)(armorY + (float)(HudRenderer.hudRendererGuiWidget.getIndex2() - 56)),
                (double)(armorX + 80.0F + (float)(HudRenderer.hudRendererGuiWidget.getIndex() / 2 + 9)),
                (double)(armorY + 18.0F + (float)(HudRenderer.hudRendererGuiWidget.getIndex2() - 56)),
                1090453504
            );
        }

        if (mouseX >= HudRenderer.offsetPx20 + (HudRenderer.hudRendererGuiWidget.getIndex() - 150)
            && mouseY >= HudRenderer.offsetPx23
                + HudRenderer.hudRendererGuiWidget.getIndex2()
                - (FontManager.customFontRenderer20.getHeight() + 2)
                - this.mc.thePlayer.getActivePotionEffects().size() * (FontManager.customFontRenderer20.getHeight() + 5)
                - 14
            && mouseX <= HudRenderer.offsetPx20 + HudRenderer.hudRendererGuiWidget.getIndex()
            && mouseY <= HudRenderer.offsetPx23 + HudRenderer.hudRendererGuiWidget.getIndex2() - (FontManager.customFontRenderer20.getHeight() + 2) - 12)
        {
            Gui.processDouble9(
                (double)(HudRenderer.offsetPx20 + (HudRenderer.hudRendererGuiWidget.getIndex() - 150)),
                (double)(HudRenderer.offsetPx23
                    + HudRenderer.hudRendererGuiWidget.getIndex2()
                    - (FontManager.customFontRenderer20.getHeight() + 2)
                    - this.mc.thePlayer.getActivePotionEffects().size() * (FontManager.customFontRenderer20.getHeight() + 5)
                    - 14),
                (double)(HudRenderer.offsetPx20 + HudRenderer.hudRendererGuiWidget.getIndex()),
                (double)(HudRenderer.offsetPx23 + HudRenderer.hudRendererGuiWidget.getIndex2() - (FontManager.customFontRenderer20.getHeight() + 2) - 12),
                1090453504
            );
        }

        processDouble9(
            2.0D,
            (double)((float)(this.height - 14) + (!SelfdestructCommand.hasShowGUISetting ? 12.0F - animationTimer.getOutput() * 12.0F : 0.0F)),
            (double)(this.width - 2 - 14),
            (double)(this.height - 2),
            Integer.MIN_VALUE
        );
        this.inputField.drawTextBox();
        IChatComponent ichatcomponent = this.mc.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());

        if (ichatcomponent != null && ichatcomponent.getChatStyle().getChatHoverEvent() != null)
        {
            this.handleComponentHover(ichatcomponent, mouseX, mouseY);
        }

        if (!SelfdestructCommand.hasShowGUISetting)
        {
            this.handleAction();
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    public void onAutocompleteResponse(String[] autocompleteOptions)
    {
        if (this.waitingOnAutocomplete)
        {
            this.playerNamesFound = false;
            this.foundPlayerNames.clear();

            for (String option : autocompleteOptions)
            {
                if (option.length() > 0)
                {
                    this.foundPlayerNames.add(option);
                }
            }

            String currentWord = this.inputField.getText().substring(this.inputField.computeIntFromInt(-1, this.inputField.getCursorPosition(), false));
            String commonPrefix = StringUtils.getCommonPrefix(autocompleteOptions);

            if (commonPrefix.length() > 0 && !currentWord.equalsIgnoreCase(commonPrefix))
            {
                this.inputField.deleteFromCursor(this.inputField.computeIntFromInt(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());
                this.inputField.writeText(commonPrefix);
            }
            else if (this.foundPlayerNames.size() > 0)
            {
                this.playerNamesFound = true;
                this.autocompletePlayerNames();
            }
        }
    }

    public boolean doesGuiPauseGame()
    {
        return false;
    }
}
