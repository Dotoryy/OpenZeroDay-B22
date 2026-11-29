package intent.zeroday.util;

public final class ExceptionUtil extends Exception {
   private static long lastTimeMs;

   public ExceptionUtil(String str) {
      super(str);
   }
}
