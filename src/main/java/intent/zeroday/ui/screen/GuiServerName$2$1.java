package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;

// $VF: synthetic class
public final class GuiServerName$2$1 implements GuiLinkedWorlds$Callback {
   transient GuiServerName$2 guiServerName2;

   @Override
   public void updateState() {
      
      GuiServerName.resolveMinecraft2(GuiServerName$2.resolveGuiServerName(this.guiServerName2)).displayGuiScreen(null);
   }

   @Override
   public void updateString(String str) {
      
      
      WDLManager.worldDownloaderERROR = str;
      WDLManager.hasEmpty = true;
      WDLManager.hasProperties2 = true;
      WDLManager.properties = WDLManager.resolveProperties(str);
      GuiServerName.resolveMinecraft2(GuiServerName$2.resolveGuiServerName(this.guiServerName2)).displayGuiScreen(GuiServerName$2.resolveGuiServerName(this.guiServerName2));
   }

   GuiServerName$2$1(GuiServerName$2 guiServerName2) {
      this.guiServerName2 = guiServerName2;
      
   }
}
