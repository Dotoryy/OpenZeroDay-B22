package intent.zeroday.ui.component;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public final class GuiZeroGuiZero {
   public static CopyOnWriteArrayList<GuiZeroHelperEntry> itemList = new CopyOnWriteArrayList<>();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final GuiZeroHelperEntry resolveGuiZeroHelperEntry(String str) {
      
      Iterator iter = itemList.iterator();
      if ((!iter.hasNext())) {
         return null;
      }

      GuiZeroHelperEntry guiZeroHelperEntry;
      while (true) {
         GuiZeroHelperEntry guiZeroHelperEntry2 = (GuiZeroHelperEntry)iter.next();
         guiZeroHelperEntry = guiZeroHelperEntry2;
         

         if (guiZeroHelperEntry2.labelText.equalsIgnoreCase(str)) {
            guiZeroHelperEntry = guiZeroHelperEntry2;
            break;
         }

         if (!iter.hasNext()) {
            return null;
         }
      }

      return guiZeroHelperEntry;
   }

   public static final void updateString(String str) {
      if (resolveGuiZeroHelperEntry(str) != null) {
         itemList.remove(resolveGuiZeroHelperEntry(str));
      }
   }

   public static final boolean canAcceptString(String str) {
      return resolveGuiZeroHelperEntry(str) != null;
   }

   public static final void handleString(String str, String str2) {
      itemList.add(new GuiZeroHelperEntry(str, str2));
   }
}
