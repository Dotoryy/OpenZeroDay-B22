package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import net.minecraft.init.Blocks;

public final class Ice extends Module {
   
   public transient boolean walkfastoniceField;
   
   public static boolean activeState;
   

   static {
      activeState = false;
   }




   @Override
   public void updateState() {
      
      if (this.isEnabled()) {
         if (this.walkfastoniceField) {
            Blocks.ice.slipperiness = 0.4F;
            Blocks.packed_ice.slipperiness = 0.4F;
            this.resetState2();
         } else {
            Blocks.ice.slipperiness = 0.89F;
            Blocks.packed_ice.slipperiness = 0.89F;
         }
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
      Blocks.ice.slipperiness = 0.89F;
      Blocks.packed_ice.slipperiness = 0.89F;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   

   public Ice() {
      super("Ice", "Walk fast on ice.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.walkfastoniceField = true;
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP);
      this.updateState13();
   }
}
