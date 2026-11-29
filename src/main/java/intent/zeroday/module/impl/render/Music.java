package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import net.minecraft.client.Minecraft;

public final class Music extends Module {
   public static boolean activeState;
   
   
   public transient BooleanSetting autoPlaySetting;
   
   public static boolean activeState2;

   @Override
   public void onEnable() {
      
      
      
      Minecraft mcClient = mc;
      if (mc.theWorld == null) {
            return;
         }

         mcClient = mc;

      mcClient.displayGuiScreen(ZeroDayClient.guiMusicPlayer);
      this.setEnabled(false);
   }

   public Music() {
      super("Music", "Allows you to stream music from the internet.", 50, -597760, Category.RENDER);
      
      
      
      this.autoPlaySetting = new BooleanSetting("AutoPlay", true, this);
      this.updateState13();
   }

   static {
      activeState = false;
      activeState2 = false;
   }




   
}
