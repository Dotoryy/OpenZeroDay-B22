package intent.zeroday.util;
import intent.zeroday.auth.model.CloudAccountTier;
import intent.zeroday.auth.model.CloudConfigVisibility;
import intent.zeroday.ui.component.GuiConfigException;
import intent.zeroday.ui.component.GuiConfigModeType;


import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;

public final class ResultsHelper {
   private transient OptionHelperUtil optionHelperUtil;
   private transient String locationText;
   private transient GuiConfigModeType expirationGuiConfigModeType;
   
   private transient String emailText;
   private transient CloudConfigVisibility cloudConfigVisibility;
   
   
   private transient URL avatarUrlField;
   private transient CloudAccountTier cloudAccountTier;
   public static String nameText;
   private transient URL websiteURL;
   private transient String nameText2;
   private transient String nameText3;
   private transient String apiUserText;

   protected String getApiUserText() {
      return this.apiUserText;
   }

   public HttpPipelineExtClient[] resolveHttpPipelineExtClientArray(int value) throws GuiConfigException {
      
      
      
      return this.optionHelperUtil
         .resolveHttpPipelineExtClientArray(
            this.optionHelperUtil
               .getHttpUtilExt()
               .resolveHttpUtilExt("api_results_limit", value)
               .resolveHttpUtilExt("api_option", "list")
               .getStringArray()
         );
   }

   public CloudConfigVisibility getCloudConfigVisibility() {
      return this.cloudConfigVisibility;
   }

   public HttpPipelineExtClient[] getHttpPipelineExtClientArray() throws GuiConfigException {
      
      
      return this.resolveHttpPipelineExtClientArray(Integer.MAX_VALUE);
   }

   public URL getAvatarUrlField() {
      return this.avatarUrlField;
   }

   public void updateHttpPipelineExtClient(HttpPipelineExtClient httpPipelineExtClient) throws GuiConfigException {
      
      
      this.updateString(httpPipelineExtClient.getKeyText());
   }

   public void updateString(String str) throws GuiConfigException {
      
      this.optionHelperUtil
         .getHttpUtilExt()
         .resolveHttpUtilExt("api_user_key", this.apiUserText)
         .resolveHttpUtilExt("api_paste_key", str)
         .resolveHttpUtilExt("api_option", "delete");
   }

   public String getNameText2() {
      return this.nameText2;
   }

   public String getEmailText() {
      return this.emailText;
   }

   public String getNameText3() {
      return this.nameText3;
   }

   public OptionHelper getOptionHelper() {
      return new OptionHelper(this.optionHelperUtil).resolveOptionHelper7(this);
   }

   static {
      nameText = "true";
   }




   public ResultsHelper(OptionHelperUtil optionHelperUtil2, String nameText3, String nameText2) throws GuiConfigException {
      
      
      
      
      this.optionHelperUtil = optionHelperUtil2;
      this.nameText3 = nameText3;
      this.nameText2 = nameText2;
      HttpUtilExt httpUtilExt = optionHelperUtil2.getHttpUtilExt();

      try {
         httpUtilExt.resolveHttpUtilExt2(new URL("http://pastebin.com/api/api_login.php"));
      } catch (MalformedURLException malformedURLException) {
      }

      httpUtilExt.resolveHttpUtilExt("api_user_name", nameText3);
      httpUtilExt.resolveHttpUtilExt("api_user_password", nameText2);
      this.apiUserText = httpUtilExt.getStringArray()[0];
      HttpUtilExt httpUtilExt2 = optionHelperUtil2.getHttpUtilExt();
      httpUtilExt2.resolveHttpUtilExt("api_user_key", this.apiUserText);
      httpUtilExt2.resolveHttpUtilExt("api_option", "userdetails");
      ConfigTemplateParser configTemplateParser = new ConfigTemplateParser(httpUtilExt2.getStringArray());
      configTemplateParser.updateStringArray(
         "expiration, avatar_url",
         "private",
         "website",
         "email",
         "location",
         "account_type"
      );
      HashMap map = configTemplateParser.getHashMap();

      for (String emailText : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (map.keySet())) {
         if (emailText.equals("expiration")) {
            this.expirationGuiConfigModeType = GuiConfigModeType.valueOf(emailText);
         } else if (emailText.equals("avatar_url")) {
            this.avatarUrlField = this.resolveURL(emailText);
         } else if (emailText.equals("private")) {
            this.cloudConfigVisibility = CloudConfigVisibility.resolveCloudConfigVisibility(Integer.parseInt(emailText));
         } else if (emailText.equals("website")) {
            this.websiteURL = this.resolveURL(emailText);
         } else if (emailText.equals("email")) {
            this.emailText = emailText;
         } else if (emailText.equals("location")) {
            this.locationText = emailText;
         } else if (emailText.equals("account_type")) {
            this.cloudAccountTier = CloudAccountTier.resolveCloudAccountTier(Integer.parseInt(emailText));
         }
      }
   }

   

   public URL getWebsiteURL() {
      return this.websiteURL;
   }

   public CloudAccountTier getAccountTypeClientModeType9() {
      return this.cloudAccountTier;
   }

   private URL resolveURL(String str) {
      try {
         return new URL(str);
      } catch (Exception ex) {
         ex.printStackTrace();
         return null;
      }
   }

   public String getLocationText() {
      return this.locationText;
   }

   

   public GuiConfigModeType getExpirationGuiConfigModeType() {
      return this.expirationGuiConfigModeType;
   }
}
