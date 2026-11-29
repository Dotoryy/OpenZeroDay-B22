package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import java.util.HashMap;
import java.util.Map;

public final class NoNameTags extends Module {
   
   
   
   public static boolean activeState;

   @Override
   public void onDisable() {
      activeState = false;
   }

   static {
      activeState = false;
   }




   public NoNameTags() {
      super("NoNameTags", "Remove player nametags.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }

   

   @Override
   public void onEnable() {
      activeState = true;
   }
}
