package intent.zeroday.auth.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.HashMap;
import java.util.Map;

public final class AuthAccountService {
   public transient Gson gson;
   public transient String comv1generateText;
   public transient String v196Text;
   public transient String comv1Text;
   private static AuthAccountService authAccountService;
   
   
   
   public transient String comv1licenseText;

   public AuthAccountService() {
      
      this.comv1Text = "http://api.thealtening.com/v1/";
      this.comv1generateText = "http://api.thealtening.com/v1/generate";
      this.comv1licenseText = "http://api.thealtening.com/v1/license";
      this.v196Text = "158.69.199.196";
      this.gson = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();
   }

   public static final AuthAccountService getAuthAccountService() {
      return authAccountService;
   }

   static {
      authAccountService = new AuthAccountService();
   }




   public String transformString(String str, GuiApiHelper guiApiHelper) {
      
      return str + "?info=true&token=" + guiApiHelper.getLabelText();
   }

   
}
