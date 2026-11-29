package intent.zeroday.module.impl.ghost;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.TimerUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class Strafe extends Module {
   public static boolean hasTimerUtil = false;
   transient float automaticallystrafeplayersField;
   transient TimerUtil timerUtil;
   public static boolean activeState = false;
   transient int count;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer.ticksExisted > 10) {
            for (Object target : mc.theWorld.loadedEntityList) {
               if (target instanceof EntityPlayer) {
                  Entity entity2 = (Entity)target;
                  if (mc.objectMouseOver.typeOfHit == MovingObjectType.ENTITY
                     && !(mc.currentScreen instanceof GuiContainer)
                     && !(mc.currentScreen instanceof GuiChat)
                     && !(mc.currentScreen instanceof GuiScreen)
                     && mc.thePlayer.canEntityBeSeen(entity2)
                     && mc.thePlayer.getDistanceToEntity(entity2) <= 6.0F
                     && !entity2.isDead) {
                     if (this.timerUtil.hasTimeElapsed(2000L, true)) {
                        hasTimerUtil = !hasTimerUtil;
                     }

                     this.resetState2();
                     if (hasTimerUtil) {
                        Minecraft.getMinecraft().gameSettings.keyBindRight.pressed = true;
                        Minecraft.getMinecraft().gameSettings.keyBindLeft.pressed = false;
                     } else {
                        Minecraft.getMinecraft().gameSettings.keyBindRight.pressed = false;
                        Minecraft.getMinecraft().gameSettings.keyBindLeft.pressed = true;
                     }
                  }
               }
            }
         } else {
            this.toggle();
         }
      }
   }

   public Strafe() {
      super("Strafe", "Automatically strafe players.", 0, -16711775, Category.GHOST);
      
      
      
      this.automaticallystrafeplayersField = 8.0F;
      this.timerUtil = new TimerUtil();
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
