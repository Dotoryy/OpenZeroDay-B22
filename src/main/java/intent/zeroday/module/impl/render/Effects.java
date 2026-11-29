package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class Effects extends Module {
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public Effects() {
      super("Effects", "Render potion effects onto side of the screen.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }
}
