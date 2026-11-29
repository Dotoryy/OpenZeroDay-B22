package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class IgnoreKick extends Module {
   public static boolean activeState;

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public IgnoreKick() {
      super("IgnoreKick", "Cancels server disconnects client-side", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateState13();
   }
}
