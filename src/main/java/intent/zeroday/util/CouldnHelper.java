package intent.zeroday.util;


public final class CouldnHelper {
   private transient int[] numberdwillbezeroField;

   @Override
   public String toString() {
      String str = "";

      for (int idx = 0; idx < this.numberdwillbezeroField.length; idx++) {
         if (idx > 0) {
            str = str + '.';
         }

         str = str + this.numberdwillbezeroField[idx];
      }

      return str;
   }

   public boolean canAcceptCouldnHelper(CouldnHelper couldnHelper) {
      int minVal = Math.min(this.numberdwillbezeroField.length, couldnHelper.numberdwillbezeroField.length);

      for (int idx = 0; idx < minVal; idx++) {
         if (this.numberdwillbezeroField[idx] > couldnHelper.numberdwillbezeroField[idx]) {
            return true;
         }
      }

      return this.numberdwillbezeroField.length > couldnHelper.numberdwillbezeroField.length;
   }

   @Override
   public boolean equals(Object target) {
      if (!(target instanceof CouldnHelper)) {
         return false;
      }

      CouldnHelper couldnHelper2 = (CouldnHelper)target;
      if (couldnHelper2 == this) {
         return true;
      }

      if (this.numberdwillbezeroField.length != couldnHelper2.numberdwillbezeroField.length) {
         return false;
      }

      for (int idx = 0; idx < this.numberdwillbezeroField.length; idx++) {
         if (this.numberdwillbezeroField[idx] != couldnHelper2.numberdwillbezeroField[idx]) {
            return false;
         }
      }

      return true;
   }

   public CouldnHelper(String str) {
      
      
      
      String[] textArr = str.trim().split("\\.");
      this.numberdwillbezeroField = new int[textArr.length];

      for (int idx = 0; idx < textArr.length; idx++) {
         try {
            this.numberdwillbezeroField[idx] = Integer.parseInt(textArr[idx]);
         } catch (NumberFormatException numberFormatException) {
            
            
            MCEFUtil.handleString("Couldn't parse %s. Number %d will be zero.", str, idx);
            numberFormatException.printStackTrace();
            this.numberdwillbezeroField[idx] = 0;
         }
      }

      int value = this.numberdwillbezeroField.length - 1;

      while (value >= 0 && this.numberdwillbezeroField[value] == 0) {
         value--;
      }

      if (++value != this.numberdwillbezeroField.length) {
         int[] intValArr = new int[value];
         System.arraycopy(this.numberdwillbezeroField, 0, intValArr, 0, value);
         this.numberdwillbezeroField = intValArr;
      }
   }
}
