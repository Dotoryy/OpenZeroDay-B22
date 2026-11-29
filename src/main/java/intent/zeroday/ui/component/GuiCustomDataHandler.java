package intent.zeroday.ui.component;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class GuiCustomDataHandler extends GuiCustomAnimationTimer {
   @Expose
   @SerializedName("id")
   private String id;
   @Expose
   @SerializedName("url")
   private String url;

   public void setUrl(String url) {
      this.url = url;
   }

   public String getUrl() {
      return this.url;
   }

   public String getId() {
      return this.id;
   }

   public void setId(String id) {
      this.id = id;
   }

   @Override
   public String getUrl2() {
      return this.url;
   }
}
