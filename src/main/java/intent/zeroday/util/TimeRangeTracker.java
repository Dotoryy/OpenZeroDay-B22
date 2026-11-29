package intent.zeroday.util;


public final class TimeRangeTracker {
   private transient long timestampMs;
   private transient long timestampMs2;

   public long getTime() {
      return this.getTime2() - this.timestampMs2;
   }

   public long getTime2() {
      return System.nanoTime() / 1000000L;
   }

   public boolean canAcceptTime(long timestampMs, boolean enabled) {
      
      long elapsedMs;
      int value = (elapsedMs = this.getTime3() - timestampMs) == 0L ? 0 : (elapsedMs < 0L ? -1 : 1);
      if (value >= 0) {
            if (enabled) {
               this.updateState2();
            }

            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public final boolean canAcceptAngle(float amountF) {
      
      long elapsedMs;
      int value = (elapsedMs = this.timestampMs - (this.timestampMs2 + (long)(1000.0F / amountF))) == 0L ? 0 : (elapsedMs < 0L ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public final void updateState() {
      this.timestampMs = System.currentTimeMillis();
   }

   public void updateState2() {
      this.timestampMs2 = this.getTime2();
   }

   public long getTime3() {
      return System.nanoTime() / 1000000L - this.timestampMs2;
   }

   public void setTimestampMs2(long timestampMs2) {
      this.timestampMs2 = timestampMs2;
   }

   public long getTimestampMs2() {
      return this.timestampMs2;
   }

   public final void updateState3() {
      this.timestampMs2 = System.currentTimeMillis();
   }

   public final boolean canAcceptTime2(long timestampMs) {
      return this.timestampMs >= this.timestampMs2 + timestampMs;
   }

   public boolean canAcceptTime3(long timestampMs) {
      return this.getTime2() - this.timestampMs2 >= timestampMs;
   }
}
