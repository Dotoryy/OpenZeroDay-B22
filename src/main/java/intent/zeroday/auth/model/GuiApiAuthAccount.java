package intent.zeroday.auth.model;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

public final class GuiApiAuthAccount extends AbstractAltAccount {
   private transient GuiApiDataHelper guiApiDataHelper;
   private transient GuiApiHelper guiApiHelper;
   

   public GuiApiAuthAccount(GuiApiHelper guiApiHelper2) {
      this.guiApiHelper = guiApiHelper2;
   }

   

   @Override
   public void syncStorage() {
      
      Gson gson2 = AuthAccountService.getAuthAccountService().gson;

      try {
         AuthAccountService authAccountService = AuthAccountService.getAuthAccountService();
         AuthAccountService.getAuthAccountService().getClass();
         URL urL = new URL(authAccountService.transformString("http://api.thealtening.com/v1/license", this.guiApiHelper));
         this.guiApiDataHelper = (GuiApiDataHelper)gson2.fromJson(new InputStreamReader(urL.openStream()), GuiApiDataHelper.class);
         this.guiApiDataHelper.setGuiApiHelper(this.guiApiHelper);
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }

   

   public GuiApiDataHelper getGuiApiDataHelper() {
      return this.guiApiDataHelper;
   }
}
