package intent.zeroday.util;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public final class GuiDownloadsDataUtil {
   @SerializedName("isCompleted")
   @Expose
   private boolean isCompleted;
   @SerializedName("id")
   @Expose
   private String id;
   @Expose
   @SerializedName("created")
   private String created;
   @SerializedName("product")
   @Expose
   private GuiDownloadsDataHelper product;
   @Expose
   @SerializedName("email")
   private String email;

   public String getId() {
      return this.id;
   }

   public GuiDownloadsDataHelper getProduct() {
      return this.product;
   }

   public void setCreated(String created) {
      this.created = created;
   }

   public String getCreated() {
      return this.created;
   }

   public String getEmail() {
      return this.email;
   }

   public void setId(String id) {
      this.id = id;
   }

   public void setIsCompleted(boolean isCompleted) {
      this.isCompleted = isCompleted;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public void setProduct(GuiDownloadsDataHelper guiDownloadsDataHelper) {
      this.product = guiDownloadsDataHelper;
   }

   public boolean isCompleted() {
      return this.isCompleted;
   }
}
