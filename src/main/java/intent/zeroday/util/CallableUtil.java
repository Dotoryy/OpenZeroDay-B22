package intent.zeroday.util;

import intent.zeroday.wdl.WDLManager;
import java.util.concurrent.Callable;

public final class CallableUtil implements Callable {
   public String getString() {
      
      
      return WDLManager.getString5();
   }

   public CallableUtil() {
   }


   public Object call() throws Exception {
      
      return this.getString();
   }
}
