package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.screen.GuiCustomWidget;
import net.minecraft.client.Minecraft;

public final class HentaiExplorer extends Module {
   public static HentaiExplorer hentaiExplorer;
   public transient NumberSetting volumeSetting;
   public static boolean activeState = false;
   public static GuiCustomWidget guiCustomWidget;

   @Override
   public void onEnable() {
      
      
      
      
      Minecraft mcClient = mc;
      if (mc.theWorld == null) {
            return;
         }

         mcClient = mc;

      mcClient.displayGuiScreen(guiCustomWidget = new GuiCustomWidget(null));
      this.setEnabled(false);
   }

   public HentaiExplorer() {
      super("HentaiExplorer", "Browse through thousands of currated hentai pieces.", 0, -597760, Category.RENDER);
      
      
      
      this.volumeSetting = new NumberSetting("Volume", 50.0, 0.0, 100.0, 1.0, "%", this);
      this.updateState13();
      hentaiExplorer = this;
   }

   public static final void updateState2() {
      
      
      mc.displayGuiScreen(guiCustomWidget);
   }
}
