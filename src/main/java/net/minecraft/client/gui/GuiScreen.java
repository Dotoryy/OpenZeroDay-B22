package net.minecraft.client.gui;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.widget.GuiCheckboxButton;
import intent.zeroday.ui.component.GreenWidget;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityList;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.HoverEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import tv.twitch.chat.ChatUserInfo;

public abstract class GuiScreen extends Gui implements GuiYesNoCallback
{
    private static final Logger LOGGER = LogManager.getLogger();
    private static final Set<String> PROTOCOLS = Sets.newHashSet(new String[] {"http", "https"});
    private static final Splitter NEWLINE_SPLITTER = Splitter.on('\n');
    public Minecraft mc;
    public RenderItem itemRender;
    public int width;
    public int height;
    public List<GuiButton> buttonList = Lists.<GuiButton>newArrayList();
    public List<GuiLabel> labelList = Lists.<GuiLabel>newArrayList();
    protected List<GreenWidget> greenWidgetList = Lists.<GreenWidget>newArrayList();
    public List<GuiCheckboxButton> itemList9 = Lists.<GuiCheckboxButton>newArrayList();
    public boolean allowUserInput;
    public FontRenderer fontRendererObj;
    private GuiButton selectedButton;
    private GreenWidget greenWidget;
    private GuiCheckboxButton guiCheckboxButton4;
    public int intValue24;
    public long lastMouseEvent;
    public int intValue25;
    private URI clickedLinkURI;
    public static int intValue26;

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        for (int buttonIndex = 0; buttonIndex < this.buttonList.size(); ++buttonIndex)
        {
            this.buttonList.get(buttonIndex).drawButton(this.mc, mouseX, mouseY);
        }

        for (int widgetIndex = 0; widgetIndex < this.greenWidgetList.size(); ++widgetIndex)
        {
            this.greenWidgetList.get(widgetIndex).renderMinecraft(this.mc, mouseX, mouseY);
        }

        for (int checkboxIndex = 0; checkboxIndex < this.itemList9.size(); ++checkboxIndex)
        {
            this.itemList9.get(checkboxIndex).renderMinecraft(this.mc, mouseX, mouseY);
        }

