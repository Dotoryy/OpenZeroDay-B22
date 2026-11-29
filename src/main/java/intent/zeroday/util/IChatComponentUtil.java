package intent.zeroday.util;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public final class IChatComponentUtil {
   public static final String transformString(String str, boolean enabled) {
      return !enabled && !Minecraft.getMinecraft().gameSettings.chatColours ? EnumChatFormatting.getTextWithoutFormattingCodes(str) : str;
   }

   public static final List resolveList(IChatComponent iChatComponent, int value, FontRenderer font, boolean enabled, boolean enabled2) {
      
      
      
      
      
      boolean matchesType = iChatComponent instanceof ChatComponentTextHelper;
      int value2 = 0;
      ChatComponentText chatComponentText = matchesType ? new ChatComponentTextHelper("", ((ChatComponentTextHelper)iChatComponent).active) : new ChatComponentText("");
      ArrayList newArrayList = Lists.newArrayList();
      ArrayList newArrayList2 = Lists.newArrayList(iChatComponent);

      for (int idx = 0; idx < newArrayList2.size(); idx++) {
         IChatComponent iChatComponent2 = (IChatComponent)newArrayList2.get(idx);
         String unformattedTextForChat = iChatComponent2.getUnformattedTextForChat();
         boolean enabled3 = false;
         if (unformattedTextForChat.contains("\n")) {
            int value3 = unformattedTextForChat.indexOf(10);
            String substring = unformattedTextForChat.substring(value3 + 1);
            unformattedTextForChat = unformattedTextForChat.substring(0, value3 + 1);
            ChatComponentText chatComponentText2 = matchesType ? new ChatComponentTextHelper(substring, ((ChatComponentTextHelper)iChatComponent).active) : new ChatComponentText(substring);
            chatComponentText2.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
            newArrayList2.add(idx + 1, chatComponentText2);
            enabled3 = true;
         }

         String transformString2 = transformString(iChatComponent2.getChatStyle().getFormattingCode() + unformattedTextForChat, enabled2);
         String str = transformString2.endsWith("\n") ? transformString2.substring(0, transformString2.length() - 1) : transformString2;
         int textWidth = font.getStringWidth(str);
         ChatComponentText chatComponentText3 = matchesType ? new ChatComponentTextHelper(str, ((ChatComponentTextHelper)iChatComponent).active) : new ChatComponentText(str);
         chatComponentText3.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
         if (value2 + textWidth > value) {
            String trimStringToWidth = font.trimStringToWidth(transformString2, value - value2, false);
            String str2 = trimStringToWidth.length() < transformString2.length() ? transformString2.substring(trimStringToWidth.length()) : null;
            if (str2 != null && str2.length() > 0) {
               int value4 = trimStringToWidth.lastIndexOf(" ");
               if (value4 >= 0 && font.getStringWidth(transformString2.substring(0, value4)) > 0) {
                  trimStringToWidth = transformString2.substring(0, value4);
                  if (enabled) {
                     value4++;
                  }

                  str2 = transformString2.substring(value4);
               } else if (value2 > 0 && !transformString2.contains(" ")) {
                  trimStringToWidth = "";
                  str2 = transformString2;
               }

               ChatComponentText chatComponentText4 = matchesType ? new ChatComponentTextHelper(str2, ((ChatComponentTextHelper)iChatComponent).active) : new ChatComponentText(str2);
               chatComponentText4.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
               newArrayList2.add(idx + 1, chatComponentText4);
            }

            textWidth = font.getStringWidth(trimStringToWidth);
            chatComponentText3 = matchesType ? new ChatComponentTextHelper(trimStringToWidth, ((ChatComponentTextHelper)iChatComponent).active) : new ChatComponentText(trimStringToWidth);
            chatComponentText3.setChatStyle(iChatComponent2.getChatStyle().createShallowCopy());
            enabled3 = true;
         }

         if (value2 + textWidth <= value) {
            value2 += textWidth;
            chatComponentText.appendSibling(chatComponentText3);
         } else {
            enabled3 = true;
         }

         if (enabled3) {
            newArrayList.add(chatComponentText);
            value2 = 0;
            chatComponentText = matchesType ? new ChatComponentTextHelper("", ((ChatComponentTextHelper)iChatComponent).active) : new ChatComponentText("");
         }
      }

      newArrayList.add(chatComponentText);
      return newArrayList;
   }
}
