package baritone.api.movement;

public interface ActionCostValues {
   double coordVal2 = transformDistance(1.25);
   double coordVal3 = 0.9265693768820937;
   double coordVal4 = 15.384615384615383;
   double coordVal5 = 6.666666666666667;
   double coordVal6 = 8.51063829787234;
   double coordVal7 = 1000000.0;
   double coordVal8 = 9.09090909090909;
   double[] doubleValueArray = f_();
   double coordVal9 = 9.26569376882094;
   double coordVal10 = 3.563791874554526;
   double coordVal11 = 4.63284688441047;
   double coordVal12 = 3.7062775075283763;
   double coordVal13 = transformDistance(0.25);
   double coordVal14 = coordVal2 - ActionCostValues.coordVal13;
   double coordVal15 = 0.7692444761225944;

   static double transformDistance(double amountD) {
      if (amountD == 0.0) {
         return 0.0;
      }

      double amountD2 = amountD;
      int value = 0;

      while (true) {
         double amountD3 = resolveDistance7(value);
         if (amountD2 <= amountD3) {
            return value + amountD2 / amountD3;
         }

         amountD2 -= amountD3;
         value++;
      }
   }

   static double resolveDistance7(int value) {
      return (Math.pow(0.98, value) - 1.0) * -3.92;
   }

   static double transformDistance2(double amountD) {
      return -3.92 * (99.0 - 49.5 * (Math.pow(0.98, amountD) + 1.0) - amountD);
   }

   static double[] f_() {
      double[] doubleValArr = new double[257];

      for (int idx = 0; idx < 257; idx++) {
         doubleValArr[idx] = transformDistance(idx);
      }

      return doubleValArr;
   }
}
