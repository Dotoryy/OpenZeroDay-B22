package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class NoFov extends Module {
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public NoFov() {
      super("NoFov", "Removes FOV changes that deviate from settings.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }
}
