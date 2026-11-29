package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class GuiModernDataModel {
   @Expose
   @SerializedName("x")
   public float x;
   @Expose
   @SerializedName("name")
   public String name;
   @SerializedName("y")
   @Expose
   public float y;
   @Expose
   @SerializedName("open")
   public boolean open;

   public GuiModernDataModel(String name, float amountF, float amountF2, boolean open) {
      this.name = name;
      this.x = amountF;
      this.y = amountF2;
      this.open = open;
   }
}
