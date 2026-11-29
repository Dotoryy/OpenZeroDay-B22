package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ServerListEntryLanDetected;
import net.minecraft.client.gui.ServerListEntryNormal;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;

public final class ServerUtil {
   
   private static ServerListEntryNormal serverListEntryNormal;
   private static String v125565Text = "127.0.0.1:25565";
   
   

   public static final String getV125565Text() {
      return v125565Text;
   }

   public static final void resetState() {
      
      v125565Text = "127.0.0.1:25565";
   }

   public static final void handleGuiListExtendedIGuiListEntry(IGuiListEntry iGuiListEntry, GuiMultiplayer guiMultiplayer) {
      
      
      
      
      if (iGuiListEntry instanceof ServerListEntryNormal) {
         v125565Text = ((ServerListEntryNormal)iGuiListEntry).getServerData().serverIP;
         if (!v125565Text.contains(":")) {
            v125565Text = String.valueOf(v125565Text) + ":25565";
         }

         serverListEntryNormal = (ServerListEntryNormal)(
            guiMultiplayer.serverListSelector.getSelectedSlotIndex() < 0 ? null : guiMultiplayer.serverListSelector.getListEntry(guiMultiplayer.serverListSelector.getSelectedSlotIndex())
         );
      } else if (iGuiListEntry instanceof ServerListEntryLanDetected) {
         v125565Text = ((ServerListEntryLanDetected)iGuiListEntry).getLanServer().getServerIpPort();
         serverListEntryNormal = new ServerListEntryNormal(guiMultiplayer, new ServerData("LAN-Server", v125565Text, false));
      }
   }

   public static final void updateGuiMultiplayer(GuiMultiplayer guiMultiplayer2) {
      
      
      if (serverListEntryNormal != null) {
         v125565Text = serverListEntryNormal.getServerData().serverIP;
         if (!v125565Text.contains(":")) {
            v125565Text = String.valueOf(v125565Text) + ":25565";
         }

         guiMultiplayer2.connectToServer(serverListEntryNormal.getServerData());
      }
   }

   

   public static final boolean isActive() {
      return serverListEntryNormal != null;
   }

   public static final ServerData getServerData() {
      return serverListEntryNormal.getServerData();
   }

   public static final void updateString(String str) {
      
      v125565Text = "127.0.0.1:" + str;
   }

   

   public static final void updateGuiScreen(GuiScreen guiScreen) {
      
      
      
      if (serverListEntryNormal != null) {
         v125565Text = serverListEntryNormal.getServerData().serverIP;
         if (!v125565Text.contains(":")) {
            v125565Text = String.valueOf(v125565Text) + ":25565";
         }

         Minecraft mcClient = Minecraft.getMinecraft();
         mcClient.displayGuiScreen(new GuiConnecting(guiScreen, mcClient, serverListEntryNormal.getServerData()));
      }
   }

   public static final void handleGuiMultiplayer(GuiMultiplayer guiMultiplayer3, ServerData serverData) {
      
      
      v125565Text = serverData.serverIP;
      if (!v125565Text.contains(":")) {
         v125565Text = String.valueOf(v125565Text) + ":25565";
      }

      serverListEntryNormal = new ServerListEntryNormal(guiMultiplayer3, serverData);
   }

   

   public static final void handleGuiScreen(GuiScreen guiScreen2, boolean enabled) {
      
      
      
      if (serverListEntryNormal != null) {
         v125565Text = serverListEntryNormal.getServerData().serverIP;
         if (!v125565Text.contains(":")) {
            v125565Text = String.valueOf(v125565Text) + ":25565";
         }

         Minecraft mcClient2 = Minecraft.getMinecraft();
         mcClient2.displayGuiScreen(new GuiConnecting(guiScreen2, mcClient2, serverListEntryNormal.getServerData(), enabled));
      }
   }
}
