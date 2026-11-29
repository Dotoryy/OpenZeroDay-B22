package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;

public final class FastFall extends Module {
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void updateState() {
      boolean enabled = this.isEnabled();
         if (enabled) {
            boolean keyDown = mc.gameSettings.keyBindJump.isKeyDown();
            if (!keyDown && !mc.thePlayer.onGround) {
               mc.thePlayer.motionY = (-100.0);
               this.resetState2();
            }
         }
   }

   public FastFall() {
      super("FastFall", "Fall extremely fast.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NONE);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      
      activeState = false;
      super.onDisable();
   }
}
