package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import java.util.HashMap;
import java.util.Map;

public final class EnchantMod extends Module {
   public static boolean activeState;
   
   
   

   @Override
   public void onDisable() {
      activeState = false;
   }

   

   @Override
   public void onEnable() {
      activeState = true;
   }

   static {
      activeState = false;
   }




   public EnchantMod() {
      super("EnchantMod", "Modify how enchantments look.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }
}
