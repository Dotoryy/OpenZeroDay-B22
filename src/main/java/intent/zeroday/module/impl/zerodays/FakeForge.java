package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import java.util.HashMap;
import java.util.Map;

public final class FakeForge extends Module {
   
   
   public static boolean activeState;
   

   

   public FakeForge() {
      super("FakeForge", "Tells the server you're using Forge Mod Loader.", 0, -597760, Category.ZERODAYS);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.NONE);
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
