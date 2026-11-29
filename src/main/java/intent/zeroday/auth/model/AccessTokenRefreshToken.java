package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class AccessTokenRefreshToken {
   @Expose
   @SerializedName("access_token")
   public String accessToken;
   @SerializedName("refresh_token")
   @Expose
   public String refreshToken;

   private AccessTokenRefreshToken() {
   }
}
