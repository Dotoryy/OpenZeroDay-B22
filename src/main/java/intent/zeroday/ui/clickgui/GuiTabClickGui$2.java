package intent.zeroday.ui.clickgui;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.impl.render.ClickGUI;
import intent.zeroday.module.impl.render.SlideGUI;
import intent.zeroday.util.ClickGuiModuleButton;
import intent.zeroday.ui.component.GuiTabCategoryHelper;

// $VF: synthetic class
public final class GuiTabClickGui$2 extends GuiTabCategoryHelper {
   transient GuiTabClickGui guiTabClickGui;

   GuiTabClickGui$2(GuiTabClickGui guiTabClickGui2, String str, Category category, int value, int value2, int value3, int value4, boolean enabled) {
      super(str, category, value, value2, value3, value4, enabled);
      this.guiTabClickGui = guiTabClickGui2;
      
   }

   @Override
   public void updateState() {
      

      for (Module module2 : ZeroDayClient.getModules()) {
         if (!(module2 instanceof ClickGUI) && !(module2 instanceof SlideGUI) && module2.getCategory() == Category.RENDER) {
            this.getEntries().add(new ClickGuiModuleButton(module2, Category.RENDER));
         }
      }
   }
}
