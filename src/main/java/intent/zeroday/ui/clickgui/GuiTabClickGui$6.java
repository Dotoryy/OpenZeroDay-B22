package intent.zeroday.ui.clickgui;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.util.ClickGuiModuleButton;
import intent.zeroday.ui.component.GuiTabCategoryHelper;
import java.util.Iterator;

// $VF: synthetic class
public final class GuiTabClickGui$6 extends GuiTabCategoryHelper {
   transient GuiTabClickGui guiTabClickGui;

   GuiTabClickGui$6(GuiTabClickGui guiTabClickGui2, String str, Category category, int value, int value2, int value3, int value4, boolean enabled) {
      super(str, category, value, value2, value3, value4, enabled);
      this.guiTabClickGui = guiTabClickGui2;
      
   }

   @Override
   public void updateState() {
      

      for (Module module2 : ZeroDayClient.getModules()) {
         if (module2.getCategory() == Category.ZERODAYS) {
            this.getEntries().add(new ClickGuiModuleButton(module2, Category.ZERODAYS));
         }
      }
   }
}
