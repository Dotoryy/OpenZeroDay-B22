package intent.zeroday.module.impl.ghost;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.ui.component.GuiZeroGuiZero;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.lwjgl.input.Keyboard;

public final class WTap extends Module {
   public static boolean activeState = false;
   transient int count;
   public static boolean hasTimerUtil = false;
   transient float greatforcombosField;
   public static boolean activeState2 = false;
   transient TimerUtil timerUtil;

   public WTap() {
      super("WTap", "Spam forward when looking at players. (Great for combos)", 0, -16711775, Category.GHOST);
      
      
      
      this.greatforcombosField = 8.0F;
      this.timerUtil = new TimerUtil();
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         for (Object target : mc.theWorld.loadedEntityList) {
            if (target instanceof EntityPlayer) {
               Entity entity2 = (Entity)target;
               if (!GuiZeroGuiZero.canAcceptString(entity2.getName()) && entity2 != mc.thePlayer) {
                  if (mc.objectMouseOver.typeOfHit == MovingObjectType.ENTITY
                     && !(mc.currentScreen instanceof GuiContainer)
                     && !(mc.currentScreen instanceof GuiChat)
                     && !(mc.currentScreen instanceof GuiScreen)
                     && mc.thePlayer.getDistanceToEntity(entity2) <= 7.0F
                     && !entity2.isDead) {
                     if (hasTimerUtil && this.timerUtil.hasTimeElapsed(120L, true)) {
                        hasTimerUtil = false;
                        activeState2 = true;
                     } else if (activeState2 && this.timerUtil.hasTimeElapsed(10L, true)) {
                        hasTimerUtil = true;
                        activeState2 = false;
                     }

                     if (hasTimerUtil) {
                        mc.gameSettings.keyBindForward.pressed = true;
                        this.resetState2();
                     } else if (activeState2) {
                        mc.gameSettings.keyBindForward.pressed = false;
                        this.resetState2();
                     }
                  } else if (!hasTimerUtil && activeState2 && this.timerUtil.hasTimeElapsed(5L, true)) {
                     int keyCode = mc.gameSettings.keyBindForward.getKeyCode();
                     if (Keyboard.isKeyDown(keyCode)) {
                        mc.gameSettings.keyBindForward.pressed = true;
                        this.resetState2();
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
      hasTimerUtil = true;
   }
}
