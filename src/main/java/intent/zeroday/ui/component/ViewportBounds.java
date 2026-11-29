package intent.zeroday.ui.component;

import net.minecraft.entity.Entity;

public final class ViewportBounds {
   public static int count;
   public static int count2;
   public static int count3;
   public static int count4;

   public static final String transformString(String str) {
      String str2 = "";
      int count2 = str.length();

      for (int idx = 0; idx < count2; idx++) {
         char charCode = (char)(str.charAt(idx) + count);
         if (charCode > 'z') {
            str2 = str2 + (char)(str.charAt(idx) - (26 - count));
         } else {
            str2 = str2 + (char)(str.charAt(idx) + count);
         }
      }

      return str2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static final String transformString2(String str) {
      Entity[] entityArr = null;
      String str2 = "";
      int count = str.length();
      Entity[] entityArr2 = entityArr;
      int value = 0;
      String str3;
      if (value >= count) {
         str3 = str2;
         if (entityArr2 == null) {
            return str2;
         }
      } else {
         str3 = str;
      }

      while (true) {
         label35: {
            char charCode = (char)(str3.charAt(value) + count2);
            if (charCode <= 'z') {
                  str2 = str2 + (char)(str.charAt(value) + count2);
                  value++;
                  break label35;
               }

               str2 = str2 + (char)(str.charAt(value) - (26 - count2));

            value++;
         }

         if (value >= count) {
            str3 = str2;
            return str2;
         } else {
            str3 = str;
         }
      }
   }

   public static final String transformString3(String str) {
      String str2 = "";
      int count = str.length();

      for (int idx = 0; idx < count; idx++) {
         char charCode = (char)(str.charAt(idx) + count4);
         if (charCode > 'z') {
            str2 = str2 + (char)(str.charAt(idx) - (26 - count4));
         } else {
            str2 = str2 + (char)(str.charAt(idx) + count4);
         }
      }

      return str2;
   }

   public static final String transformString4(String str) {
      String str2 = "";
      int count = str.length();

      for (int idx = 0; idx < count; idx++) {
         char charCode = (char)(str.charAt(idx) + count3);
         if (charCode > 'z') {
            str2 = str2 + (char)(str.charAt(idx) - (26 - count3));
         } else {
            str2 = str2 + (char)(str.charAt(idx) + count3);
         }
      }

      return str2;
   }
}
