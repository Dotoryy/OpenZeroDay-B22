package intent.zeroday.auth.model;

import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

public final class AuthAccountServicePassword extends AbstractAltAccount {
   
   private transient PasswordInfoDataModel passwordInfoDataModel;
   private transient GuiApiDataHelper guiApiDataHelper;

   

   

   public AuthAccountServicePassword(GuiApiDataHelper guiApiDataHelper2) {
      this.guiApiDataHelper = guiApiDataHelper2;
   }

   public PasswordInfoDataModel getPasswordInfoDataModel() {
      return this.passwordInfoDataModel;
   }

   @Override
   public void syncStorage() {
      
      Gson gson2 = AuthAccountService.getAuthAccountService().gson;

      try {
         AuthAccountService authAccountService = AuthAccountService.getAuthAccountService();
         AuthAccountService.getAuthAccountService().getClass();
         URL urL = new URL(authAccountService.transformString("http://api.thealtening.com/v1/generate", this.guiApiDataHelper.getGuiApiHelper()));
         this.passwordInfoDataModel = (PasswordInfoDataModel)gson2.fromJson(new InputStreamReader(urL.openStream()), PasswordInfoDataModel.class);
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }
}
