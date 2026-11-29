package baritone.api.utils;

import java.util.Arrays;

public final class BaritoneHelperUtilEntry implements BaritoneHelperUtilApi {
   private transient int count = 0;
   private transient BaritoneHelperUtil[] baritoneHelperUtilArray;
   private static int count2;

   @Override
   public final boolean isActive() {
      return this.count == 0;
   }

   public BaritoneHelperUtilEntry(int value) {
      this.baritoneHelperUtilArray = new BaritoneHelperUtil[value];
   }

   public BaritoneHelperUtilEntry() {
      this(1024);
   }

   @Override
   public final void updateBaritoneHelperUtil(BaritoneHelperUtil baritoneHelperUtil) {
      if (this.count >= this.baritoneHelperUtilArray.length - 1) {
         this.baritoneHelperUtilArray = Arrays.copyOf(this.baritoneHelperUtilArray, this.baritoneHelperUtilArray.length << 1);
      }

      this.count++;
      baritoneHelperUtil.calculatedImplausibleField = this.count;
      this.baritoneHelperUtilArray[this.count] = baritoneHelperUtil;
      this.updateBaritoneHelperUtil2(baritoneHelperUtil);
   }

   @Override
   public final BaritoneHelperUtil getBaritoneHelperUtil() {
      
      if (this.count == 0) {
         throw new IllegalStateException();
      }

      BaritoneHelperUtil baritoneHelperUtil2 = this.baritoneHelperUtilArray[1];
      BaritoneHelperUtil baritoneHelperUtil3 = this.baritoneHelperUtilArray[this.count];
      this.baritoneHelperUtilArray[1] = baritoneHelperUtil3;
      baritoneHelperUtil3.calculatedImplausibleField = 1;
      this.baritoneHelperUtilArray[this.count] = null;
      this.count--;
      baritoneHelperUtil2.calculatedImplausibleField = -1;
      if (this.count < 2) {
         return baritoneHelperUtil2;
      }

      int value = 1;
      int value2 = 2;
      double coordVal = baritoneHelperUtil3.coordVal;

      do {
         BaritoneHelperUtil baritoneHelperUtil4 = this.baritoneHelperUtilArray[value2];
         double coordVal2 = baritoneHelperUtil4.coordVal;
         if (value2 < this.count) {
            BaritoneHelperUtil baritoneHelperUtil5 = this.baritoneHelperUtilArray[value2 + 1];
            double coordVal3 = baritoneHelperUtil5.coordVal;
            if (coordVal2 > coordVal3) {
               value2++;
               coordVal2 = coordVal3;
               baritoneHelperUtil4 = baritoneHelperUtil5;
            }
         }

         if (coordVal <= coordVal2) {
            break;
         }

         this.baritoneHelperUtilArray[value] = baritoneHelperUtil4;
         this.baritoneHelperUtilArray[value2] = baritoneHelperUtil3;
         baritoneHelperUtil3.calculatedImplausibleField = value2;
         baritoneHelperUtil4.calculatedImplausibleField = value;
         value = value2;
      } while ((value2 <<= 1) <= this.count);

      return baritoneHelperUtil2;
   }

   public int getCount() {
      return this.count;
   }

   @Override
   public final void updateBaritoneHelperUtil2(BaritoneHelperUtil baritoneHelperUtil6) {
      int value = baritoneHelperUtil6.calculatedImplausibleField;
      int value2 = value >>> 1;
      double coordVal = baritoneHelperUtil6.coordVal;

      for (BaritoneHelperUtil baritoneHelperUtil7 = this.baritoneHelperUtilArray[value2]; value > 1 && baritoneHelperUtil7.coordVal > coordVal; baritoneHelperUtil7 = this.baritoneHelperUtilArray[value2]) {
         this.baritoneHelperUtilArray[value] = baritoneHelperUtil7;
         this.baritoneHelperUtilArray[value2] = baritoneHelperUtil6;
         baritoneHelperUtil6.calculatedImplausibleField = value2;
         baritoneHelperUtil7.calculatedImplausibleField = value;
         value = value2;
         value2 = value >>> 1;
      }
   }
}
