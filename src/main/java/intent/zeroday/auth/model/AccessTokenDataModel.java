package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class AccessTokenDataModel {
   @Expose
   @SerializedName("access_token")
   public String accessToken;

   private AccessTokenDataModel() {
   }
}
