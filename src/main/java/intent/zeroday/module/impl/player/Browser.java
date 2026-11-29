package intent.zeroday.module.impl.player;

import intent.zeroday.event.EventBus;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.browser.GuiBrowserModeType;
import intent.zeroday.browser.GuiBrowserShadowHelper;

public final class Browser extends Module {
   public static GuiBrowserShadowHelper guiBrowserShadowHelper;
   public transient NumberSetting opacitySetting;

   @Override
   public void onEnable() {
      
      
      
      GuiBrowserShadowHelper guiBrowserShadowHelper2 = guiBrowserShadowHelper;
      if (guiBrowserShadowHelper == null) {
            guiBrowserShadowHelper = new GuiBrowserShadowHelper(
               "Browser",
               80.0F,
               60.0F,
               320.0F,
               180.0F,
               160.0F,
               90.0F,
               640.0F,
               360.0F,
               4.0F,
               1.0F,
               true,
               true,
               true,
               true,
               true,
               true,
               GuiBrowserModeType.CORNER
            );
         }

         guiBrowserShadowHelper2 = guiBrowserShadowHelper;

      EventBus.register(guiBrowserShadowHelper2);
   }

   public Browser() {
      super("Browser", "Browse the web within ZeroDay and stream videos picture in picture.", 0, -13638656, Category.PLAYER);
      
      
      
      this.opacitySetting = new NumberSetting("Opacity", 100.0, 10.0, 100.0, 1.0, this);
      this.active12 = true;
      this.updateState13();
   }

   @Override
   public void onDisable() {
      EventBus.unregister(guiBrowserShadowHelper);
   }
}
