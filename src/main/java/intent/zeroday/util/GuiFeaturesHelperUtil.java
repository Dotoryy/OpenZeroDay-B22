package intent.zeroday.util;
import intent.zeroday.ui.component.HudRendererMinecraftHelper;


import intent.zeroday.ui.font.FontManager;

public final class GuiFeaturesHelperUtil extends GuiFeaturesHelper {
   private transient boolean expanded;

   @Override
   public void renderString(String str, float amountF, float amountF2, int value) {
      
      HudRendererMinecraftHelper.renderString5(str, amountF, amountF2, value, FontManager.customFontRenderer34, this.expanded);
   }

   public GuiFeaturesHelperUtil(boolean expanded) {
      super();
      this.expanded = expanded;
      
   }
}
