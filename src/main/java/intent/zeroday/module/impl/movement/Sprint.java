package intent.zeroday.module.impl.movement;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.player.Scaffold;
import intent.zeroday.setting.impl.BooleanSetting;

public final class Sprint extends Module {
   public transient BooleanSetting omniSetting;
   public static boolean hasThePlayer = false;

   @Override
   public void onEnable() {
      hasThePlayer = true;
   }

   @Override
   public void updateState() {
      
      if (this.omniSetting.isEnabled() && !this.getDisplayName().contains("Omni")) {
         this.setDisplayName("Sprint \u00a77Omni");
      } else if (!this.omniSetting.isEnabled() && this.getDisplayName().contains("Omni")) {
         this.setDisplayName("Sprint");
      }

      if (this.isEnabled()) {
         if (Scaffold.hasHotbarSlot && ((Scaffold)ZeroDayClient.resolveModule("Scaffold")).eagleSetting.isEnabled()) {
            mc.thePlayer.setSprinting(false);
            this.resetState2();
         } else if (mc.thePlayer.isMoving()) {
            mc.thePlayer.setSprinting(true);
            this.resetState2();
         }
      }
   }

   public Sprint() {
      super("Sprint", "Automatically sprint.", 38, -16731141, Category.MOVEMENT);
      
      
      
      this.omniSetting = new BooleanSetting("Omni", false, this);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      if (mc.thePlayer != null) {
         mc.thePlayer.setSprinting(false);
      }

      hasThePlayer = false;
   }
}
