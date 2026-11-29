package intent.zeroday.util;

public final class CheatDetectionHelper {
   public transient CheatDetectionModeType cheatDetectionModeType;
   public transient int count;

   public CheatDetectionHelper(CheatDetectionModeType cheatDetectionModeType2) {
      this.cheatDetectionModeType = cheatDetectionModeType2;
      this.count = 1;
   }

   public void resetState() {
      this.count++;
   }
}
