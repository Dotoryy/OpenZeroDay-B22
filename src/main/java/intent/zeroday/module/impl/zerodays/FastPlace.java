package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;

public final class FastPlace extends Module {
   public static boolean hasMc;

   @Override
   public void updateState() {
      
      boolean enabled = this.isEnabled();
      if (!enabled) {
            return;
         }

         mc.rightClickDelayTimer = 0;
         enabled = mc.gameSettings.keyBindUseItem.isKeyDown();

      if (enabled) {
         this.resetState2();
      }
   }

   public FastPlace() {
      super("FastPlace", "Place blocks faster than normal.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NCP, Module$StateType.CUBECRAFT);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      hasMc = true;
   }

   @Override
   public void onDisable() {
      mc.rightClickDelayTimer = 4;
      hasMc = false;
   }
}
