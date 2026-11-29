package intent.zeroday.ui.component;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.CustomSky;
import net.minecraft.client.shader.Framebuffer;
import org.cef.browser.CefBrowserOsr;

public final class GuiCustomGuiCustom {
   public transient GuiCustomGuiShaders guiCustomGuiShaders;
   public transient int offsetPx;
   public transient String labelText;
   public transient GuiCustomModeType guiCustomModeType = GuiCustomModeType.WEBSITE;
   public transient String labelText2;
   public static GuiCustomGuiCustom guiCustomGuiCustom = new GuiCustomGuiCustom();
   public transient Framebuffer framebuffer;
   public transient int offsetPx2;
   public transient boolean expanded;
   public transient GuiCustomAnimationTimer guiCustomAnimationTimer;
   public transient boolean expanded2;

   public void updateState() {
      
      
      
      
      this.expanded2 = true;
      GuiCustomGuiShaders guiCustomGuiShaders2 = this.guiCustomGuiShaders;
         if (guiCustomGuiShaders2 != null && this.guiCustomGuiShaders.guiClientApiHelper != null && ((CefBrowserOsr)this.guiCustomGuiShaders.guiClientApiHelper).closed) {
            this.guiCustomGuiShaders.guiClientApiHelper = null;
            this.guiCustomGuiShaders.updateString(this.labelText != null ? this.labelText : "");
         }

         CustomSky customSky = ZeroDayClient.computeObjectFromClass(CustomSky.class);
         if (!customSky.isActive6()) {
            ZeroDayClient.computeObjectFromClass(CustomSky.class).toggle();
         }
   }

   public void updateGuiCustomAnimationTimer(GuiCustomAnimationTimer guiCustomAnimationTimer2) {
      
      
      
      this.guiCustomModeType = GuiCustomModeType.GIF;
      this.offsetPx = (int)guiCustomAnimationTimer2.renderPos3;
      this.offsetPx2 = (int)guiCustomAnimationTimer2.renderPos6;
      this.guiCustomAnimationTimer = guiCustomAnimationTimer2;
      this.labelText = guiCustomAnimationTimer2.getUrl2();
      this.updateState();
   }

   public void updateString(String labelText) {
      
      
      this.guiCustomModeType = GuiCustomModeType.WEBSITE;
      this.labelText = labelText;
      this.offsetPx = 1280;
      this.offsetPx2 = 720;
      this.updateState();
   }

   public float getAngle() {
      return (float)(ZeroDayClient.computeObjectFromClass(CustomSky.class).opacitySetting.getValue() / (100.0));
   }

   public void handleString(String labelText, int offsetPx, int offsetPx2, boolean expanded) {
      
      
      this.guiCustomModeType = GuiCustomModeType.VIDEO;
      this.labelText = labelText;
      this.offsetPx = offsetPx;
      this.offsetPx2 = offsetPx2;
      this.expanded = expanded;
      this.updateState();
   }

   public GuiCustomGuiCustom() {
      this.labelText = "";
      this.labelText2 = "";
      this.offsetPx = 1280;
      this.offsetPx2 = 720;
   }

   public void updateState2() {
      this.expanded2 = false;
      this.guiCustomGuiShaders.guiClientApiHelper.close();
   }

   public void updateGuiCustomAnimationTimer2(GuiCustomAnimationTimer guiCustomAnimationTimer3) {
      
      
      this.guiCustomModeType = GuiCustomModeType.IMAGE;
      this.offsetPx = (int)guiCustomAnimationTimer3.renderPos3;
      this.offsetPx2 = (int)guiCustomAnimationTimer3.renderPos6;
      this.guiCustomAnimationTimer = guiCustomAnimationTimer3;
      this.updateState();
   }

   public int getIndex() {
      return (int)ZeroDayClient.computeObjectFromClass(CustomSky.class).resolutionSetting.getValue();
   }
}
