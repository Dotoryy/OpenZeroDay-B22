package intent.zeroday.module.impl.player;


// $VF: synthetic class
public final class Scaffold$ScaffoldEntry {
   transient Scaffold scaffold;
   private transient long lastTimeMs;

   public void setLastTimeMs(long lastTimeMs) {
      this.lastTimeMs = lastTimeMs;
   }

   public boolean canAcceptTime(long timestampMs) {
      
      long elapsedMs;
      int value = (elapsedMs = this.getTime() - this.lastTimeMs - timestampMs) == 0L ? 0 : (elapsedMs < 0L ? -1 : 1);
      if (value >= 0) {
            return true;
         }

         value = 0;

      return (((value) & 1) != 0);
   }

   public long getTime() {
      return System.nanoTime() / 1000000L;
   }

   public long getTime2() {
      return this.getTime() - this.lastTimeMs;
   }

   public void updateState2() {
      this.lastTimeMs = this.getTime();
   }

   public Scaffold$ScaffoldEntry(Scaffold scaffold2) {
      this.scaffold = scaffold2;
      
   }

   public long getLastTimeMs() {
      return this.lastTimeMs;
   }
}
