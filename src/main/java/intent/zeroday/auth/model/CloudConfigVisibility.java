package intent.zeroday.auth.model;

public enum CloudConfigVisibility {
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbS") PUBLIC_TYPE(0),
   @com.google.gson.annotations.SerializedName("AMwtKG") PRIVATE_TYPE(2),
   @com.google.gson.annotations.SerializedName("gMZV3AYRhqbSBWJxcl1LZ") UNLISTED(1);

   private transient int count;

   public static final CloudConfigVisibility resolveCloudConfigVisibility(int value) {
      switch (value) {
         case 0:
            return PUBLIC_TYPE;
         case 1:
            return UNLISTED;
         case 2:
            return PRIVATE_TYPE;
         default:
            return null;
      }
   }

   private static final String a(byte[] byteValArr) {
      int value = 0;
      int length;
      char[] charValArr = new char[length = byteValArr.length];

      for (int idx = 0; idx < length; idx++) {
         int value2;
         if ((value2 = 255 & byteValArr[idx]) < 192) {
            charValArr[value++] = (char)value2;
         } else if (value2 < 224) {
            char charCode = (char)((char)(value2 & 31) << 6);
            byte byteData = byteValArr[++idx];
            charCode = (char)(charCode | (char)(byteData & 63));
            charValArr[value++] = charCode;
         } else if (idx < length - 2) {
            char charCode2 = (char)((char)(value2 & 15) << '\f');
            byte byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63) << 6);
            byteData2 = byteValArr[++idx];
            charCode2 = (char)(charCode2 | (char)(byteData2 & 63));
            charValArr[value++] = charCode2;
         }
      }

      return new String(charValArr, 0, value);
   }

   CloudConfigVisibility(int count) {
      this.count = count;
   }

   static {
      String[] textArr = new String[]{"PRIVATE", "PUBLIC", "UNLISTED"};
   }

   public int getCount() {
      return this.count;
   }
}
