package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class NameIdDataModel {
   @Expose
   @SerializedName("name")
   public String name;
   @Expose
   @SerializedName("id")
   public String id;

   private NameIdDataModel() {
   }
}
