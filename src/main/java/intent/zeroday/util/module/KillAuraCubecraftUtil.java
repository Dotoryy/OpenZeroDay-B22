package intent.zeroday.util.module;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;

public final class KillAuraCubecraftUtil {
   public static boolean activeState;
   public static Minecraft minecraft;
   
   
   

   

   public static final void updateState() {
      
      

      try {
         activeState = isActive4();
      } catch (IOException ioException) {
      }
   }

   public static final boolean isActive() {
      
      if (minecraft.getCurrentServerData() == null) {
         return false;
      }

      String str = minecraft.isSingleplayer() ? "" : minecraft.getCurrentServerData().serverIP;
      return str.contains("cubecraft");
   }

   static {
      minecraft = Minecraft.getMinecraft();
   }




   public static final boolean isActive2() {
      
      if (minecraft.getCurrentServerData() == null) {
         return false;
      }

      String str = minecraft.isSingleplayer() ? "" : minecraft.getCurrentServerData().serverIP;
      return str.contains("mineplex");
   }

   public static final boolean isActive3() {
      
      
      
      
      return isActive5() || isActive2() || isActive();
   }

   private static final boolean canAcceptString(String str) {
      return str.toLowerCase().contains("hypixel");
   }

   public static final boolean isActive4() throws IOException {
      
      Path path = Paths.get(System.getenv("SystemDrive") + "\\Windows\\System32\\drivers\\etc\\hosts");
      return !Files.notExists(path) && Files.lines(path).anyMatch(KillAuraCubecraftUtil::canAcceptString);
   }

   

   public static final boolean isActive5() {
      
      if (minecraft.getCurrentServerData() == null) {
         return false;
      }

      String str = minecraft.isSingleplayer() ? "" : minecraft.getCurrentServerData().serverIP;
      return (str.endsWith(".hypixel.net") || str.equalsIgnoreCase("hypixel.net")) && !activeState;
   }

   public static final boolean isActive6() {
      
      if (minecraft.getCurrentServerData() == null) {
         return false;
      }

      String str = minecraft.isSingleplayer() ? "" : minecraft.getCurrentServerData().serverIP.toLowerCase();
      return str.contains("hypixel")
         || str.contains("mineplex")
         || str.contains("cubecraft")
         || str.contains("hive")
         || str.contains("redesky")
         || str.contains("mccentral")
         || str.contains("mc-central");
   }

   public static final String getString() {
      
      

      Minecraft mcClient = minecraft;
      String str;
      if (mcClient.isSingleplayer()) {
         str = minecraft.getIntegratedServer() != null && minecraft.getIntegratedServer().lanServerPing != null
            ? "127.0.0.1:" + minecraft.getIntegratedServer().lanServerPing.address
            : "";
      } else {
         ServerData serverData = minecraft.getCurrentServerData();
         if (serverData == null) {
            str = "";
         } else {
            ServerData serverData2 = minecraft.getCurrentServerData();
            str = serverData2.serverIP == null ? "" : minecraft.getCurrentServerData().serverIP;
         }
      }

      return str;
   }
}
