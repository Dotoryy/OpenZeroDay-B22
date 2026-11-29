package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;
import net.minecraft.client.resources.I18n;

// $VF: synthetic class
public final class GuiServerName$2 implements GuiWdlMultiworld$Callback {
   transient GuiServerName guiServerName;

   static final GuiServerName resolveGuiServerName(GuiServerName$2 guiServerName2) {
      return guiServerName2.guiServerName;
   }

   @Override
   public void updateFlag(boolean enabled) {
      
      
      
      
      
      WDLManager.hasEmpty = enabled;
      
      boolean hasEmpty = WDLManager.hasEmpty;
      if (WDLManager.hasEmpty) {
            GuiServerName.resolveMinecraft2(this.guiServerName)
               .displayGuiScreen(
                  new GuiLinkedWorlds(I18n.format("wdl.gui.multiworldSelect.title.changeOptions"), new GuiServerName$2$1(this))
               );
            return;
         }

         WDLManager.properties2.setProperty("LinkedWorlds", "");
         WDLManager.updateState2();
         hasEmpty = true;

      WDLManager.hasProperties2 = hasEmpty;
      GuiServerName.resolveMinecraft2(this.guiServerName).displayGuiScreen(this.guiServerName);
   }

   @Override
   public void updateState2() {
      
      GuiServerName.resolveMinecraft2(this.guiServerName).displayGuiScreen(null);
   }

   GuiServerName$2(GuiServerName guiServerName2) {
      this.guiServerName = guiServerName2;
      
   }
}
