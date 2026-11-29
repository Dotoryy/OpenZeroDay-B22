package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class NameDataModel {
   @SerializedName("name")
   @Expose
   private String name;

   private NameDataModel() {
   }

   public static final String resolveString(NameDataModel nameDataModel) {
      return nameDataModel.name;
   }
}
