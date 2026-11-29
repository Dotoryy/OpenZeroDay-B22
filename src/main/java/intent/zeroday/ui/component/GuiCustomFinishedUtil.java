package intent.zeroday.ui.component;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public final class GuiCustomFinishedUtil {
   public static List<GuiCustomFinishedHelper> entries = new CopyOnWriteArrayList<>();

   public static final boolean canAcceptString(String str) {
      return resolveGuiCustomFinishedHelper(str) != null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final GuiCustomFinishedHelper resolveGuiCustomFinishedHelper(String str) {
      
      Iterator iter = entries.iterator();
      if ((!iter.hasNext())) {
         return null;
      }

      do {
         GuiCustomFinishedHelper guiCustomFinishedHelper = (GuiCustomFinishedHelper)iter.next();
         if (guiCustomFinishedHelper.labelText.equalsIgnoreCase(str)) {
            return guiCustomFinishedHelper;
         }
      } while (iter.hasNext());

      return null;
   }
}
