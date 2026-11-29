package intent.zeroday.util.module;
import intent.zeroday.util.EnumChatFormattingExt;


import net.minecraft.client.Minecraft;
import net.minecraft.event.ClickEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;

public final class PickBlockChatComponent {
   private transient ChatComponentText chatComponentText = new ChatComponentText("");

   public PickBlockChatComponent resolvePickBlockChatComponent(String str) {
      ChatComponentText chatComponentText2 = new ChatComponentText(str);
      this.chatComponentText.appendSibling(chatComponentText2);
      return this;
   }

   public PickBlockChatComponent resolvePickBlockChatComponent2(String str, EnumChatFormattingExt... enumChatFormattingExtArr) {
      ChatComponentText chatComponentText3 = new ChatComponentText(str);
      ChatStyle chatStyle = new ChatStyle();

      for (EnumChatFormattingExt enumChatFormattingExt : enumChatFormattingExtArr) {
         if (enumChatFormattingExt == EnumChatFormattingExt.BOLD) {
            chatStyle.setBold(true);
         } else if (enumChatFormattingExt == EnumChatFormattingExt.ITALIC) {
            chatStyle.setItalic(true);
         } else if (enumChatFormattingExt == EnumChatFormattingExt.STRIKETHROUGH) {
            chatStyle.setStrikethrough(true);
         } else if (enumChatFormattingExt == EnumChatFormattingExt.UNDERLINE) {
            chatStyle.setUnderlined(true);
         } else if (enumChatFormattingExt == EnumChatFormattingExt.OBFUSCATED) {
            chatStyle.setObfuscated(true);
         } else if (enumChatFormattingExt == EnumChatFormattingExt.RESET) {
            chatStyle = new ChatStyle();
         } else {
            for (EnumChatFormatting enumChatFormatting : EnumChatFormatting.values()) {
               if (enumChatFormatting.getFriendlyName().equalsIgnoreCase(enumChatFormattingExt.toString())) {
                  chatStyle.setColor(enumChatFormatting);
               }
            }
         }
      }

      chatComponentText3.setChatStyle(chatStyle);
      this.chatComponentText.appendSibling(chatComponentText3);
      return this;
   }

   public void updateState() {
      
      
      Minecraft.getMinecraft().thePlayer.addChatMessage(this.chatComponentText);
   }

   public PickBlockChatComponent resolvePickBlockChatComponent3(String str, ClickEvent clickEvent, EnumChatFormattingExt... enumChatFormattingExtArr2) {
      ChatComponentText chatComponentText4 = new ChatComponentText(str);
      ChatStyle chatStyle2 = new ChatStyle();
      
      EnumChatFormattingExt[] enumChatFormattingExtArr3 = enumChatFormattingExtArr2;
      int length = enumChatFormattingExtArr3.length;
      for (int idx = 0; idx < length; idx++) {
            EnumChatFormattingExt enumChatFormattingExt2 = enumChatFormattingExtArr3[idx];
            EnumChatFormattingExt enumChatFormattingExt3 = EnumChatFormattingExt.BOLD;
            EnumChatFormattingExt enumChatFormattingExt4 = enumChatFormattingExt2;
            if (enumChatFormattingExt4 == enumChatFormattingExt3) {
               chatStyle2.setBold(true);
            } else {
               EnumChatFormattingExt enumChatFormattingExt5 = EnumChatFormattingExt.ITALIC;
               EnumChatFormattingExt enumChatFormattingExt6 = enumChatFormattingExt2;
               if (enumChatFormattingExt6 == enumChatFormattingExt5) {
                  chatStyle2.setItalic(true);
               } else {
                  EnumChatFormattingExt enumChatFormattingExt7 = EnumChatFormattingExt.STRIKETHROUGH;
                  EnumChatFormattingExt enumChatFormattingExt8 = enumChatFormattingExt2;
                  if (enumChatFormattingExt8 == enumChatFormattingExt7) {
                     chatStyle2.setStrikethrough(true);
                  } else {
                     EnumChatFormattingExt enumChatFormattingExt9 = EnumChatFormattingExt.UNDERLINE;
                     EnumChatFormattingExt enumChatFormattingExt10 = enumChatFormattingExt2;
                     if (enumChatFormattingExt10 == enumChatFormattingExt9) {
                        chatStyle2.setUnderlined(true);
                     } else {
                        EnumChatFormattingExt enumChatFormattingExt11 = EnumChatFormattingExt.OBFUSCATED;
                        EnumChatFormattingExt enumChatFormattingExt12 = enumChatFormattingExt2;
                        if (enumChatFormattingExt12 == enumChatFormattingExt11) {
                           chatStyle2.setObfuscated(true);
                        } else if (enumChatFormattingExt2 == EnumChatFormattingExt.RESET) {
                           chatStyle2 = new ChatStyle();
                        } else {
                           for (EnumChatFormatting enumChatFormatting2 : EnumChatFormatting.values()) {
                              if (enumChatFormatting2.getFriendlyName().equalsIgnoreCase(enumChatFormattingExt2.toString())) {
                                 chatStyle2.setColor(enumChatFormatting2);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         chatStyle2.setChatClickEvent(clickEvent);
         chatComponentText4.setChatStyle(chatStyle2);
         this.chatComponentText.appendSibling(chatComponentText4);
         return this;
   }

   public ChatComponentText getChatComponentText() {
      return this.chatComponentText;
   }

   private static final ChatComponentText resolveChatComponentText(String str) {
      return null;
   }

   public PickBlockChatComponent resolvePickBlockChatComponent4(ChatComponentText chatComponentText5) {
      chatComponentText5.appendSibling(chatComponentText5);
      return this;
   }
}
