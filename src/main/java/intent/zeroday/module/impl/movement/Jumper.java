package intent.zeroday.module.impl.movement;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.util.TimerUtil;

public final class Jumper extends Module {
   public transient ModeSetting manualSetting;
   private transient TimerUtil jumpinmidairlikeMarioTimerUtil;
   public static boolean activeState = false;

   @Override
   public void onDisable() {
      
      activeState = false;
      super.onDisable();
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (this.manualSetting.getMode().equals("Auto")) {
            this.setDisplayName("Jumper\u00a77 Auto");
            if (this.jumpinmidairlikeMarioTimerUtil.hasTimeElapsed(550L, true)) {
               mc.thePlayer.motionY = 0.413;
               this.resetState2();
            }
         } else {
            this.setDisplayName("Jumper\u00a77 Manual");
            mc.thePlayer.onGround = true;
            this.resetState2();
         }

         super.updateState();
      }
   }

   public Jumper() {
      super("Jumper", "Jump in mid air like Mario.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.jumpinmidairlikeMarioTimerUtil = new TimerUtil();
      this.manualSetting = new ModeSetting("Mode", this, "Auto", "Manual");
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
