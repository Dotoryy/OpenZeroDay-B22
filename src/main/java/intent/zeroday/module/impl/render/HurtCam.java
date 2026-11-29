package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import java.util.HashMap;
import java.util.Map;

public final class HurtCam extends Module {
   
   
   
   public static boolean activeState;

   @Override
   public void onEnable() {
      activeState = true;
   }

   static {
      activeState = false;
   }




   

   @Override
   public void onDisable() {
      activeState = false;
   }

   public HurtCam() {
      super("HurtCam", "Disable the camera shake when taking damage.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }
}
