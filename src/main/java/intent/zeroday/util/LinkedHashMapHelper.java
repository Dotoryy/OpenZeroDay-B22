package intent.zeroday.util;
import intent.zeroday.ui.component.GuiCustomClientHelper;


import java.util.LinkedHashMap;
import java.util.Map.Entry;

public final class LinkedHashMapHelper extends LinkedHashMap<String, GuiCustomClientHelper> {
   @Override
   protected boolean removeEldestEntry(Entry<String, GuiCustomClientHelper> mapEntry) {
      
      int count = this.size();
      if (count > 5) {
            return true;
         }

         count = 0;

      return (((count) & 1) != 0);
   }

   public LinkedHashMapHelper() {
   }
}
