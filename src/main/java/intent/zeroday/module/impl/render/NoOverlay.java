package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class NoOverlay extends Module {
   public static boolean activeState = false;

   public NoOverlay() {
      super("NoOverlay", "See through water, fire, pumpkins, and lava.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
