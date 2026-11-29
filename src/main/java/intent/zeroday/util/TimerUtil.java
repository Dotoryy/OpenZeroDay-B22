package intent.zeroday.util;


public final class TimerUtil {
   private transient long lastResetMs = System.nanoTime() / 1000000L;
   private transient long baseOffsetMs = 0L;

   public void reset() {
      this.lastResetMs = System.nanoTime() / 1000000L;
   }

   public long getRelativeElapsedMs() {
      return this.getElapsedMs() - this.baseOffsetMs;
   }

   public boolean hasTimeElapsed(long timestampMs, boolean enabled) {
      
      long elapsedMs;
      int value = (elapsedMs = this.getElapsedMs() - timestampMs) == 0L ? 0 : (elapsedMs < 0L ? -1 : 1);
      if (value >= 0) {
            if (enabled) {
               this.reset();
            }

            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public boolean hasReached(float amountF) {
      
      float elapsedMs;
      int value = (elapsedMs = (float)(this.getElapsedMs() - this.baseOffsetMs) - amountF) == 0.0F ? 0 : (elapsedMs < 0.0F ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public void setElapsedMs(int elapsedMs) {
      this.lastResetMs = System.nanoTime() / 1000000L - elapsedMs;
   }

   public long getElapsedMs() {
      return System.nanoTime() / 1000000L - this.lastResetMs;
   }
}
