package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import intent.zeroday.module.impl.ghost.SelfDestruct;
import intent.zeroday.module.impl.player.IRC;
import intent.zeroday.util.ChatComponentTextHelper;
import intent.zeroday.util.IChatComponentUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiNewChat extends Gui
{
    private static final Logger logger = LogManager.getLogger();
    private final Minecraft mc;
    private final List<String> sentMessages = Lists.<String>newArrayList();
    public List<ChatLine> chatLines = Lists.<ChatLine>newArrayList();
    public List<ChatLine> drawnChatLines = Lists.<ChatLine>newArrayList();
    public int scrollPos;
    public boolean isScrolled;

    public GuiNewChat(Minecraft mcIn)
    {
        this.mc = mcIn;
    }

    private static boolean checkChatLine(ChatLine chatLine)
    {
        if (GuiChat.checkState2())
        {
            return chatLine.getChatComponent() instanceof ChatComponentTextHelper && ((ChatComponentTextHelper)chatLine.getChatComponent()).active;
        }
        else
        {
            return GuiChat.checkState()
                ? chatLine.getChatComponent() instanceof ChatComponentTextHelper && !((ChatComponentTextHelper)chatLine.getChatComponent()).active
                : !(chatLine.getChatComponent() instanceof ChatComponentTextHelper);
        }
    }

    public void processIChatComponent(IChatComponent chatComponent, int chatLineId)
    {
        this.setChatLine(chatComponent, chatLineId, this.mc.ingameGUI.getUpdateCounter(), false);
    }

    public void applyIChatComponent(IChatComponent chatComponent)
    {
        this.processIChatComponent(chatComponent, 0);
    }

    public void drawChat(int updateCounter)
    {
        if (this.mc.gameSettings.chatVisibility != EntityPlayer.EnumChatVisibility.HIDDEN)
        {
            int maxLines = this.getLineCount();
            boolean chatOpen = false;
            int renderedLines = 0;
            List<ChatLine> visibleLines = this.drawnChatLines;

            if (!SelfDestruct.activeState && IRC.irC != null && !IRC.irC.mergeChannelsSetting.isActive())
            {
                visibleLines = new ArrayList<ChatLine>(visibleLines).stream().filter(GuiNewChat::checkChatLine).collect(Collectors.toList());
            }

            int totalLines = visibleLines.size();
            float opacityScale = this.mc.gameSettings.chatOpacity * 0.9F + 0.1F;

            if (totalLines > 0)
            {
                if (this.getChatOpen())
                {
                    chatOpen = true;
                }

                float scale = this.getChatScale();
                int scaledWidth = MathHelper.ceiling_float_int((float)this.getChatWidth() / scale);
                GlStateManager.pushMatrix();
                GlStateManager.translate(2.0F, 20.0F, 0.0F);
                GlStateManager.scale(scale, scale, 1.0F);

                for (int lineIdx = 0; lineIdx + this.scrollPos < visibleLines.size() && lineIdx < maxLines; ++lineIdx)
                {
                    ChatLine chatline = visibleLines.get(lineIdx + this.scrollPos);

                    if (chatline != null)
                    {
                        int age = updateCounter - chatline.getUpdatedCounter();

                        if (age < 200 || chatOpen)
                        {
                            double fade = (double)age / 200.0D;
                            fade = 1.0D - fade;
                            fade = fade * 10.0D;
                            fade = MathHelper.clamp_double(fade, 0.0D, 1.0D);
                            fade = fade * fade;
                            int alpha = (int)(255.0D * fade);

                            if (chatOpen)
                            {
                                alpha = 255;
                            }

                            alpha = (int)((float)alpha * opacityScale);
                            ++renderedLines;

                            if (alpha > 3)
                            {
                                int left = 0;
                                int top = -lineIdx * 9;
                                drawRect(left, top - 9, left + scaledWidth + 4, top, alpha / 2 << 24);
                                String formatted = chatline.getChatComponent().getFormattedText();
                                GlStateManager.enableBlend();
                                this.mc.fontRendererObj.drawStringWithShadow(formatted, (float)left, (float)(top - 8), 16777215 + (alpha << 24));
                                GlStateManager.disableAlpha();
                                GlStateManager.disableBlend();
                            }
                        }
                    }
                }

                if (chatOpen)
                {
                    int fontHeight = this.mc.fontRendererObj.FONT_HEIGHT;
                    GlStateManager.translate(-3.0F, 0.0F, 0.0F);
                    int contentHeight = totalLines * fontHeight + totalLines;
                    int viewHeight = renderedLines * fontHeight + renderedLines;
                    int barTop = this.scrollPos * viewHeight / totalLines;
                    int barHeight = viewHeight * viewHeight / contentHeight;

                    if (contentHeight != viewHeight)
                    {
                        int barAlpha = barTop > 0 ? 170 : 96;
                        int barColor = this.isScrolled ? 13382451 : 3355562;
                        drawRect(0, -barTop, 2, -barTop - barHeight, barColor + (barAlpha << 24));
                        drawRect(2, -barTop, 1, -barTop - barHeight, 13421772 + (barAlpha << 24));
                    }
                }

                GlStateManager.popMatrix();
            }
        }
    }

    public void clearChatMessages()
    {
        this.drawnChatLines.clear();
        this.chatLines.clear();
        this.sentMessages.clear();
    }

    public void printChatMessage(IChatComponent chatComponent)
    {
        this.printChatMessageWithOptionalDeletion(chatComponent, 0);
    }

    public void printChatMessageWithOptionalDeletion(IChatComponent chatComponent, int chatLineId)
    {
        if (IRC.irC != null && IRC.irC.autoSwitchChannelsSetting.isActive() && !IRC.irC.mergeChannelsSetting.isActive())
        {
            GuiChat.setChatText("Chat");
        }

        this.setChatLine(chatComponent, chatLineId, this.mc.ingameGUI.getUpdateCounter(), false);
        logger.info("[CHAT] " + chatComponent.getUnformattedText());
    }

    private void setChatLine(IChatComponent chatComponent, int chatLineId, int updateCounter, boolean displayOnly)
    {
        if (chatLineId != 0)
        {
            this.deleteChatLine(chatLineId);
        }

        int maxWidth = MathHelper.floor_float((float)this.getChatWidth() / this.getChatScale());
        List<IChatComponent> splitLines = IChatComponentUtil.resolveList(chatComponent, maxWidth, this.mc.fontRendererObj, false, false);
        boolean chatOpen = this.getChatOpen();

        for (IChatComponent lineComponent : splitLines)
        {
            if (chatOpen && this.scrollPos > 0)
            {
                this.isScrolled = true;
                this.scroll(1);
            }

            this.drawnChatLines.add(0, new ChatLine(updateCounter, lineComponent, chatLineId));
        }

        while (this.drawnChatLines.size() > 100)
        {
            this.drawnChatLines.remove(this.drawnChatLines.size() - 1);
        }

        if (!displayOnly)
        {
            this.chatLines.add(0, new ChatLine(updateCounter, chatComponent, chatLineId));

            while (this.chatLines.size() > 100)
            {
                this.chatLines.remove(this.chatLines.size() - 1);
            }
        }
    }

    public void refreshChat()
    {
        this.drawnChatLines.clear();
        this.resetScroll();

        for (int idx = this.chatLines.size() - 1; idx >= 0; --idx)
        {
            ChatLine chatline = this.chatLines.get(idx);
            this.setChatLine(chatline.getChatComponent(), chatline.getChatLineID(), chatline.getUpdatedCounter(), true);
        }
    }

    public List<String> getSentMessages()
    {
        return this.sentMessages;
    }

    public void addToSentMessages(String message)
    {
        if (this.sentMessages.isEmpty() || !this.sentMessages.get(this.sentMessages.size() - 1).equals(message))
        {
            this.sentMessages.add(message);
        }
    }

    public void resetScroll()
    {
        this.scrollPos = 0;
        this.isScrolled = false;
    }

    public void scroll(int amount)
    {
        this.scrollPos += amount;
        int totalDrawn = this.drawnChatLines.size();

        if (this.scrollPos > totalDrawn - this.getLineCount())
        {
            this.scrollPos = totalDrawn - this.getLineCount();
        }

        if (this.scrollPos <= 0)
        {
            this.scrollPos = 0;
            this.isScrolled = false;
        }
    }

    public IChatComponent getChatComponent(int mouseX, int mouseY)
    {
        if (!this.getChatOpen())
        {
            return null;
        }
        else
        {
            ScaledResolution scaledresolution = new ScaledResolution(this.mc);
            int scaleFactor = scaledresolution.getScaleFactor();
            float chatScale = this.getChatScale();
            int relX = mouseX / scaleFactor - 3;
            int relY = mouseY / scaleFactor - 27;
            relX = MathHelper.floor_float((float)relX / chatScale);
            relY = MathHelper.floor_float((float)relY / chatScale);

            if (relX >= 0 && relY >= 0)
            {
                List<ChatLine> visibleLines = this.drawnChatLines;

                if (!SelfDestruct.activeState && IRC.irC != null && !IRC.irC.mergeChannelsSetting.isActive())
                {
                    visibleLines = new ArrayList<ChatLine>(visibleLines).stream().filter(GuiNewChat::checkChatLine).collect(Collectors.toList());
                }

                int maxVisible = Math.min(this.getLineCount(), visibleLines.size());

                if (relX <= MathHelper.floor_float((float)this.getChatWidth() / this.getChatScale()) && relY < this.mc.fontRendererObj.FONT_HEIGHT * maxVisible + maxVisible)
                {
                    int lineIndex = relY / this.mc.fontRendererObj.FONT_HEIGHT + this.scrollPos;

                    if (lineIndex >= 0 && lineIndex < visibleLines.size())
                    {
                        ChatLine chatline = visibleLines.get(lineIndex);
                        int widthAccum = 0;

                        for (IChatComponent sibling : chatline.getChatComponent())
                        {
                            if (sibling instanceof ChatComponentText)
                            {
                                widthAccum += this.mc.fontRendererObj.getStringWidth(IChatComponentUtil.transformString(((ChatComponentText)sibling).getChatComponentText_TextValue(), false));

                                if (widthAccum > relX)
                                {
                                    return sibling;
                                }
                            }
                        }
                    }

                    return null;
                }
                else
                {
                    return null;
                }
            }
            else
            {
                return null;
            }
        }
    }

    public boolean getChatOpen()
    {
        return this.mc.currentScreen instanceof GuiChat;
    }

    public void deleteChatLine(int id)
    {
        Iterator<ChatLine> iterator = this.drawnChatLines.iterator();

        while (iterator.hasNext())
        {
            ChatLine chatline = iterator.next();

            if (chatline.getChatLineID() == id)
            {
                iterator.remove();
            }
        }

        iterator = this.chatLines.iterator();

        while (iterator.hasNext())
        {
            ChatLine chatline1 = iterator.next();

            if (chatline1.getChatLineID() == id)
            {
                iterator.remove();
                break;
            }
        }
    }

    public int getChatWidth()
    {
        return calculateChatboxWidth(this.mc.gameSettings.chatWidth);
    }

    public int getChatHeight()
    {
        return calculateChatboxHeight(this.getChatOpen() ? this.mc.gameSettings.chatHeightFocused : this.mc.gameSettings.chatHeightUnfocused);
    }

    public float getChatScale()
    {
        return this.mc.gameSettings.chatScale;
    }

    public static int calculateChatboxWidth(float scale)
    {
        int maxWidth = 320;
        int minWidth = 40;
        return MathHelper.floor_float(scale * (float)(maxWidth - minWidth) + (float)minWidth);
    }

    public static int calculateChatboxHeight(float scale)
    {
        int maxHeight = 180;
        int minHeight = 20;
        return MathHelper.floor_float(scale * (float)(maxHeight - minHeight) + (float)minHeight);
    }

    public static final int computeIntFromFloat(float scale)
    {
        return calculateChatboxHeight(scale);
    }

    public static final int computeIntFromFloat2(float scale)
    {
        return calculateChatboxWidth(scale);
    }

    public int getLineCount()
    {
        return this.getChatHeight() / 9;
    }
}