        for (int labelIndex = 0; labelIndex < this.labelList.size(); ++labelIndex)
        {
            this.labelList.get(labelIndex).drawLabel(this.mc, mouseX, mouseY);
        }
    }

    public void keyTyped(char typedChar, int keyCode) throws IOException
    {
        if (keyCode == 1)
        {
            this.mc.displayGuiScreen((GuiScreen)null);

            if (this.mc.currentScreen == null)
            {
                this.mc.setIngameFocus();
            }
        }
    }

    public static String getClipboardString()
    {
        try
        {
            Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents((Object)null);

            if (transferable != null && transferable.isDataFlavorSupported(DataFlavor.stringFlavor))
            {
                return (String)transferable.getTransferData(DataFlavor.stringFlavor);
            }
        }
        catch (Exception ignored)
        {
        }

        return "";
    }

    public static void setClipboardString(String copyText)
    {
        if (!StringUtils.isEmpty(copyText))
        {
            try
            {
                StringSelection stringselection = new StringSelection(copyText);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection, (ClipboardOwner)null);
            }
            catch (Exception ignored)
            {
            }
        }
    }

    public void renderToolTip(ItemStack stack, int x, int y)
    {
        List<String> list = stack.getTooltip(this.mc.thePlayer, this.mc.gameSettings.advancedItemTooltips);

        for (int lineIndex = 0; lineIndex < list.size(); ++lineIndex)
        {
            if (lineIndex == 0)
            {
                list.set(lineIndex, stack.getRarity().rarityColor + list.get(lineIndex));
            }
            else
            {
                list.set(lineIndex, EnumChatFormatting.GRAY + list.get(lineIndex));
            }
        }

        this.drawHoveringText(list, x, y);
    }

    public void drawCreativeTabHoveringText(String tabName, int mouseX, int mouseY)
    {
        this.drawHoveringText(Arrays.<String>asList(new String[] {tabName}), mouseX, mouseY);
    }

    public void drawHoveringText(List<String> textLines, int x, int y)
    {
        if (!textLines.isEmpty())
        {
            GlStateManager.disableRescaleNormal();
            RenderHelper.disableStandardItemLighting();
            GlStateManager.disableLighting();
            GlStateManager.disableDepth();
            int maxLineWidth = 0;

            for (String line : textLines)
            {
                int lineWidth = this.fontRendererObj.getStringWidth(line);

                if (lineWidth > maxLineWidth)
                {
                    maxLineWidth = lineWidth;
                }
            }

            int boxX = x + 12;
            int boxY = y - 12;
            int boxHeight = 8;

            if (textLines.size() > 1)
            {
                boxHeight += 2 + (textLines.size() - 1) * 10;
            }

            if (boxX + maxLineWidth > this.width)
            {
                boxX -= 28 + maxLineWidth;
            }

            if (boxY + boxHeight + 6 > this.height)
            {
                boxY = this.height - boxHeight - 6;
            }

            this.zLevel = 300.0F;
            this.itemRender.zLevel = 300.0F;
            int bgColor = -267386864;
            this.drawGradientRect(boxX - 3, boxY - 4, boxX + maxLineWidth + 3, boxY - 3, bgColor, bgColor);
            this.drawGradientRect(boxX - 3, boxY + boxHeight + 3, boxX + maxLineWidth + 3, boxY + boxHeight + 4, bgColor, bgColor);
            this.drawGradientRect(boxX - 3, boxY - 3, boxX + maxLineWidth + 3, boxY + boxHeight + 3, bgColor, bgColor);
            this.drawGradientRect(boxX - 4, boxY - 3, boxX - 3, boxY + boxHeight + 3, bgColor, bgColor);
            this.drawGradientRect(boxX + maxLineWidth + 3, boxY - 3, boxX + maxLineWidth + 4, boxY + boxHeight + 3, bgColor, bgColor);
            int borderStart = 1347420415;
            int borderEnd = (borderStart & 16711422) >> 1 | borderStart & -16777216;
            this.drawGradientRect(boxX - 3, boxY - 3 + 1, boxX - 3 + 1, boxY + boxHeight + 3 - 1, borderStart, borderEnd);
            this.drawGradientRect(boxX + maxLineWidth + 2, boxY - 3 + 1, boxX + maxLineWidth + 3, boxY + boxHeight + 3 - 1, borderStart, borderEnd);
            this.drawGradientRect(boxX - 3, boxY - 3, boxX + maxLineWidth + 3, boxY - 3 + 1, borderStart, borderStart);
            this.drawGradientRect(boxX - 3, boxY + boxHeight + 2, boxX + maxLineWidth + 3, boxY + boxHeight + 3, borderEnd, borderEnd);

            for (int lineIdx = 0; lineIdx < textLines.size(); ++lineIdx)
            {
                String lineText = textLines.get(lineIdx);
                this.fontRendererObj.drawStringWithShadow(lineText, (float)boxX, (float)boxY, -1);

                if (lineIdx == 0)
                {
                    boxY += 2;
                }

                boxY += 10;
            }

            this.zLevel = 0.0F;
            this.itemRender.zLevel = 0.0F;
            GlStateManager.enableLighting();
            GlStateManager.enableDepth();
            RenderHelper.enableStandardItemLighting();
            GlStateManager.enableRescaleNormal();
        }
    }

    protected void handleComponentHover(IChatComponent component, int x, int y)
    {
        if (component != null && component.getChatStyle().getChatHoverEvent() != null)
        {
            HoverEvent hoverevent = component.getChatStyle().getChatHoverEvent();

            if (hoverevent.getAction() == HoverEvent.Action.SHOW_ITEM)
            {
                ItemStack itemstack = null;

                try
                {
                    NBTBase nbtbase = JsonToNBT.getTagFromJson(hoverevent.getValue().getUnformattedText());

                    if (nbtbase instanceof NBTTagCompound)
                    {
                        itemstack = ItemStack.loadItemStackFromNBT((NBTTagCompound)nbtbase);
                    }
                }
                catch (NBTException ignored)
                {
                }

                if (itemstack != null)
                {
                    this.renderToolTip(itemstack, x, y);
                }
                else
                {
                    this.drawCreativeTabHoveringText(EnumChatFormatting.RED + "Invalid Item!", x, y);
                }
            }
            else if (hoverevent.getAction() == HoverEvent.Action.SHOW_ENTITY)
            {
                if (this.mc.gameSettings.advancedItemTooltips)
                {
                    try
                    {
                        NBTBase nbtbase1 = JsonToNBT.getTagFromJson(hoverevent.getValue().getUnformattedText());

                        if (nbtbase1 instanceof NBTTagCompound)
                        {
                            List<String> entityLines = Lists.<String>newArrayList();
                            NBTTagCompound nbttagcompound = (NBTTagCompound)nbtbase1;
                            entityLines.add(nbttagcompound.getString("name"));

                            if (nbttagcompound.hasKey("type", 8))
                            {
                                String entityType = nbttagcompound.getString("type");
                                entityLines.add("Type: " + entityType + " (" + EntityList.getIDFromString(entityType) + ")");
                            }

                            entityLines.add(nbttagcompound.getString("id"));
                            this.drawHoveringText(entityLines, x, y);
                        }
                        else
                        {
                            this.drawCreativeTabHoveringText(EnumChatFormatting.RED + "Invalid Entity!", x, y);
                        }
                    }
                    catch (NBTException nbtexception)
                    {
                        this.drawCreativeTabHoveringText(EnumChatFormatting.RED + "Invalid Entity!", x, y);
                    }
                }
            }
            else if (hoverevent.getAction() == HoverEvent.Action.SHOW_TEXT)
            {
                this.drawHoveringText(NEWLINE_SPLITTER.splitToList(hoverevent.getValue().getFormattedText()), x, y);
            }
            else if (hoverevent.getAction() == HoverEvent.Action.SHOW_ACHIEVEMENT)
            {
                StatBase statbase = StatList.getOneShotStat(hoverevent.getValue().getUnformattedText());

                if (statbase != null)
                {
                    IChatComponent ichatcomponent = statbase.getStatName();
                    IChatComponent ichatcomponent1 = new ChatComponentTranslation("stats.tooltip.type." + (statbase.isAchievement() ? "achievement" : "statistic"), new Object[0]);
                    ichatcomponent1.getChatStyle().setItalic(Boolean.valueOf(true));
                    String description = statbase instanceof Achievement ? ((Achievement)statbase).getDescription() : null;
                    List<String> statLines = Lists.newArrayList(new String[] {ichatcomponent.getFormattedText(), ichatcomponent1.getFormattedText()});

                    if (description != null)
                    {
                        statLines.addAll(this.fontRendererObj.listFormattedStringToWidth(description, 150));
                    }

                    this.drawHoveringText(statLines, x, y);
                }
                else
                {
                    this.drawCreativeTabHoveringText(EnumChatFormatting.RED + "Invalid statistic/achievement!", x, y);
                }
            }

            GlStateManager.disableLighting();
        }
    }

    protected void setText(String newChatText, boolean shouldOverwrite)
    {
    }

    protected boolean handleComponentClick(IChatComponent component)
    {
        if (component == null)
        {
            return false;
        }
        else
        {
            ClickEvent clickevent = component.getChatStyle().getChatClickEvent();

            if (isShiftKeyDown())
            {
                if (component.getChatStyle().getInsertion() != null)
                {
                    this.setText(component.getChatStyle().getInsertion(), false);
                }
            }
            else if (clickevent != null)
            {
                if (clickevent.getAction() == ClickEvent.Action.OPEN_URL)
                {
                    if (!this.mc.gameSettings.chatLinks)
                    {
                        return false;
                    }

                    try
                    {
                        URI uri = new URI(clickevent.getValue());
                        String scheme = uri.getScheme();

                        if (scheme == null)
                        {
                            throw new URISyntaxException(clickevent.getValue(), "Missing protocol");
                        }

                        if (!PROTOCOLS.contains(scheme.toLowerCase()))
                        {
                            throw new URISyntaxException(clickevent.getValue(), "Unsupported protocol: " + scheme.toLowerCase());
                        }

                        if (this.mc.gameSettings.chatLinksPrompt)
                        {
                            this.clickedLinkURI = uri;
                            this.mc.displayGuiScreen(new GuiConfirmOpenLink(this, clickevent.getValue(), 31102009, false));
                        }
                        else
                        {
                            this.openWebLink(uri);
                        }
                    }
                    catch (URISyntaxException urisyntaxexception)
                    {
                        LOGGER.error("Can\'t open url for " + clickevent, urisyntaxexception);
                    }
                }
                else if (clickevent.getAction() == ClickEvent.Action.OPEN_FILE)
                {
                    URI fileUri = (new File(clickevent.getValue())).toURI();
                    this.openWebLink(fileUri);
                }
                else if (clickevent.getAction() == ClickEvent.Action.SUGGEST_COMMAND)
                {
                    this.setText(clickevent.getValue(), true);
                }
                else if (clickevent.getAction() == ClickEvent.Action.RUN_COMMAND)
                {
                    String previousChannel = GuiChat.chatText;
                    GuiChat.setChatText("Chat");
                    this.sendChatMessage(clickevent.getValue(), false);
                    GuiChat.setChatText(previousChannel);
                }
                else if (clickevent.getAction() == ClickEvent.Action.TWITCH_USER_INFO)
                {
                    ChatUserInfo chatuserinfo = this.mc.getTwitchStream().computeChatUserInfoFromString(clickevent.getValue());

                    if (chatuserinfo != null)
                    {
                        this.mc.displayGuiScreen(new GuiTwitchUserMode(this.mc.getTwitchStream(), chatuserinfo));
                    }
                    else
                    {
                        LOGGER.error("Tried to handle twitch user but couldn\'t find them!");
                    }
                }
                else
                {
                    LOGGER.error("Don\'t know how to handle " + clickevent);
                }

                return true;
            }

            return false;
        }
    }

    public void sendChatMessage(String msg)
    {
        this.sendChatMessage(msg, true);
    }

    public void sendChatMessage(String msg, boolean addToChat)
    {
        if (addToChat)
        {
            this.mc.ingameGUI.getChatGUI().addToSentMessages(msg);
        }

        this.mc.thePlayer.sendChatMessage(msg);
    }

    public void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException
    {
        if (mouseButton == 0)
        {
            for (int buttonIndex = 0; buttonIndex < this.buttonList.size(); ++buttonIndex)
            {
                GuiButton guibutton = this.buttonList.get(buttonIndex);

                if (guibutton.mousePressed(this.mc, mouseX, mouseY))
                {
                    this.selectedButton = guibutton;
                    guibutton.playPressSound(this.mc.getSoundHandler());
                    this.actionPerformed(guibutton);
                }
            }

            for (int widgetIndex = 0; widgetIndex < this.greenWidgetList.size(); ++widgetIndex)
            {
                GreenWidget widget = this.greenWidgetList.get(widgetIndex);

                if (widget.canAcceptMinecraft(this.mc, mouseX, mouseY))
                {
                    this.greenWidget = widget;
                    widget.updateSoundHandler(this.mc.getSoundHandler());
                    this.applyGreenWidget(widget);
                }
            }

            for (int checkboxIndex = 0; checkboxIndex < this.itemList9.size(); ++checkboxIndex)
            {
                GuiCheckboxButton checkbox = this.itemList9.get(checkboxIndex);

                if (checkbox.canAcceptMinecraft(this.mc, mouseX, mouseY))
                {
                    this.guiCheckboxButton4 = checkbox;
                    checkbox.updateSoundHandler(this.mc.getSoundHandler());
                    this.applyGuiCheckboxButton(checkbox);
                }
            }
        }
    }

    public void mouseReleased(int mouseX, int mouseY, int state)
    {
        if (this.selectedButton != null && state == 0)
        {
            this.selectedButton.mouseReleased(mouseX, mouseY);
            this.selectedButton = null;
        }

        if (this.greenWidget != null && state == 0)
        {
            this.greenWidget.handleIndex2(mouseX, mouseY);
            this.greenWidget = null;
        }

        if (this.guiCheckboxButton4 != null && state == 0)
        {
            this.guiCheckboxButton4.handleIndex(mouseX, mouseY);
            this.guiCheckboxButton4 = null;
        }
    }

    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick)
    {
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
    }

    protected void applyGreenWidget(GreenWidget widget) throws IOException
    {
    }

    protected void applyGuiCheckboxButton(GuiCheckboxButton checkbox) throws IOException
    {
        checkbox.expanded = !checkbox.expanded;
    }

    public void setWorldAndResolution(Minecraft mc, int width, int height)
    {
        this.mc = mc;
        this.itemRender = mc.getRenderItem();
        this.fontRendererObj = mc.fontRendererObj;
        this.width = width;
        this.height = height;
        this.buttonList.clear();
        this.greenWidgetList.clear();
        this.labelList.clear();
        this.initGui();
    }

    public void setGuiSize(int w, int h)
    {
        this.width = w;
        this.height = h;
    }

    public void a(int w, int h)
    {
        this.width = w;
        this.height = h;
    }

    public void initGui()
    {
    }

    public void handleInput() throws IOException
    {
        if (Mouse.isCreated())
        {
            while (Mouse.next())
            {
                this.handleMouseInput();
            }
        }

        if (Keyboard.isCreated())
        {
            while (Keyboard.next())
            {
                this.handleKeyboardInput();
            }
        }
    }

    public void handleMouseInput() throws IOException
    {
        int mouseX = Mouse.getEventX() * this.width / this.mc.displayWidth;
        int mouseY = this.height - Mouse.getEventY() * this.height / this.mc.displayHeight - 1;
        int eventBtn = Mouse.getEventButton();
        intValue26 += Mouse.getEventDWheel();

        if (Mouse.getEventButtonState())
        {
            if (this.mc.gameSettings.touchscreen && this.intValue25++ > 0)
            {
                return;
            }

            this.intValue24 = eventBtn;
            this.lastMouseEvent = Minecraft.getSystemTime();
            this.mouseClicked(mouseX, mouseY, this.intValue24);
        }
        else if (eventBtn != -1)
        {
            if (this.mc.gameSettings.touchscreen && --this.intValue25 > 0)
            {
                return;
            }

            this.intValue24 = -1;
            this.mouseReleased(mouseX, mouseY, eventBtn);
        }
        else if (this.intValue24 != -1 && this.lastMouseEvent > 0L)
        {
            long elapsed = Minecraft.getSystemTime() - this.lastMouseEvent;
            this.mouseClickMove(mouseX, mouseY, this.intValue24, elapsed);
        }
    }

    public void processFlag(boolean buttonState, int unusedX, int unusedY) throws IOException
    {
        int mouseX = Mouse.getEventX() * this.width / this.mc.displayWidth;
        int mouseY = this.height - Mouse.getEventY() * this.height / this.mc.displayHeight - 1;
        int eventBtn = Mouse.getEventButton();

        if (buttonState)
        {
            if (this.mc.gameSettings.touchscreen && this.intValue25++ > 0)
            {
                return;
            }

            this.intValue24 = eventBtn;
            this.lastMouseEvent = Minecraft.getSystemTime();
            this.mouseClicked(mouseX, mouseY, this.intValue24);
        }
        else if (eventBtn != -1)
        {
            if (this.mc.gameSettings.touchscreen && --this.intValue25 > 0)
            {
                return;
            }

            this.intValue24 = -1;
            this.mouseReleased(mouseX, mouseY, eventBtn);
        }
        else if (this.intValue24 != -1 && this.lastMouseEvent > 0L)
        {
            long elapsed = Minecraft.getSystemTime() - this.lastMouseEvent;
            this.mouseClickMove(mouseX, mouseY, this.intValue24, elapsed);
        }
    }

    public void handleKeyboardInput() throws IOException
    {
        if (Keyboard.getEventKeyState())
        {
            this.keyTyped(Keyboard.getEventCharacter(), Keyboard.getEventKey());
        }

        this.mc.dispatchKeypresses();
    }

    public void updateScreen()
    {
    }

    public void onGuiClosed()
    {
    }

    public void drawDefaultBackground()
    {
        this.drawWorldBackground(0);
    }

    public void drawWorldBackground(int tint)
    {
        if (this.mc.theWorld != null)
        {
            this.drawGradientRect(0, 0, this.width, this.height, -1072689136, -804253680);
        }
        else
        {
            this.drawBackground(tint);
        }
    }

    public void drawBackground(int tint)
    {
        GlStateManager.disableLighting();
        GlStateManager.disableFog();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldrenderer = tessellator.getWorldRenderer();
        this.mc.getTextureManager().bindTexture(optionsBackground);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
        worldrenderer.pos(0.0D, (double)this.height, 0.0D).tex(0.0D, (double)((float)this.height / 32.0F + (float)tint)).color(64, 64, 64, 255).endVertex();
        worldrenderer.pos((double)this.width, (double)this.height, 0.0D).tex((double)((float)this.width / 32.0F), (double)((float)this.height / 32.0F + (float)tint)).color(64, 64, 64, 255).endVertex();
        worldrenderer.pos((double)this.width, 0.0D, 0.0D).tex((double)((float)this.width / 32.0F), (double)tint).color(64, 64, 64, 255).endVertex();
        worldrenderer.pos(0.0D, 0.0D, 0.0D).tex(0.0D, (double)tint).color(64, 64, 64, 255).endVertex();
        tessellator.draw();
    }

    public void applyLong5()
    {
        this.processInt11(0);
    }

    public void applyLong6()
    {
        this.processInt10(0);
    }

    public void processInt10(int tint)
    {
        ScaledResolution scaledResolution = new ScaledResolution(this.mc);
        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/background.png"));
        Gui.processDouble10(0.0D, 0.0D, 0.0D, 0.0D, (double)scaledResolution.getScaledWidth(), (double)scaledResolution.getScaledHeight(), (double)scaledResolution.getScaledWidth(), (double)scaledResolution.getScaledHeight());
    }

    public void processInt11(int tint)
    {
        ScaledResolution scaledResolution = new ScaledResolution(this.mc);
        this.mc.getTextureManager().bindTexture(new ResourceLocation("ZeroDay/background.png"));
        Gui.processDouble10(0.0D, 0.0D, 0.0D, 0.0D, (double)scaledResolution.getScaledWidth(), (double)scaledResolution.getScaledHeight(), (double)scaledResolution.getScaledWidth(), (double)scaledResolution.getScaledHeight());
    }

    public void processFloat(float partialTicks)
    {
    }

    public void processFloat2(float partialTicks)
    {
        if (!(this instanceof GuiMainMenu))
        {
            GuiMainMenu.initializingBrowserField = true;
        }

        for (GuiButton button : this.buttonList)
        {
            button.applyFloat2(partialTicks);
        }
    }

    public static void processFloat4(float x, float y, float scale)
    {
        GlStateManager.translate(x, y, 0.0F);
        GlStateManager.scale(scale, scale, 1.0F);
        GlStateManager.translate(-x, -y, 0.0F);
    }

    public static void processFloat5(float x, float y, float scale)
    {
        GlStateManager.translate(x, y, 0.0F);
        GlStateManager.scale(1.0F / scale, 1.0F / scale, 1.0F);
        GlStateManager.translate(-x, -y, 0.0F);
    }

    public boolean checkFloat(float left, float top, float right, float bottom, int mouseX, int mouseY)
    {
        return (float)mouseX >= left && (float)mouseY >= top && (float)mouseX < right && (float)mouseY < bottom;
    }

    public static boolean checkFloat2(float x, float y, float width, float height, int mouseX, int mouseY)
    {
        return (float)mouseX >= x && (float)mouseY >= y && (float)mouseX < x + width && (float)mouseY < y + height;
    }

    public boolean checkString2(String text, float x, float y, int mouseX, int mouseY)
    {
        return (float)mouseX >= x
            && (float)mouseY >= y
            && (float)mouseX < (float)FontManager.customFontRenderer15.resolveIndex4(text) + x
            && (float)mouseY < (float)FontManager.customFontRenderer15.getHeight() + y;
    }

    public boolean checkCustomFontRenderer(CustomFontRenderer fontRenderer, String text, float x, float y, int mouseX, int mouseY)
    {
        return (float)mouseX >= x
            && (float)mouseY >= y
            && (float)mouseX < (float)fontRenderer.getStringWidth(text) + x
            && (float)mouseY < (float)fontRenderer.getHeight() + y;
    }

    public boolean doesGuiPauseGame()
    {
        return true;
    }

    public void confirmClicked(boolean result, int id)
    {
        if (id == 31102009)
        {
            if (result)
            {
                this.openWebLink(this.clickedLinkURI);
            }

            this.clickedLinkURI = null;
            this.mc.displayGuiScreen(this);
        }
    }

    private void openWebLink(URI url)
    {
        try
        {
            Class<?> desktopClass = Class.forName("java.awt.Desktop");
            Object desktop = desktopClass.getMethod("getDesktop", new Class[0]).invoke((Object)null, new Object[0]);
            desktopClass.getMethod("browse", new Class[] {URI.class}).invoke(desktop, new Object[] {url});
        }
        catch (Throwable throwable)
        {
            LOGGER.error("Couldn\'t open link", throwable);
        }
    }

    public static boolean isCtrlKeyDown()
    {
        return Minecraft.isRunningOnMac ? Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220) : Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157);
    }

    public static boolean isShiftKeyDown()
    {
        return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
    }

    public static boolean isAltKeyDown()
    {
        return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
    }

    public static boolean isKeyComboCtrlX(int keyID)
    {
        return keyID == 45 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public static boolean isKeyComboCtrlV(int keyID)
    {
        return keyID == 47 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public static boolean isKeyComboCtrlC(int keyID)
    {
        return keyID == 46 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public static boolean isKeyComboCtrlA(int keyID)
    {
        return keyID == 30 && isCtrlKeyDown() && !isShiftKeyDown() && !isAltKeyDown();
    }

    public void onResize(Minecraft mcIn, int w, int h)
    {
        this.setWorldAndResolution(mcIn, w, h);
    }
}
