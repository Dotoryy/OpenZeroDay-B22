package intent.zeroday.ui.screen;

import intent.zeroday.ui.font.FontManager;
import intent.zeroday.browser.GuiDiscordHelperUtil;
import intent.zeroday.util.render.Render2DUtil;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;

// $VF: synthetic class
public final class GuiRender2DUtilScreen$1 extends GuiDiscordHelperUtil {
   

   @Override
   public float getAngle() {
      
      return Math.max(this.renderPos4, FontManager.customFontRenderer36.resolveIndex4(this.labelText) + 6);
   }

   @Override
   public void renderOverlay() {
      
      
      
      
      
      
      
      float maxVal = Math.max(this.renderPos4, FontManager.customFontRenderer36.resolveIndex4(this.labelText) + 6);
      int value = Render2DUtil.transformIndex3(this.isExpanded2() ? -16719275 : (this.isActive() ? -16725428 : -16731837), this.renderPos5);
      int value2 = Render2DUtil.transformIndex3(-1, this.renderPos5);
      Gui.processDouble9(
         this.renderPos2, this.renderPos3, this.renderPos2 + maxVal, this.renderPos3 + this.renderPos, value
      );
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.expanded) {
         float amountF = this.renderPos2 + maxVal / 2.0F - 5.0F;
         float amountF2 = this.renderPos3 + this.renderPos / 2.0F - 5.0F;
         GlStateManager.pushMatrix();
         Render2DUtil.a_((float)(System.currentTimeMillis() / 2L % 360L), amountF + 5.0F, amountF2 + 5.0F);
         GlStateManager.enableBlend();
         Render2DUtil.renderString3("AltManager/status-sheet.png", amountF, amountF2, 0.0F, 0.0F, 10.0F, 10.0F, 30.0F, 10.0F, this.renderPos5, true);
         GlStateManager.popMatrix();
      } else {
         FontManager.customFontRenderer36
            .resolveIndex2(
               this.labelText,
               (double)(this.renderPos2 + maxVal / 2.0F - FontManager.customFontRenderer36.resolveIndex4(this.labelText) / 2.0F),
               this.renderPos3 + 1.0F + FontManager.customFontRenderer36.getHeight() / 2.0F - 1.0F,
               value2
            );
      }
   }

   

   GuiRender2DUtilScreen$1() {
   }

   @Override
   public float getAngle2() {
      
      return FontManager.customFontRenderer36.getHeight() + 6;
   }

   
}
