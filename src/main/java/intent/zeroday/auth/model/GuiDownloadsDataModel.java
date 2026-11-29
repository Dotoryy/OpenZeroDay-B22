package intent.zeroday.auth.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class GuiDownloadsDataModel {
   @Expose
   @SerializedName("data")
   private String data;
   @Expose
   @SerializedName("stillValid")
   private boolean stillValid;

   public boolean isStillValid() {
      return this.stillValid;
   }

   public void setStillValid(boolean stillValid) {
      this.stillValid = stillValid;
   }

   public String getData() {
      return this.data;
   }

   public void setData(String data) {
      this.data = data;
   }
}
