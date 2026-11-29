package intent.zeroday.util;


public final class AimAssistHelper {
   private transient long lastTimeMs = this.getTime2();

   public boolean canAcceptAngle(float amountF) {
      
      float elapsedMs;
      int value = (elapsedMs = (float)this.getTime() - amountF * 1000.0F) == 0.0F ? 0 : (elapsedMs < 0.0F ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public void updateState() {
      this.lastTimeMs = this.getTime2();
   }

   private long getTime() {
      return this.getTime2() - this.lastTimeMs;
   }

   private long getTime2() {
      return System.nanoTime() / 1000000L;
   }
}
