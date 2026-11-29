package intent.zeroday.ui.component;


public final class AllowedTextChars {
   public static char[] charValArray = new char[]{'/', '\n', '\r', '\t', '\u0000', '\f', '`', '?', '*', '\\', '<', '>', '|', '"', ':'};

   public static final boolean canAcceptChar(char charCode) {
      
      char charCode2 = charCode;
      if (charCode != 167 && charCode >= ' ' && charCode != 127) {
            return true;
         }

         charCode2 = 0;

      return (((charCode2) & 1) != 0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final String transformString(String str) {
      
      StringBuilder builder = new StringBuilder();
      
      char[] charValArr;
      int length = (charValArr = str.toCharArray()).length;
      int value = 0;
      if ((value >= length)) {
         return builder.toString();
      }

      do {
         char charCode = charValArr[value];
         if (canAcceptChar(charCode)) {
            builder.append(charCode);
         }
      } while (++value < length);

      return builder.toString();
   }
}
