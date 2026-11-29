package intent.zeroday.ui.screen;

import intent.zeroday.ui.font.FontManager;
import intent.zeroday.util.GuiFeaturesHelper;

// $VF: synthetic class
public final class GuiFeatures$1 extends GuiFeaturesHelper {
   transient GuiFeatures guiFeatures;

   GuiFeatures$1(GuiFeatures guiFeatures2) {
      super();
      this.guiFeatures = guiFeatures2;
      
   }

   @Override
   public void renderString(String str, float amountF, float amountF2, int value) {
      
      FontManager.customFontRenderer15.resolveIndex9(str, amountF, amountF2, value);
   }
}
