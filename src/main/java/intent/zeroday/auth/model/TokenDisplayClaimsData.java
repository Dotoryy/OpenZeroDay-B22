package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class TokenDisplayClaimsData {
   @Expose
   @SerializedName("Token")
   public String token;
   @SerializedName("DisplayClaims")
   @Expose
   public XuiDataModel displayClaims;

   private TokenDisplayClaimsData() {
   }
}
