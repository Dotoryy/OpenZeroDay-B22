package intent.zeroday.wdl.handler;
import intent.zeroday.util.GuiLinkedWorldsInner3Helper;


import intent.zeroday.ui.screen.GuiWdlMultiworld$Callback;
import intent.zeroday.ui.screen.GuiLinkedWorlds;
import intent.zeroday.wdl.WDLManager;
import net.minecraft.client.resources.I18n;

public final class WdlMultiworldSelectHelper implements GuiWdlMultiworld$Callback {
   @Override
   public void updateFlag(boolean enabled) {
      
      
      
      
      
      
      WDLManager.hasEmpty = enabled;
      
      boolean hasEmpty = WDLManager.hasEmpty;
      if (WDLManager.hasEmpty) {
            WDLManager.minecraft
               .displayGuiScreen(new GuiLinkedWorlds(I18n.format("wdl.gui.multiworldSelect.title.startDownload"), new GuiLinkedWorldsInner3Helper(this)));
            return;
         }

         WDLManager.properties2.setProperty("LinkedWorlds", "");
         WDLManager.updateState2();
         hasEmpty = true;

      WDLManager.hasProperties2 = hasEmpty;
      WDLManager.minecraft.displayGuiScreen(null);
      WDLManager.syncStorage();
   }

   @Override
   public void updateState2() {
      
      
      WDLManager.minecraft.displayGuiScreen(null);
      WDLManager.updateState5();
   }
}
