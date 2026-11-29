package intent.zeroday.util.module;


public final class KillAuraHelperEntry {
   private static long timestampMs = 0L;

   public int transformIndex(int value) {
      return 1000 / value;
   }

   public void updateTime(long timestampMs2) {
      timestampMs = System.currentTimeMillis();
   }

   public boolean canAcceptAngle(float amountF) {
      
      float elapsedMs;
      int value = (elapsedMs = (float)(System.currentTimeMillis() - timestampMs) - amountF) == 0.0F ? 0 : (elapsedMs < 0.0F ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public static final boolean canAcceptTime(long timestampMs2) {
      
      long elapsedMs;
      int value = (elapsedMs = getTime() - timestampMs - timestampMs2) == 0L ? 0 : (elapsedMs < 0L ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public static final long getTime() {
      return System.nanoTime() / 1000000L;
   }

   public static final void updateState() {
      timestampMs = getTime();
   }
}
