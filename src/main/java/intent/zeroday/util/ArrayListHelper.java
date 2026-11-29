package intent.zeroday.util;

import java.util.ArrayList;
import java.util.Iterator;

public final class ArrayListHelper extends ArrayList<CouldnHelperUtil> {
   // $VF: Irreducible bytecode was duplicated to produce valid code
   public CouldnHelperUtil resolveCouldnHelperUtil(String str) {
      
      Iterator iter = this.iterator();
      if ((!iter.hasNext())) {
         return null;
      }

      do {
         CouldnHelperUtil couldnHelperUtil = (CouldnHelperUtil)iter.next();
         if (couldnHelperUtil.getNameText().equalsIgnoreCase(str)) {
            return couldnHelperUtil;
         }
      } while (iter.hasNext());

      return null;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void updateState() {
      
      
      
      int value = 0;
      

      while (true) {
         for (; value < this.size(); value++) {
            CouldnHelperUtil couldnHelperUtil2 = this.get(value);
            if (couldnHelperUtil2.isActive()) {
                  this.remove(value--);
               }
         }

         return;

         
      }
   }
}
