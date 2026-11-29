package intent.zeroday.ui.screen;

import intent.zeroday.browser.GuiDiscordHelper;
import intent.zeroday.browser.GuiDiscordHelperUtil;

// $VF: synthetic class
public final class GuiDiscordIntegrated$1 extends GuiDiscordHelper {
   transient GuiDiscordIntegrated guiDiscordIntegrated;

   GuiDiscordIntegrated$1(GuiDiscordIntegrated guiDiscordIntegrated2, GuiDiscordHelperUtil guiDiscordHelperUtil) {
      super(guiDiscordHelperUtil);
      this.guiDiscordIntegrated = guiDiscordIntegrated2;
      
   }

   @Override
   public void updateState() {
      
      GuiDiscordIntegrated.guiDiscordDataModel = null;
      GuiDiscordIntegrated.hasLoggedIn = false;
      this.resetState2();
      this.guiDiscordIntegrated.guiDiscordHelper2.resetState3();
      this.guiDiscordIntegrated.updateState3();
   }
}
