package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class ResumeDig extends Module {
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      activeState = true;
   }

   public ResumeDig() {
      super("ResumeDig", "Don't lose block dig progress if you look away.", 0, -597760, Category.ZERODAYS);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
