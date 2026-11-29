package intent.zeroday.ui.component;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import intent.zeroday.ui.anim.AnimationTimer;

public final class GuiCustomDataEntry {
   @Expose
   @SerializedName("title")
   private String title;
   public transient String labelText = "";
   public transient AnimationTimer animationTimer;
   public transient AnimationTimer animationTimer2 = new AnimationTimer();
   @SerializedName("link")
   @Expose
   private String link;

   public GuiCustomDataEntry() {
      this.animationTimer = new AnimationTimer();
   }

   public String getLink() {
      return this.link;
   }

   public void setTitle(String title) {
      this.title = title;
   }

   public String getTitle() {
      return this.title;
   }

   public void setLink(String link) {
      this.link = link;
   }
}
