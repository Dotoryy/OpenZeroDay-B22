package intent.zeroday.util;
import intent.zeroday.auth.model.AbstractAltAccount;
import intent.zeroday.auth.model.AuthAccountService;


import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

public final class GuiDownloadsAuthAccount extends AbstractAltAccount {
   
   private transient String labelText;
   public transient GuiDownloadsDataUtil guiDownloadsDataUtil;

   @Override
   public void syncStorage() {
      Gson gson2 = AuthAccountService.getAuthAccountService().gson;

      try {
         URL urL = new URL("https://api.shop.thealtening.com/order/" + this.labelText);
         this.guiDownloadsDataUtil = (GuiDownloadsDataUtil)gson2.fromJson(new InputStreamReader(urL.openStream()), GuiDownloadsDataUtil.class);
      } catch (IOException ioException) {
         ioException.printStackTrace();
      }
   }

   

   public GuiDownloadsAuthAccount(String labelText) {
      this.labelText = labelText;
   }

   
}
