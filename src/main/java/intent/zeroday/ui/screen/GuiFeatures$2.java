package intent.zeroday.ui.screen;

import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.GuiFeaturesHelper;

// $VF: synthetic class
public final class GuiFeatures$2 extends GuiFeaturesHelper {
   transient GuiFeatures guiFeatures;

   @Override
   public void renderString(String str, float amountF, float amountF2, int value) {
      
      FontManager.customFontRenderer28.resolveIndex9(str, amountF, amountF2, value);
   }

   GuiFeatures$2(GuiFeatures guiFeatures2) {
      super();
      this.guiFeatures = guiFeatures2;
      
   }
}
