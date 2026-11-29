package intent.zeroday.util;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.ui.component.GuiZeroModeType;


import intent.zeroday.ZeroDayClient;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;

public final class AutoSettingsConfigurationUtil {
   public static final void updateString(String str) {
      new Thread((() -> AutoSettingsConfigurationUtil.writeString(str))).start();
   }

   private static final void writeString(String str) {
      
      
      

      EntityPlayerSP player;
      label32: {
         try {
            URL urL = new URL(str);
            String str2 = "";
            URLConnection urlConnection = urL.openConnection();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));

            String readLine;
            while ((readLine = bufferedReader.readLine()) != null) {
               str2 = str2 + readLine;
            }

            ZeroDayClient.configManager.updateConfigManagerDataUtil2(ZeroDayClient.configManager.resolveConfigManagerDataUtil(str2));
         } catch (Exception ex) {
            ex.printStackTrace();
            player = Minecraft.getMinecraft().thePlayer;
            

            if (player != null) {
               GuiZeroCustomUtil.handleString("Configuration Error", "Failed to download config", 2000L, GuiZeroModeType.IMPORTANT);
               return;
            }
         }

         player = Minecraft.getMinecraft().thePlayer;
      }

      if (player != null) {
         GuiZeroCustomUtil.handleString("Configuration", "Adjusted client to bypass", 2000L, GuiZeroModeType.INFO);
      }
   }
}
