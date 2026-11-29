package intent.zeroday.ui.component;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class GuiCustomDataUtil extends GuiCustomAnimationHelper {
   @Expose
   @SerializedName("id")
   private String id;
   @Expose
   @SerializedName("size")
   public int size;
   @SerializedName("videos")
   @Expose
   private CopyOnWriteArrayList<GuiCustomDataHelper> videos = new CopyOnWriteArrayList<>();
   @SerializedName("category")
   @Expose
   private String category;
   private transient CopyOnWriteArrayList<GuiCustomAnimationTimer> copyOnWriteArrayList = new CopyOnWriteArrayList<>();

   @Override
   public String getString() {
      return "images/videos?page=%s&seed=%s&group=%s&key=%s";
   }

   public void setSize(int size) {
      this.size = size;
   }

   public CopyOnWriteArrayList<GuiCustomDataHelper> getVideos() {
      return this.videos;
   }

   public void setId(String id) {
      this.id = id;
   }

   public void setCategory(String category) {
      this.category = category;
   }

   @Override
   public String getName() {
      return this.category;
   }

   @Override
   public List<GuiCustomAnimationTimer> getCopyOnWriteArrayList() {
      return this.copyOnWriteArrayList;
   }

   public String getString2() {
      
      return String.format("%,d", this.size);
   }

   @Override
   public String getId() {
      return this.id;
   }

   public void setVideos(CopyOnWriteArrayList<GuiCustomDataHelper> copyOnWriteArrayList) {
      this.videos = copyOnWriteArrayList;
   }

   public String getCategory() {
      return this.category;
   }
}
