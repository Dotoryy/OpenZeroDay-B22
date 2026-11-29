package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class UhsDataModel {
   @SerializedName("uhs")
   @Expose
   private String uhs;

   private UhsDataModel() {
   }

   public static final String resolveString(UhsDataModel uhsDataModel) {
      return uhsDataModel.uhs;
   }
}
