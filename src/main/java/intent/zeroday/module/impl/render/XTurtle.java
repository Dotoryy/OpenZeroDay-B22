package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import java.util.List;

public final class XTurtle extends Module {
   public static boolean activeState = false;
   public static boolean activeState2 = false;

   @Override
   public void onEnable() {
      activeState2 = true;
   }

   @Override
   public void onDisable() {
      
      activeState2 = false;
      List list = ZeroDayClient.guiClickGui.guiClickHelperEntry.entries;
         if (list != null) {
            List list2 = ZeroDayClient.guiClickGui.guiClickHelperEntry.entries;
            if (!list2.isEmpty()) {
               ZeroDayClient.guiClickGui.guiClickHelperEntry.entries.clear();
            }
         }
   }

   public XTurtle() {
      super("xTurtle", "Puts an xTurtle Theme on the client.", 0, -597760, Category.RENDER);
      
      
      
      this.updateState13();
   }
}
