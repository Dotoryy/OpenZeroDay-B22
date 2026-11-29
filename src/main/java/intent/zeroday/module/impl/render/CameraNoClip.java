package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;

public final class CameraNoClip extends Module {
   public static boolean activeState = false;

   public CameraNoClip() {
      super("CameraNoClip", "Your third person perspective clips through walls.", 0, -597760, Category.RENDER);
      
      
      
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
