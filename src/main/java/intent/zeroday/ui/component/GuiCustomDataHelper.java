package intent.zeroday.ui.component;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.minecraft.client.renderer.GlStateManager;
import org.cef.browser.CefBrowserOsr;

public final class GuiCustomDataHelper extends GuiCustomAnimationTimer {
   @Expose
   @SerializedName("url")
   private String url;
   @SerializedName("width")
   @Expose
   private int width;
   
   public transient GuiCustomGuiShaders guiCustomGuiShaders;
   @Expose
   @SerializedName("height")
   private int height;
   @SerializedName("id")
   @Expose
   private String id;
   public transient boolean expanded4;
   private transient String labelText;

   public int getHeight() {
      return this.height;
   }

   

   public void setHeight(int height) {
      this.height = height;
   }

   @Override
   public String getUrl2() {
      return this.labelText;
   }

   public void updateState() {
      
      
      this.expanded4 = true;
      if (this.guiCustomGuiShaders.guiClientApiHelper != null && ((CefBrowserOsr)this.guiCustomGuiShaders.guiClientApiHelper).closed) {
         this.guiCustomGuiShaders.guiClientApiHelper = null;
         this.guiCustomGuiShaders.updateString(this.url != null ? this.url : "");
      }
   }

   

   public String getUrl() {
      return this.url;
   }

   public void renderAngle(float amountF) {
      
      
      
      
      
      boolean expanded4 = this.expanded4;
         if (!expanded4 && this.guiCustomGuiShaders != null) {
            this.updateState();
         }

         byte byteData = 4;
         float amountF2 = this.renderPos3 * byteData;
         float amountF3 = this.renderPos6 * byteData;
         float width = this.width;
         float amountF4 = amountF2;
         float amountF5 = width;
         int value = amountF5 > amountF4 ? (int)((this.width - amountF2) * amountF + amountF2) : (int)((amountF2 - this.width) * amountF + this.width);
         width = this.height;
         float amountF6 = amountF3;
         float amountF7 = width;
         int value2 = amountF7 > amountF6
            ? (int)((this.height - amountF3) * amountF + amountF3)
            : (int)((amountF3 - this.height) * amountF + this.height);
         GuiCustomGuiShaders guiCustomGuiShaders2 = this.guiCustomGuiShaders;
         if (guiCustomGuiShaders2 == null) {
            this.guiCustomGuiShaders = new GuiCustomGuiShaders("");
            this.guiCustomGuiShaders.handleIndex(value, value2);
         }

         GuiCustomGuiShaders guiCustomGuiShaders3 = this.guiCustomGuiShaders;
         if (guiCustomGuiShaders3 != null) {
            GuiCustomGuiShaders guiCustomGuiShaders4 = this.guiCustomGuiShaders;
            if (guiCustomGuiShaders4.guiClientApiHelper != null) {
               this.guiCustomGuiShaders.writeString(this.url, true, false, "#333");
               this.guiCustomGuiShaders.handleIndex(value, value2);
               GlStateManager.blendFunc(770, 771);
               this.guiCustomGuiShaders.renderOverlay();
            }
         }
   }

   public void setUrl(String url) {
      this.url = url;
   }

   public String getLabelText() {
      return this.labelText;
   }

   public void setLabelText(String labelText) {
      this.labelText = labelText;
   }

   public void updateState2() {
      this.expanded4 = false;
      if (this.guiCustomGuiShaders != null && this.guiCustomGuiShaders.guiClientApiHelper != null) {
         this.guiCustomGuiShaders.guiClientApiHelper.close();
      }
   }

   public String getId() {
      return this.id;
   }

   public void setWidth(int width) {
      this.width = width;
   }

   public void setId(String id) {
      this.id = id;
   }

   public int getWidth() {
      return this.width;
   }
}
