package intent.zeroday.util;

import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;

public final class MCEFUtil {
   public static final void handleString(String str, Object... objArr) {
      
      LogManager.getLogger("MCEF").log(Level.ERROR, String.format(str, objArr));
   }

   public static final void processString2(String str, Object... objArr2) {
      
      LogManager.getLogger("MCEF").log(Level.WARN, String.format(str, objArr2));
   }

   public static final void processString3(String str, Object... objArr3) {
      
      LogManager.getLogger("MCEF").log(Level.INFO, String.format(str, objArr3));
   }
}
