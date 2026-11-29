package intent.zeroday.ui.component;


public final class ModernGuiMathUtil {
   public static final double resolveDistance(float amountF, float amountF2) {
      double amountD = 0.0;
      
      double amountD2 = 0.0;
      double amountD3 = 1.0;
      if (0.0F == amountF) {
         return 0.0;
      }

      if (1.0F == amountF) {
         return 1.0;
      }

      if (amountD2 == 0.0) {
         amountD2 = 0.3;
      }

      if (amountD3 < 1.0) {
         amountD3 = 1.0;
         amountD = amountD2 / (4.0);
      } else {
         amountD = amountD2 / (6.283185307179586) * Math.asin((1.0) / amountD3);
      }

      return amountD3 * Math.pow(2.0, -10.0F * amountF) * Math.sin((amountF - amountD) * (amountF2 * (Math.PI + 0.0)) / amountD2) + (1.0);
   }
}
