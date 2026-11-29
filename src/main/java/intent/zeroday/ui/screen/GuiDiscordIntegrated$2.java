package intent.zeroday.ui.screen;

import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import intent.zeroday.browser.GuiDiscordLoginHelper;
import intent.zeroday.browser.GuiDiscordHelper;
import intent.zeroday.browser.GuiDiscordHelperUtil;
import net.minecraft.client.main.Main;

// $VF: synthetic class
public final class GuiDiscordIntegrated$2 extends GuiDiscordHelper {
   transient GuiDiscordIntegrated guiDiscordIntegrated;

   @Override
   public void updateState() {
      if (!this.isActive()) {
         this.updateFlag(true);
         new Thread(this::updateState2).start();
      }
   }

   private void updateState2() {
      
      
      
      
      GuiDiscordIntegrated.guiDiscordDataModel = new GuiDiscordLoginHelper().resolveGuiDiscordDataModel2(this.guiDiscordIntegrated.customGuiTextField.getText());
      if (GuiDiscordIntegrated.guiDiscordDataModel == GuiDiscordLoginHelper.guiDiscordDataModel) {
         GuiZeroCustomUtil.handleString2("Login Error", "Email or password was incorrect.", GuiZeroModeType.IMPORTANT, GuiDiscordIntegrated.class);
      } else if (GuiDiscordIntegrated.guiDiscordDataModel == GuiDiscordLoginHelper.guiDiscordDataModel2) {
         GuiZeroCustomUtil.handleString2("Account Error", "Unable to parse account data.", GuiZeroModeType.IMPORTANT, GuiDiscordIntegrated.class);
      } else if (GuiDiscordIntegrated.guiDiscordDataModel != null) {
         Main.intentApiKey = this.guiDiscordIntegrated.customGuiTextField.getText();
         GuiZeroCustomUtil.handleString2(
            "Intent.Store", "Logged into " + GuiDiscordIntegrated.guiDiscordDataModel.username, GuiZeroModeType.INFO, GuiDiscordIntegrated.class
         );
         GuiDiscordIntegrated.resolveList(this.guiDiscordIntegrated).clear();
         this.resetState2();
         this.guiDiscordIntegrated.guiDiscordHelper.resetState3();
      }

      GuiDiscordIntegrated.hasLoggedIn = GuiDiscordIntegrated.guiDiscordDataModel.loggedIn;
      this.updateFlag(false);
   }

   GuiDiscordIntegrated$2(GuiDiscordIntegrated guiDiscordIntegrated2, GuiDiscordHelperUtil guiDiscordHelperUtil) {
      super(guiDiscordHelperUtil);
      this.guiDiscordIntegrated = guiDiscordIntegrated2;
      
   }
}
