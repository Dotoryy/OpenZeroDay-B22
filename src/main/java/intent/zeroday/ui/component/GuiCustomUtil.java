package intent.zeroday.ui.component;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.optifine.player.CapeUtils;

public final class GuiCustomUtil {
   public static String thePlayer;

   public static final void updateString(String str) {
      
      
      
      EntityPlayerSP player2 = Minecraft.getMinecraft().thePlayer;
      if (player2 == null) {
            return;
         }

         player2 = Minecraft.getMinecraft().thePlayer;

      thePlayer = str;
      CapeUtils.processAbstractClientPlayer(player2, str);
   }

   public static final void updateState() {
      
      
      
      EntityPlayerSP player3 = Minecraft.getMinecraft().thePlayer;
      if (player3 == null) {
            return;
         }

         thePlayer = null;
         player3 = Minecraft.getMinecraft().thePlayer;

      CapeUtils.processAbstractClientPlayer(player3, null);
   }
}
