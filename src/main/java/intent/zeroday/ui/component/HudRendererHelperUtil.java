package intent.zeroday.ui.component;


public final class HudRendererHelperUtil {
   public transient long timestampMs = System.nanoTime() / 1000000L;

   public void updateState() {
      this.timestampMs = System.nanoTime() / 1000000L;
   }

   public long getTime() {
      return System.nanoTime() / 1000000L - this.timestampMs;
   }

   public boolean canAcceptTime(long timestampMs, boolean enabled) {
      
      long elapsedMs;
      int value = (elapsedMs = this.getTime() - timestampMs) == 0L ? 0 : (elapsedMs < 0L ? -1 : 1);
      if (value >= 0) {
            if (enabled) {
               this.updateState();
            }

            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }
}
