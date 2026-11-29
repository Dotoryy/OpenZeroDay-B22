package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import java.util.HashMap;
import java.util.Map;

public final class GhostHand extends Module {
   
   
   
   public static boolean activeState;

   public GhostHand() {
      super("GhostHand", "Reach interactables through walls.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NCP);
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

   static {
      activeState = false;
   }



}
