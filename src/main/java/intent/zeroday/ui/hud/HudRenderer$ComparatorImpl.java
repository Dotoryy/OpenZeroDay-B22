package intent.zeroday.ui.hud;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.render.ArrayList;
import intent.zeroday.module.impl.render.Gui;
import intent.zeroday.ui.font.CustomFontRenderer;
import intent.zeroday.ui.font.FontManager;
import intent.zeroday.ui.component.HudRendererMinecraftHelper;
import java.util.Comparator;
import net.minecraft.util.StringUtils;

// $VF: synthetic class
public final class HudRenderer$ComparatorImpl implements Comparator {
   public int resolveIndex(Module module2, Module module3) {
      
      
      
      ArrayList list = ZeroDayClient.computeObjectFromClass(ArrayList.class);
      String mode = ZeroDayClient.computeObjectFromClass(Gui.class).defaultSetting.getMode();
      
      byte byteData = ((byte) ((list.sigmaSetting.is("Jello")) ? 1 : 0));
      

      boolean enabled = list.sigmaSetting.is("Sigma");
      CustomFontRenderer font2;
      if (enabled) {
         font2 = FontManager.customFontRenderer29;
      } else {
         boolean enabled2 = list.sigmaSetting.is("Astolfo");
         font2 = enabled2 ? FontManager.customFontRenderer32 : (list.sigmaSetting.is("Flux") ? FontManager.customFontRenderer6 : FontManager.customFontRenderer15);
      }

      CustomFontRenderer font3 = font2;
      byte byteData2 = byteData;
      if (byteData2 != 0) {
         String name = module2.getName();
         String stripControlCodes = StringUtils.stripControlCodes(module2.getDisplayName().substring(name.length()));
         String name2 = module3.getName();
         String stripControlCodes2 = StringUtils.stripControlCodes(module3.getDisplayName().substring(name2.length()));
         int value = FontManager.customFontRenderer5.resolveIndex4(name) + FontManager.customFontRenderer16.resolveIndex4(stripControlCodes);
         int value2 = FontManager.customFontRenderer5.resolveIndex4(name2) + FontManager.customFontRenderer16.resolveIndex4(stripControlCodes2);
         if (value < value2) {
            return 1;
         }

         if (value > value2) {
            return -1;
         }
      } else {
         int value3 = HudRendererMinecraftHelper.resolveIndex(module2.getDisplayName(), font3, mode.equals(HudRenderer.label2));
         int value4 = HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), font3, mode.equals(HudRenderer.label2));
         int value5 = value3;
         if (value5 < value4) {
            return 1;
         }

         if (HudRendererMinecraftHelper.resolveIndex(module2.getDisplayName(), font3, mode.equals(HudRenderer.label2))
            > HudRendererMinecraftHelper.resolveIndex(module3.getDisplayName(), font3, mode.equals(HudRenderer.label2))) {
            return -1;
         }
      }

      return 0;
   }


   public int compare(Object target, Object target2) {
      
      return this.resolveIndex((Module)target, (Module)target2);
   }
}
