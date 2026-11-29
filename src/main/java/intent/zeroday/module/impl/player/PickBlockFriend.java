package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventMouseClick;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.EnumChatFormattingExt;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import intent.zeroday.util.module.PickBlockChatComponent;
import intent.zeroday.util.module.PickBlockFriendsUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.util.MovingObjectPosition;

public final class PickBlockFriend extends Module {
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      activeState = true;
   }

   public void onMouseClick(EventMouseClick eventMouseClick) {
      
      
      
      MovingObjectPosition movingObjectPosition = mc.objectMouseOver;
         if (movingObjectPosition != null) {
            Entity entity2 = mc.objectMouseOver.entityHit;
            if (entity2 instanceof EntityPlayer) {
               String name = mc.objectMouseOver.entityHit.getName();
               String str = name;
               if (!GuiZeroGuiZero.canAcceptString(str)) {
                  GuiZeroGuiZero.handleString(name, name);
                  ZeroDayClient.updateString2("\u00a7aAdded \u00a7f" + name + " to friends list. ");
                  String str2 = "https://minecraft-statistic.net/en/player/" + name + ".html";
                  new PickBlockChatComponent()
                     .resolvePickBlockChatComponent2("\u00a7r\u00a72[\u00a7aZeroDay\u00a72] \u00a7rHere is their statistics", EnumChatFormattingExt.STYLE_8)
                     .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_12)
                     .resolvePickBlockChatComponent2("\u00a7a", EnumChatFormattingExt.STYLE_3)
                     .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_2)
                     .resolvePickBlockChatComponent2("", EnumChatFormattingExt.STYLE_3)
                     .resolvePickBlockChatComponent3("\u00a7r\u00a7a" + str2, new ClickEvent(Action.OPEN_URL, str2), EnumChatFormattingExt.STYLE_3)
                     .updateState();
                  PickBlockFriendsUtil.updateState();
                  return;
               }

               GuiZeroGuiZero.updateString(name);
               ZeroDayClient.updateString2("\u00a7cRemoved \u00a7f" + name + " from friends list.");
               PickBlockFriendsUtil.updateState();
            }
         }
   }

   public PickBlockFriend() {
      super("PickBlockFriend", "Friend someone for combat hack exclusions.", 0, -13638656, Category.PLAYER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
