package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;

// $VF: synthetic class
public final class GuiServerName$1 implements GuiLinkedWorlds$Callback {
   transient GuiServerName guiServerName;

   @Override
   public void updateState() {
      
      GuiServerName.resolveMinecraft2(this.guiServerName).displayGuiScreen(null);
   }

   @Override
   public void updateString(String str) {
      
      
      WDLManager.worldDownloaderERROR = str;
      WDLManager.hasEmpty = true;
      WDLManager.hasProperties2 = true;
      WDLManager.properties = WDLManager.resolveProperties(str);
      GuiServerName.resolveMinecraft2(this.guiServerName).displayGuiScreen(this.guiServerName);
   }

   GuiServerName$1(GuiServerName guiServerName2) {
      this.guiServerName = guiServerName2;
      
   }
}
