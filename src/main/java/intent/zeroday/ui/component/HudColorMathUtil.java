package intent.zeroday.ui.component;


public final class HudColorMathUtil {
   public static final float transformAngle(float amountF, float amountF2, long timestampMs, int value) {
      
      float amountF3 = amountF2 - amountF;
      if (timestampMs < 9L) {
         timestampMs = 9L;
      }

      if (amountF3 > value) {
         double amountD = value * timestampMs / 16L < 0.05 ? 0.05 : value * timestampMs / 16L;
         if ((amountF2 = (float)(amountF2 - amountD)) < amountF) {
            amountF2 = amountF;
         }
      } else if (amountF3 < -value) {
         double amountD2 = value * timestampMs / 16L < 0.05 ? 0.05 : value * timestampMs / 16L;
         if ((amountF2 = (float)(amountF2 + amountD2)) > amountF) {
            amountF2 = amountF;
         }
      } else {
         amountF2 = amountF;
      }

      return amountF2;
   }
}
