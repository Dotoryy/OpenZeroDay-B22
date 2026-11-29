package intent.zeroday.ui.screen;

import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.GuiFeaturesHelper;
import net.minecraft.client.renderer.GlStateManager;

// $VF: synthetic class
public final class GuiCustomWidget$1 extends GuiFeaturesHelper {
   transient GuiCustomWidget guiCustomWidget;

   GuiCustomWidget$1(GuiCustomWidget guiCustomWidget2) {
      super();
      this.guiCustomWidget = guiCustomWidget2;
      
   }

   @Override
   public void renderString(String str, float amountF, float amountF2, int value) {
      
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      FontManager.customFontRenderer16.resolveIndex(str, amountF, amountF2, value);
   }
}
