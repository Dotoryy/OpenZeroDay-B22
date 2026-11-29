package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class Draw3DPlayer extends Module {
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      
      activeState = true;
      if (Chams.activeState) {
         ZeroDayClient.updateString(".t chams");
      }
   }

   public Draw3DPlayer() {
      super("Draw3DPlayer", "Render a mini model of the player.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
