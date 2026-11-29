package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class GuiApiDataHelper {
   private transient GuiApiHelper guiApiHelper;
   @Expose
   @SerializedName("premium")
   private boolean premium;
   @SerializedName("premium_name")
   @Expose
   private String premiumName;
   @SerializedName("expires")
   @Expose
   private String expires;
   @SerializedName("username")
   @Expose
   private String username;

   public String getExpires() {
      return this.expires;
   }

   public GuiApiDataHelper(String username, boolean premium, String premiumName, String expires, GuiApiHelper guiApiHelper2) {
      this.username = username;
      this.premium = premium;
      this.premiumName = premiumName;
      this.expires = expires;
      this.guiApiHelper = guiApiHelper2;
   }

   public void setGuiApiHelper(GuiApiHelper guiApiHelper3) {
      this.guiApiHelper = guiApiHelper3;
   }

   public GuiApiHelper getGuiApiHelper() {
      return this.guiApiHelper;
   }

   public String getPremiumName() {
      return this.premiumName;
   }

   public boolean isPremium() {
      return this.premium;
   }

   public String getUsername() {
      return this.username;
   }

   public GuiApiDataHelper() {
   }

   public AltVerifyStatus getAltVerifyStatus() {
      return AltVerifyStatus.valueOf(this.premiumName.toUpperCase());
   }
}
