package intent.zeroday.module.impl.meme;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.TimerUtil;
import net.minecraft.entity.player.EnumPlayerModelParts;

public final class IAmStone extends Module {
   public static boolean activeState;
   
   
   
   private transient TimerUtil togglethesecondlayerofyourskinwhensneakingTimerUtil;

   static {
      activeState = false;
   }




   public IAmStone() {
      super("iAmStone", "Toggle the second layer of your skin when sneaking.", 0, -37376, Category.MEME);
      
      
      
      this.togglethesecondlayerofyourskinwhensneakingTimerUtil = new TimerUtil();
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (mc.thePlayer.isSneaking() && this.togglethesecondlayerofyourskinwhensneakingTimerUtil.hasTimeElapsed(500L, true)) {
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.HAT, true);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.JACKET, true);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_PANTS_LEG, true);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_PANTS_LEG, true);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_SLEEVE, true);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_SLEEVE, true);
            this.resetState2();
         } else if (this.togglethesecondlayerofyourskinwhensneakingTimerUtil.hasTimeElapsed(500L, true)) {
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.HAT, false);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.JACKET, false);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_PANTS_LEG, false);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_PANTS_LEG, false);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_SLEEVE, false);
            mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_SLEEVE, false);
            this.resetState2();
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   
}
