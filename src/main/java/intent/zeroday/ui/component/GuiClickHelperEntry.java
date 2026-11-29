package intent.zeroday.ui.component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class GuiClickHelperEntry {
   public transient List<GuiClickHelperUtil> entries = new ArrayList<>();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void updateList(List<GuiClickHelperUtil> list) {
      
      Iterator iter = list.iterator();
      if ((iter.hasNext())) {
         do {
            GuiClickHelperUtil guiClickHelperUtil = (GuiClickHelperUtil)iter.next();
            this.entries.remove(guiClickHelperUtil);
         } while (iter.hasNext());
      }
   }
}
