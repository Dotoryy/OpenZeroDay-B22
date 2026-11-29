package net.minecraft.client.gui.stream;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.stream.IStream;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import tv.twitch.chat.ChatUserInfo;
import tv.twitch.chat.ChatUserMode;
import tv.twitch.chat.ChatUserSubscription;

public class GuiTwitchUserMode extends GuiScreen
{
    private static final EnumChatFormatting enumChatFormatting = EnumChatFormatting.DARK_GREEN;
    private static final EnumChatFormatting enumChatFormatting2 = EnumChatFormatting.RED;
    private static final EnumChatFormatting enumChatFormatting3 = EnumChatFormatting.DARK_PURPLE;
    private final ChatUserInfo chatUserInfo;
    private final IChatComponent iChatComponent;
    private final List<IChatComponent> itemList = Lists.<IChatComponent>newArrayList();
    private final IStream stream;
    private int intValue;

    public GuiTwitchUserMode(IStream streamIn, ChatUserInfo chatUserInfo)
    {
        this.stream = streamIn;
        this.chatUserInfo = chatUserInfo;
        this.iChatComponent = new ChatComponentText(chatUserInfo.displayName);
        this.itemList.addAll(computeListFromSet(chatUserInfo.modes, chatUserInfo.subscriptions, streamIn));
    }

    public static List<IChatComponent> computeListFromSet(Set<ChatUserMode> set, Set<ChatUserSubscription> set2, IStream stream)
    {
        String s = stream == null ? null : stream.fetchString();
        boolean flag = stream != null && stream.checkState3();
        List<IChatComponent> list = Lists.<IChatComponent>newArrayList();

        for (ChatUserMode chatusermode : set)
        {
            IChatComponent ichatcomponent = computeIChatComponentFromChatUserMode(chatusermode, s, flag);

            if (ichatcomponent != null)
            {
                IChatComponent ichatcomponent1 = new ChatComponentText("- ");
                ichatcomponent1.appendSibling(ichatcomponent);
                list.add(ichatcomponent1);
            }
        }

        for (ChatUserSubscription chatusersubscription : set2)
        {
            IChatComponent ichatcomponent2 = computeIChatComponentFromChatUserSubscription(chatusersubscription, s, flag);

            if (ichatcomponent2 != null)
            {
                IChatComponent ichatcomponent3 = new ChatComponentText("- ");
                ichatcomponent3.appendSibling(ichatcomponent2);
                list.add(ichatcomponent3);
            }
        }

        return list;
    }

