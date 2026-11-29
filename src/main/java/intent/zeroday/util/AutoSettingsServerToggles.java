package intent.zeroday.util;

import java.util.HashMap;
import java.util.Map;

public final class AutoSettingsServerToggles {
   
   
   public static int count;
   public static String comraw5zMuULZJText = "https://pastebin.com/raw/5zMuULZJ";
   

   public static final void updateString(String str) {
      

      try {
         new Thread(new RunnableTaskHelper(str), "serverToggles").start();
      } catch (RuntimeException runtimeException) {
      }
   }

   

   

   

   public static final void updateString2(String str) {
      

      try {
         new Thread(new RunnableTaskUtil(str), "serverToggleoffs").start();
      } catch (RuntimeException runtimeException2) {
      }
   }
}
