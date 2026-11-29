package intent.zeroday.wdl.handler;

import intent.zeroday.ui.screen.GuiLinkedWorlds$Callback;
import intent.zeroday.wdl.WDLManager;

public final class WDLManagerGuiLinked implements GuiLinkedWorlds$Callback {
   @Override
   public void updateString(String str) {
      
      
      WDLManager.worldDownloaderERROR = str;
      WDLManager.hasEmpty = true;
      WDLManager.hasProperties2 = true;
      WDLManager.minecraft.displayGuiScreen(null);
      WDLManager.syncStorage();
   }

   @Override
   public void updateState() {
      
      
      WDLManager.minecraft.displayGuiScreen(null);
      WDLManager.updateState5();
   }
}
