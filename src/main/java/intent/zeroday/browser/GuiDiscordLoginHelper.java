package intent.zeroday.browser;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import intent.zeroday.util.StoreApi;
import intent.zeroday.browser.GuiDiscordDataModel;
import intent.zeroday.ui.component.GuiCustomHttpPipeline;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;


public final class GuiDiscordLoginHelper implements StoreApi {
   public static GuiDiscordDataModel guiDiscordDataModel = new GuiDiscordDataModel();
   public static String loginKeyText = "login?key=%s";
   
   
   
   public static String loginEmailText = "login?email=%s&password=%s";
   public static GuiDiscordDataModel guiDiscordDataModel2 = new GuiDiscordDataModel();

   

   

   @Deprecated
   public GuiDiscordDataModel resolveGuiDiscordDataModel(String encode, String encode2) {
        
        
        try {
            Object target;
            String transformString2;
            block6: {
                encode = URLEncoder.encode(encode, StandardCharsets.UTF_8.toString());
                encode2 = URLEncoder.encode(encode2, StandardCharsets.UTF_8.toString());
                transformString2 = GuiCustomHttpPipeline.transformString2(String.format("login?email=%s&password=%s", encode, encode2));
                target = transformString2;
                
                if (!((String)target).equals("Invalid Login Credentials")) break block6;
                return guiDiscordDataModel;
            }
            try {
                target = new Gson().fromJson(transformString2, GuiDiscordDataModel.class);
                return (GuiDiscordDataModel)target;
            }
            catch (JsonSyntaxException jsonSyntaxException) {
                jsonSyntaxException.printStackTrace();
                return guiDiscordDataModel2;
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return guiDiscordDataModel;
        }
    }

   public GuiDiscordDataModel resolveGuiDiscordDataModel2(String y) {
      guiDiscordDataModel2 = new GuiDiscordDataModel();
      return guiDiscordDataModel2;
   }

   
}
