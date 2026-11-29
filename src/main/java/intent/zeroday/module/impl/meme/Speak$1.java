package intent.zeroday.module.impl.meme;

import intent.zeroday.util.GuiFalseZeroDevelop;
import java.util.Iterator;

// $VF: synthetic class
public final class Speak$1 extends Thread {
   
   transient Speak speak;

   

   @Override
   public void run() {
      
      

      for (String str : GuiFalseZeroDevelop.resolveList(GuiFalseZeroDevelop.resolveFile3("Custom Speak Messages"))) {
         if (!str.isEmpty()) {
            Speak.copyOnWriteArrayList.add(str);
         }
      }
   }

   Speak$1(Speak speak2) {
      super();
      this.speak = speak2;
      
   }

   
}
