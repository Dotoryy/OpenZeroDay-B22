package intent.zeroday.util;


public final class StringJoinFormat {
   public static final String transformString(String str) {
      byte byteData = 0;
      if (str.startsWith("\"")) {
         byteData = 1;
      }

      int count = str.length();
      if (str.endsWith("\"")) {
         count = str.length() - 1;
      }

      return str.substring(byteData, count);
   }

   public static final String transformString2(String str, String str2, String str3) {
      

      boolean enabled = str.contains(str2);
      if (enabled) {
         boolean enabled2 = str.contains(str3);
         if (enabled2) {
            int value = str.indexOf(str2) + str2.length() + 1;
            String substring = str.substring(value);
            int value2 = substring.lastIndexOf(str3);
            return substring.substring(0, value2);
         }
      }

      return null;
   }

   public static final String transformString3(String str, String str2, String str3) {
      
      String str4 = null;
      int value = str.indexOf(str2);
      int value2 = str.indexOf(str3, value + str2.length());
      

      byte byteData = -1;
      int value3 = value;
      if (value3 != byteData) {
         byte byteData2 = -1;
         int value4 = value2;
         if (value4 != byteData2) {
            int value5 = value + str2.length();
            str4 = str.substring(value5, value2);
         }
      }

      return str4;
   }

   private StringJoinFormat() {
   }
}
