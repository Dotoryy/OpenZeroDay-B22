package intent.zeroday.util;

import java.util.HashMap;
import java.util.Map;

public final class TookUtil {
   public static Map<String, TimerUtil> lookupMap = new HashMap<>();

   public static final void writeString(String str) {
      
      System.out.println(str + " took " + lookupMap.get(str).getRelativeElapsedMs() + "ms");
      lookupMap.remove(str);
   }

   public static final void updateString(String str) {
      lookupMap.put(str, new TimerUtil());
   }
}
