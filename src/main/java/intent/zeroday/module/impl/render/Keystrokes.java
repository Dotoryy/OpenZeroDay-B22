package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.NumberSetting;

public final class Keystrokes extends Module {
   public transient NumberSetting keystrokesSetting;
   public static boolean activeState = false;
   public transient NumberSetting numberSetting;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public Keystrokes() {
      super("Keystrokes", "Shows what primary move keys you're pressing.", 0, -597760, Category.RENDER);
      
      
      
      this.keystrokesSetting = new NumberSetting("X", 5.0, 1.0, 1000.0, 0.5, this);
      this.numberSetting = new NumberSetting("Y", 150.0, 1.0, 1000.0, 0.5, this);
      this.updateState13();
   }
}