    public static IChatComponent computeIChatComponentFromChatUserSubscription(ChatUserSubscription chatUserSubscription, String str, boolean enabled)
    {
        IChatComponent ichatcomponent = null;

        if (chatUserSubscription == ChatUserSubscription.TTV_CHAT_USERSUB_SUBSCRIBER)
        {
            if (str == null)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.subscription.subscriber", new Object[0]);
            }
            else if (enabled)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.subscription.subscriber.self", new Object[0]);
            }
            else
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.subscription.subscriber.other", new Object[] {str});
            }

            ichatcomponent.getChatStyle().setColor(enumChatFormatting);
        }
        else if (chatUserSubscription == ChatUserSubscription.TTV_CHAT_USERSUB_TURBO)
        {
            ichatcomponent = new ChatComponentTranslation("stream.user.subscription.turbo", new Object[0]);
            ichatcomponent.getChatStyle().setColor(enumChatFormatting3);
        }

        return ichatcomponent;
    }

    public static IChatComponent computeIChatComponentFromChatUserMode(ChatUserMode chatUserMode, String str, boolean enabled)
    {
        IChatComponent ichatcomponent = null;

        if (chatUserMode == ChatUserMode.TTV_CHAT_USERMODE_ADMINSTRATOR)
        {
            ichatcomponent = new ChatComponentTranslation("stream.user.mode.administrator", new Object[0]);
            ichatcomponent.getChatStyle().setColor(enumChatFormatting3);
        }
        else if (chatUserMode == ChatUserMode.TTV_CHAT_USERMODE_BANNED)
        {
            if (str == null)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.banned", new Object[0]);
            }
            else if (enabled)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.banned.self", new Object[0]);
            }
            else
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.banned.other", new Object[] {str});
            }

            ichatcomponent.getChatStyle().setColor(enumChatFormatting2);
        }
        else if (chatUserMode == ChatUserMode.TTV_CHAT_USERMODE_BROADCASTER)
        {
            if (str == null)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.broadcaster", new Object[0]);
            }
            else if (enabled)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.broadcaster.self", new Object[0]);
            }
            else
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.broadcaster.other", new Object[0]);
            }

            ichatcomponent.getChatStyle().setColor(enumChatFormatting);
        }
        else if (chatUserMode == ChatUserMode.TTV_CHAT_USERMODE_MODERATOR)
        {
            if (str == null)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.moderator", new Object[0]);
            }
            else if (enabled)
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.moderator.self", new Object[0]);
            }
            else
            {
                ichatcomponent = new ChatComponentTranslation("stream.user.mode.moderator.other", new Object[] {str});
            }

            ichatcomponent.getChatStyle().setColor(enumChatFormatting);
        }
        else if (chatUserMode == ChatUserMode.TTV_CHAT_USERMODE_STAFF)
        {
            ichatcomponent = new ChatComponentTranslation("stream.user.mode.staff", new Object[0]);
            ichatcomponent.getChatStyle().setColor(enumChatFormatting3);
        }

        return ichatcomponent;
    }

    public void initGui()
    {
        int i = this.width / 3;
        int j = i - 130;
        this.buttonList.add(new GuiButton(1, i * 0 + j / 2, this.height - 70, 130, 20, I18n.format("stream.userinfo.timeout", new Object[0])));
        this.buttonList.add(new GuiButton(0, i * 1 + j / 2, this.height - 70, 130, 20, I18n.format("stream.userinfo.ban", new Object[0])));
        this.buttonList.add(new GuiButton(2, i * 2 + j / 2, this.height - 70, 130, 20, I18n.format("stream.userinfo.mod", new Object[0])));
        this.buttonList.add(new GuiButton(5, i * 0 + j / 2, this.height - 45, 130, 20, I18n.format("gui.cancel", new Object[0])));
        this.buttonList.add(new GuiButton(3, i * 1 + j / 2, this.height - 45, 130, 20, I18n.format("stream.userinfo.unban", new Object[0])));
        this.buttonList.add(new GuiButton(4, i * 2 + j / 2, this.height - 45, 130, 20, I18n.format("stream.userinfo.unmod", new Object[0])));
        int k = 0;

        for (IChatComponent ichatcomponent : this.itemList)
        {
            k = Math.max(k, this.fontRendererObj.getStringWidth(ichatcomponent.getFormattedText()));
        }

        this.intValue = this.width / 2 - k / 2;
    }

    public void actionPerformed(GuiButton button) throws IOException
    {
        if (button.enabled)
        {
            if (button.id == 0)
            {
                this.stream.applyString("/ban " + this.chatUserInfo.displayName);
            }
            else if (button.id == 3)
            {
                this.stream.applyString("/unban " + this.chatUserInfo.displayName);
            }
            else if (button.id == 2)
            {
                this.stream.applyString("/mod " + this.chatUserInfo.displayName);
            }
            else if (button.id == 4)
            {
                this.stream.applyString("/unmod " + this.chatUserInfo.displayName);
            }
            else if (button.id == 1)
            {
                this.stream.applyString("/timeout " + this.chatUserInfo.displayName);
            }

            this.mc.displayGuiScreen((GuiScreen)null);
        }
    }

    public void drawScreen(int mouseX, int mouseY, float partialTicks)
    {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.iChatComponent.getUnformattedText(), this.width / 2, 70, 16777215);
        int i = 80;

        for (IChatComponent ichatcomponent : this.itemList)
        {
            this.drawString(this.fontRendererObj, ichatcomponent.getFormattedText(), this.intValue, i, 16777215);
            i += this.fontRendererObj.FONT_HEIGHT;
        }

        super.drawScreen(mouseX, mouseY, partialTicks);
    }
}
