package intent.zeroday.module.impl.meme;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class _360Item extends Module {
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public _360Item() {
      super("360Item", "Turns all your items into fidget spinners.", 0, -37376, Category.MEME);
      
      
      
      this.updateState13();
   }
}
