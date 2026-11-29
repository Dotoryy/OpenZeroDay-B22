package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;

public final class Cape extends Module {
   public static boolean activeState = false;
   public transient ModeSetting fillSetting;

   public Cape() {
      super("Cape", "Custom player cape.", 0, -597760, Category.RENDER);
      
      
      
      this.fillSetting = new ModeSetting("Display", this, "Contain", "Fill");
      this.updateState13();
   }
}
