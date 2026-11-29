package intent.zeroday.util;

import intent.zeroday.wdl.WDLManager;
import java.util.Iterator;
import java.util.List;

public final class GuiUpdateUpdateAllow extends Thread {
   private static volatile List<GuiUpdateReleaseHelper> entries;
   private static String compokechu22WorldDownloaderwikiText = "https://github.com/pokechu22/WorldDownloader/wiki";
   private static String labelText = "http://www.minecraftforum.net/forums/mapping-and-modding/minecraft-mods/2520465#Usage";
   private static volatile boolean activeState = false;
   private static String ioWorldDownloaderredistributionText = "http://pokechu22.github.io/WorldDownloader/redistribution";
   private static volatile boolean activeState2 = false;
   private static String compokechu22WorldDownloaderText = "https://github.com/pokechu22/WorldDownloader";
   private static String labelText2 = "http://www.minecraftforum.net/forums/mapping-and-modding/minecraft-mods/mods-discussion/2314237";
   private static volatile boolean activeState3 = false;
   private static volatile GuiUpdateReleaseHelper guiUpdateReleaseHelper;
   private static volatile String labelText3 = null;

   public static final void updateState() {
      
      
      if (!activeState) {
         activeState = true;
         new GuiUpdateUpdateAllow().start();
      }
   }

   public static final boolean isActive() {
      
      
      if (guiUpdateReleaseHelper == null) {
         return false;
      }

      GuiUpdateReleaseHelper guiUpdateReleaseHelper2 = getGuiUpdateReleaseHelper2();
      return guiUpdateReleaseHelper2 == null ? false : guiUpdateReleaseHelper != guiUpdateReleaseHelper2;
   }

   public static final boolean isActiveState3() {
      return activeState3;
   }

   public static final List<GuiUpdateReleaseHelper> getEntries() {
      return entries;
   }

   public static final GuiUpdateReleaseHelper getGuiUpdateReleaseHelper2() {
      
      
      
      if (entries == null) {
         return null;
      }

      if (guiUpdateReleaseHelper == null) {
         return null;
      }

      String str = WDLManager.getString();
      boolean enabled = WDLManager.properties4.getProperty("UpdateAllowBetas").equals("true");
      boolean enabled2 = WDLManager.properties4.getProperty("UpdateMinecraftVersion").equals("client");
      boolean enabled3 = WDLManager.properties4.getProperty("UpdateMinecraftVersion").equals("server");
      Iterator iter = entries.iterator();

      while (true) {
         GuiUpdateReleaseHelper guiUpdateReleaseHelper3;
         while (true) {
            if (!iter.hasNext()) {
               return null;
            }

            guiUpdateReleaseHelper3 = (GuiUpdateReleaseHelper)iter.next();
            if (guiUpdateReleaseHelper3.guiMainMenuExt != null && (!guiUpdateReleaseHelper3.prereleaseField || enabled)) {
               if (enabled2) {
                  if (!guiUpdateReleaseHelper3.guiMainMenuExt.minecraftText.equals(str)) {
                     continue;
                  }
                  break;
               } else {
                  if (!enabled3) {
                     break;
                  }

                  boolean enabled4 = false;
                  String[] textArr = guiUpdateReleaseHelper3.guiMainMenuExt.minecraftcompatiBleField;
                  int length = guiUpdateReleaseHelper3.guiMainMenuExt.minecraftcompatiBleField.length;

                  for (int idx = 0; idx < length; idx++) {
                     String str2 = textArr[idx];
                     if (str2.equals(str)) {
                        enabled4 = true;
                        break;
                     }
                  }

                  if (enabled4) {
                     break;
                  }
               }
            }
         }

         if (entries.indexOf(guiUpdateReleaseHelper3) <= entries.indexOf(guiUpdateReleaseHelper)) {
            return guiUpdateReleaseHelper3;
         }
      }
   }

   public static final GuiUpdateReleaseHelper getGuiUpdateReleaseHelper() {
      return guiUpdateReleaseHelper;
   }

   public static final boolean isActiveState2() {
      return activeState2;
   }

   private GuiUpdateUpdateAllow() {
      super("WorldDownloader update check thread");
      
   }

   public static final String getLabelText3() {
      return labelText3;
   }

   @Override
   public void run() {
   }
}
