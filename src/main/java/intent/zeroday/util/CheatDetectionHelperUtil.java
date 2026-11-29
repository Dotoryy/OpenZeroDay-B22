package intent.zeroday.util;

import java.util.ArrayList;
import java.util.List;

public final class CheatDetectionHelperUtil {
   public transient List<Long> entries = new ArrayList<>();
   public transient long lastTimeMs;
   public transient long lastTimeMs2;
   public transient int count;
   public transient long timestampMs;

   public long getLastTimeMs2() {
      return this.lastTimeMs2;
   }

   public void resetState() {
      this.lastTimeMs2 = this.lastTimeMs;
   }

   public long getLastTimeMs() {
      return this.lastTimeMs;
   }

   public void updateState() {
      
      if (this.entries.size() >= this.count) {
         this.entries.remove(0);
      }

      if (this.timestampMs != 0L) {
         this.entries.add(new Long(System.currentTimeMillis() - this.timestampMs));
      }

      this.timestampMs = System.currentTimeMillis();
      long lastTimeMs = 0L;

      for (Long longVal : this.entries) {
         lastTimeMs += longVal;
      }

      if (this.entries.size() > 0) {
         lastTimeMs /= this.entries.size();
         this.lastTimeMs = lastTimeMs;
      }
   }

   public CheatDetectionHelperUtil(int count) {
      this.count = count;
   }
}
