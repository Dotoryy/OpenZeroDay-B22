package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import net.minecraft.client.Minecraft;

public final class Dashboard extends Module {
   public static boolean activeState = false;
   public static boolean activeState2 = false;

   @Override
   public void onEnable() {
      
      
      
      Minecraft mcClient = mc;
      if (mc.theWorld == null) {
            return;
         }

         mcClient = mc;

      mcClient.displayGuiScreen(ZeroDayClient.guiZeroDayDashboard);
      this.toggle();
   }

   public Dashboard() {
      super("Dashboard", "Menu for loaded players, ZeroDay news, and more.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }
}
