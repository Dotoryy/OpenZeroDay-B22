package intent.zeroday.auth.model;
import intent.zeroday.util.module.HypixelLvlN5zigCape;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class PasswordInfoDataModel {
   @SerializedName("password")
   @Expose
   private String password;
   @Expose
   @SerializedName("info")
   private HypixelLvlN5zigCape info;
   @Expose
   @SerializedName("username")
   private String username;
   @SerializedName("token")
   @Expose
   private String token;
   @Expose
   @SerializedName("expires")
   private String expires;
   
   @Expose
   @SerializedName("limit")
   private boolean limit;

   public HypixelLvlN5zigCape getInfo() {
      return this.info;
   }

   @Override
   public String toString() {
      return String.format("Account[%s:%s:%s:%s]", this.token, this.username, this.password, this.limit);
   }

   public String getToken() {
      return this.token;
   }

   public String getExpires() {
      return this.expires;
   }

   public String getUsername() {
      return this.username;
   }

   public boolean isLimit() {
      return this.limit;
   }

   public String getPassword() {
      return this.password;
   }

   

   @Override
   public boolean equals(Object target) {
      

      Object target2 = target;
      if (!(target2 instanceof PasswordInfoDataModel)) {
         return false;
      }

      PasswordInfoDataModel passwordInfoDataModel = (PasswordInfoDataModel)target;
      boolean enabled = passwordInfoDataModel.getUsername().equals(this.username);
      return enabled && passwordInfoDataModel.getToken().equals(this.token);
   }

   
}
