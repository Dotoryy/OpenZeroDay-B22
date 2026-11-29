package intent.zeroday.util;
import intent.zeroday.auth.model.GuiDownloadsDataModel;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class GuiDownloadsDataHelper {
   @Expose
   @SerializedName("check")
   private QueuedForCheckLast check;
   @Expose
   @SerializedName("title")
   private String title;
   @SerializedName("count")
   @Expose
   private int count;
   @SerializedName("productId")
   @Expose
   private int productId;
   @Expose
   @SerializedName("items")
   private List<GuiDownloadsDataModel> items = null;

   public QueuedForCheckLast getCheck() {
      return this.check;
   }

   public List<GuiDownloadsDataModel> getItems() {
      return this.items;
   }

   public int getProductId() {
      return this.productId;
   }

   public void setCount(int count) {
      this.count = count;
   }

   public void setTitle(String title) {
      this.title = title;
   }

   public String getTitle() {
      return this.title;
   }

   public void setProductId(int productId) {
      this.productId = productId;
   }

   public void setItems(List<GuiDownloadsDataModel> list) {
      this.items = list;
   }

   public void setCheck(QueuedForCheckLast queuedForCheckLast) {
      this.check = queuedForCheckLast;
   }

   public int getCount() {
      return this.count;
   }
}
