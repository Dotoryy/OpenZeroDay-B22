package intent.zeroday.module.impl.player;

import intent.zeroday.event.impl.EventEntity;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class SafeWalk extends Module {
   public static boolean activeState = false;
   public static boolean activeState2 = false;

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void onEntity(EventEntity eventEntity) {
      eventEntity.setCancelled(true);
      this.resetState2();
   }

   public SafeWalk() {
      super("SafeWalk", "Don't walk off the edge of blocks.", 0, -13638656, Category.PLAYER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
