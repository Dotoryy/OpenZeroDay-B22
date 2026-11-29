package intent.zeroday.ui.component;


public final class HudRendererHelperEntry {
   private transient long lastTimeMs = 0L;
   private transient long timestampMs = 0L;
   private transient long timestampMs2 = -1L;
   private transient long lastTimeMs2;

   public int transformIndex(int value) {
      return 1000 / value;
   }

   public long getTime() {
      return System.nanoTime() / 1000000L;
   }

   public boolean canAcceptTime(long timestampMs) {
      return this.getTime() - this.lastTimeMs >= timestampMs;
   }

   public void renderOverlay() {
      this.lastTimeMs = this.getTime3();
   }

   public boolean canAcceptDistance(double amountD) {
      
      double elapsedMs;
      int value = (elapsedMs = this.getTime3() - this.lastTimeMs2 - amountD) == 0.0 ? 0 : (elapsedMs < 0.0 ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public long getTimestampMs2() {
      return this.timestampMs2;
   }

   public void updateState() {
      this.timestampMs = System.currentTimeMillis();
   }

   public boolean canAcceptTime2(long timestampMs) {
      
      long elapsedMs;
      int value = (elapsedMs = this.timestampMs - (this.timestampMs2 + timestampMs)) == 0L ? 0 : (elapsedMs < 0L ? -1 : 1);
      if (value > 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public boolean canAcceptTime3(long timestampMs) {
      return this.timestampMs >= this.timestampMs2 + timestampMs;
   }

   public static final long getTime2() {
      return System.nanoTime() / 1000000L;
   }

   public boolean canAcceptTime4(long timestampMs) {
      return System.currentTimeMillis() - this.timestampMs2 >= timestampMs;
   }

   public void updateState2() {
      this.timestampMs2 = System.currentTimeMillis();
   }

   public boolean canAcceptTime5(long timestampMs) {
      return this.getTime() - this.timestampMs2 >= timestampMs;
   }

   public long getTime3() {
      return System.nanoTime() / 1000000L;
   }

   public boolean canAcceptDistance2(double amountD) {
      
      double elapsedMs;
      int value = (elapsedMs = this.getTime3() - this.lastTimeMs - (1000.0) / amountD) == 0.0 ? 0 : (elapsedMs < 0.0 ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public boolean canAcceptAngle(float amountF) {
      return (float)(getTime2() - this.lastTimeMs2) >= amountF;
   }
}
