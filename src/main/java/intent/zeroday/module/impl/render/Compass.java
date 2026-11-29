package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;

public final class Compass extends Module {
   public transient ModeSetting jelloSetting;
   public static boolean activeState = false;

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public Compass() {
      super("Compass", "Show looking direction in place of the boss health bar.", 0, -597760, Category.RENDER);
      
      
      
      this.jelloSetting = new ModeSetting("Theme", this, "Automatic", "ZeroDay", "Jello");
      this.updateState13();
   }
}
