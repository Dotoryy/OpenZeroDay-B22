package intent.zeroday.module.impl.player;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.ClampedNumberSetting;

public final class Timer extends Module {
   public transient ClampedNumberSetting speedSetting;
   public static boolean activeState = false;

   @Override
   public void onDisable() {
      activeState = false;
      net.minecraft.util.Timer.timerSpeed = 1.0F;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public Timer() {
      super("Timer", "Speed up or slow down time.", 0, -13638656, Category.PLAYER);
      
      
      
      this.speedSetting = new ClampedNumberSetting("Speed", 1.0, 1.0, 0.2, 10.0, 0.1, this);
      this.updateModuleStateTypeArray(Module$StateType.NONE);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      Timer timer = this;
      if (!this.isEnabled()) {
            return;
         }

         net.minecraft.util.Timer.timerSpeed = (float)this.speedSetting.getRandomValue();
         timer = this;

      timer.resetState2();
   }
}
