package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import net.minecraft.client.Minecraft;

public final class SlideGUI extends Module {
   public static boolean activeState = false;
   public static boolean activeState2 = false;

   @Override
   public void onEnable() {
      
      
      
      Minecraft mcClient = mc;
      if (mc.theWorld == null) {
            return;
         }

         mcClient = mc;

      mcClient.displayGuiScreen(ZeroDayClient.guiSlideClickGui);
      this.setEnabled(false);
   }

   public SlideGUI() {
      super("SlideGUI", "Cleanly manager your hacks.", 41, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }
}
