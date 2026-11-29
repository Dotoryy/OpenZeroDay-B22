package intent.zeroday.auth.model;

import com.google.gson.annotations.SerializedName;

public final class XYDataModel {
   @SerializedName("x")
   public int x;
   @SerializedName("y")
   public int y;
   

   @Override
   public String toString() {
      return this.x + ", " + this.y;
   }

   

   
}
