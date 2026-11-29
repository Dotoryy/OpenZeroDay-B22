package intent.zeroday.browser;

import intent.zeroday.util.render.Render2DUtil;

public class GuiDiscordHelperUtil {
   public transient float renderPos;
   public transient float renderPos2;
   public transient float renderPos3;
   public transient float renderPos4;
   public transient boolean expanded;
   public transient float renderPos5;
   public transient String labelText;
   public transient boolean expanded2;

   public void handleString(String labelText, float renderPos2, float renderPos3, float renderPos4, float renderPos, float renderPos5) {
      
      
      this.renderPos2 = renderPos2;
      this.renderPos3 = renderPos3;
      this.renderPos4 = renderPos4;
      this.renderPos = renderPos;
      this.labelText = labelText;
      this.renderPos5 = renderPos5;
      this.renderOverlay();
   }

   public float getAngle2() {
      return 0.0F;
   }

   public boolean isExpanded2() {
      return this.expanded2;
   }

   public float getAngle() {
      return 0.0F;
   }

   public boolean isActive() {
      
      
      
      return Render2DUtil.canAcceptAngle2(this.renderPos2, this.renderPos3, this.getAngle(), this.getAngle2());
   }

   public void renderOverlay() {
   }
}
