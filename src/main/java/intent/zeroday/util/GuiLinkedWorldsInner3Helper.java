package intent.zeroday.util;
import intent.zeroday.wdl.handler.WdlMultiworldSelectHelper;


import intent.zeroday.ui.screen.GuiLinkedWorlds$Callback;
import intent.zeroday.wdl.WDLManager;

public final class GuiLinkedWorldsInner3Helper implements GuiLinkedWorlds$Callback {
   public transient WdlMultiworldSelectHelper wdlMultiworldSelectHelper;

   @Override
   public void updateState() {
      
      
      WDLManager.minecraft.displayGuiScreen(null);
      WDLManager.updateState5();
   }

   @Override
   public void updateString(String str) {
      
      
      WDLManager.worldDownloaderERROR = str;
      WDLManager.hasEmpty = true;
      WDLManager.hasProperties2 = true;
      WDLManager.minecraft.displayGuiScreen(null);
      WDLManager.syncStorage();
   }

   public GuiLinkedWorldsInner3Helper(WdlMultiworldSelectHelper wdlMultiworldSelectHelpe) {
      this.wdlMultiworldSelectHelper = wdlMultiworldSelectHelpe;
      
   }
}
