package intent.zeroday.wdl.handler;
import com.google.common.collect.Multimap;
import intent.zeroday.util.MessageRegistratHelper;
import intent.zeroday.wdl.handler.WdlCategoryHelper;
import intent.zeroday.wdl.handler.WDLManagerEnumChat;
import intent.zeroday.util.GuiUserReturnedUtil;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import net.minecraft.entity.Entity;

import net.minecraft.util.ChatComponentTranslation;

import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.ListMultimap;
import intent.zeroday.wdl.WDLManager;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent.Action;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class WdlEntityTypeAnd {
   public static boolean hasProperty = true;
   private static List<MessageRegistratHelper> entries = new ArrayList<>();
   private static Logger logger = LogManager.getLogger();

   public static final void updateState() {
      
      if (!WDLManager.properties2.containsKey("Messages.enableAll")) {
         if (WDLManager.properties2.containsKey("Debug.globalDebugEnabled")) {
            WDLManager.properties2.put("Messages.enableAll", WDLManager.properties2.remove("Debug.globalDebugEnabled"));
         } else {
            WDLManager.properties2.setProperty("Messages.enableAll", WDLManager.properties4.getProperty("Messages.enableAll", "true"));
         }
      }

      hasProperty = WDLManager.properties2.getProperty("Messages.enableAll").equals("true");
   }

   public static final void writeWDLManagerEnumChat(WDLManagerEnumChat zDClass503, String str, Object ... objectArray) {
        
        
        
        
        
        ArrayList<Object> list = new ArrayList<Object>();
        
        int value = 0;
        while (value < objectArray.length) {
            Object target;
            String str2;
            Object target2;
            Object target3;
            Object target4;
            if (objectArray[value] instanceof Entity) {
                target4 = (Entity)objectArray[value];
                target3 = GuiUserReturnedUtil.resolveString((Entity)target4);
                target2 = null;
                str2 = null;
                try {
                    target2 = ((Entity)target4).getDisplayName().getChatStyle().getChatHoverEvent();
                    if (((Entity)target4).hasCustomName()) {
                        str2 = ((Entity)target4).getCustomNameTag();
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                target = str2 != null ? new ChatComponentTranslation("wdl.messages.entityTypeAndCustomName", target3, str2) : new ChatComponentText((String)target3);
                ((net.minecraft.util.IChatComponent) target).setChatStyle(((net.minecraft.util.IChatComponent) target).getChatStyle().setChatHoverEvent((HoverEvent)target2));
                objectArray[value] = target;
            } else if (objectArray[value] instanceof Throwable) {
                target4 = (Throwable)objectArray[value];
                target3 = new ChatComponentText(((Throwable)target4).toString());
                target2 = new StringWriter();
                ((Throwable)target4).printStackTrace(new PrintWriter((Writer)target2));
                str2 = ((StringWriter)target2).toString();
                str2 = str2.replace("\r", "").replace("\t", "    ");
                target = new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ChatComponentText(str2));
                ((net.minecraft.util.IChatComponent) target3).setChatStyle(((net.minecraft.util.IChatComponent) target3).getChatStyle().setChatHoverEvent((HoverEvent)target));
                logger.warn(target4);
                objectArray[value] = target3;
                list.add(target4);
            }
            ++value;
        }
        WdlEntityTypeAnd.handleWDLManagerEnumChat2(zDClass503, new ChatComponentTranslation(str, objectArray));
        value = 0;
        while (value < list.size()) {
            logger.warn("Exception #" + (value + 1) + ": ", (Throwable)list.get(value));
            ++value;
        }
    }

   public static final void handleString(String str, WDLManagerEnumChat wdlManagerEnumChat2, WdlCategoryHelper wdlCategoryHelper2) {
      
      entries.add(new MessageRegistratHelper(str, wdlManagerEnumChat2, wdlCategoryHelper2));
      WDLManager.properties3.setProperty("Messages." + str, Boolean.toString(wdlManagerEnumChat2.isActive()));
      WDLManager.properties3.setProperty("MessageGroup." + wdlCategoryHelper2.nameText, "true");
   }

   public static final void updateWdlCategoryHelper(WdlCategoryHelper wdlCategoryHelper3) {
      
      
      WDLManager.properties2.setProperty("MessageGroup." + wdlCategoryHelper3.nameText, Boolean.toString(!canAcceptWdlCategoryHelper(wdlCategoryHelper3)));
   }

   public static final void updateState2() {
      
      WDLManager.properties2.setProperty("Messages.enableAll", "true");
      hasProperty = WDLManager.properties4.getProperty("Messages.enableAll", "true").equals("true");

      for (MessageRegistratHelper messageRegistratHelper : entries) {
         WDLManager.properties2
            .setProperty("MessageGroup." + messageRegistratHelper.wdlCategoryHelper.nameText, WDLManager.properties4.getProperty("MessageGroup." + messageRegistratHelper.wdlCategoryHelper.nameText, "true"));
         WDLManager.properties2.setProperty("Messages." + messageRegistratHelper.nameText, WDLManager.properties4.getProperty("Messages." + messageRegistratHelper.nameText));
      }
   }

   public static final boolean canAcceptWdlCategoryHelper(WdlCategoryHelper wdlCategoryHelper4) {
      
      return !hasProperty ? false : WDLManager.properties2.getProperty("MessageGroup." + wdlCategoryHelper4.nameText, "true").equals("true");
   }

   public static final void handleWDLManagerEnumChat(WDLManagerEnumChat wdlManagerEnumChat3, String str) {
      
      
      handleWDLManagerEnumChat2(wdlManagerEnumChat3, new ChatComponentText(str));
   }

   public static final void updateWDLManagerEnumChat(WDLManagerEnumChat wdlManagerEnumChat4) {
      
      
      MessageRegistratHelper messageRegistratHelper2 = resolveMessageRegistratHelper(wdlManagerEnumChat4);
      if (messageRegistratHelper2 != null) {
         WDLManager.properties2.setProperty("Messages." + messageRegistratHelper2.nameText, Boolean.toString(!canAcceptWDLManagerEnumChat(wdlManagerEnumChat4)));
      }
   }

   public static final ListMultimap<WdlCategoryHelper, WDLManagerEnumChat> getListMultimap() {
      LinkedListMultimap linkedListMultimap = LinkedListMultimap.create();

      for (MessageRegistratHelper messageRegistratHelper3 : entries) {
         linkedListMultimap.put(messageRegistratHelper3.wdlCategoryHelper, messageRegistratHelper3.wdlManagerEnumChat);
      }

      return ImmutableListMultimap.copyOf(linkedListMultimap);
   }

   private static final MessageRegistratHelper resolveMessageRegistratHelper(WDLManagerEnumChat wdlManagerEnumChat5) {
      for (MessageRegistratHelper messageRegistratHelper4 : entries) {
         if (messageRegistratHelper4.wdlManagerEnumChat.equals(wdlManagerEnumChat5)) {
            return messageRegistratHelper4;
         }
      }

      return null;
   }

   public static final boolean canAcceptWDLManagerEnumChat(WDLManagerEnumChat wdlManagerEnumChat6) {
      
      
      if (wdlManagerEnumChat6 == null) {
         return false;
      }

      if (!hasProperty) {
         return false;
      }

      MessageRegistratHelper messageRegistratHelper5 = resolveMessageRegistratHelper(wdlManagerEnumChat6);
      if (messageRegistratHelper5 == null) {
         return false;
      }

      if (!canAcceptWdlCategoryHelper(messageRegistratHelper5.wdlCategoryHelper)) {
         return false;
      }

      if (!WDLManager.properties2.containsKey("Messages." + messageRegistratHelper5.nameText)) {
         if (WDLManager.properties2.containsKey("Debug." + messageRegistratHelper5.nameText)) {
            WDLManager.properties2.put("Messages." + messageRegistratHelper5.nameText, WDLManager.properties2.remove("Debug." + messageRegistratHelper5.nameText));
         } else {
            WDLManager.properties2.setProperty("Messages." + messageRegistratHelper5.nameText, Boolean.toString(messageRegistratHelper5.wdlManagerEnumChat.isActive()));
         }
      }

      return WDLManager.properties2.getProperty("Messages." + messageRegistratHelper5.nameText).equals("true");
   }

   private static final MessageRegistratHelper resolveMessageRegistratHelper2(String str) {
      for (MessageRegistratHelper messageRegistratHelper6 : entries) {
         if (messageRegistratHelper6.nameText.equals(str)) {
            return messageRegistratHelper6;
         }
      }

      return null;
   }

   public static final void handleWDLManagerEnumChat2(WDLManagerEnumChat wdlManagerEnumChat7, IChatComponent iChatComponent) {
      
      
      
      
      
      String replace = I18n.format("wdl.messages.tooltip", wdlManagerEnumChat7.getString()).replace("\r", "");
      ChatComponentText chatComponentText = new ChatComponentText(replace);
      ChatComponentText chatComponentText2 = new ChatComponentText("");
      ChatComponentText chatComponentText3 = new ChatComponentText("[WorldDL]");
      chatComponentText3.getChatStyle().setColor(wdlManagerEnumChat7.getEnumChatFormatting2());
      chatComponentText3.getChatStyle().setChatHoverEvent(new HoverEvent(Action.SHOW_TEXT, chatComponentText));
      ChatComponentText chatComponentText4 = new ChatComponentText(" ");
      chatComponentText4.getChatStyle().setColor(wdlManagerEnumChat7.getEnumChatFormatting());
      chatComponentText4.appendSibling(iChatComponent);
      chatComponentText2.appendSibling(chatComponentText3);
      chatComponentText2.appendSibling(chatComponentText4);
      if (canAcceptWDLManagerEnumChat(wdlManagerEnumChat7)) {
         Minecraft.getMinecraft().ingameGUI.getChatGUI().printChatMessage(chatComponentText2);
      } else {
         logger.info(chatComponentText2.getUnformattedText());
      }
   }
}
