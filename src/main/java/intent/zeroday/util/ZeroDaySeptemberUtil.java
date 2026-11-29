package intent.zeroday.util;

public final class ZeroDaySeptemberUtil {
   public static ZeroDayHelper zeroDayHelper;
   public static ZeroDayHelper zeroDayHelper2;
   public static ZeroDayHelper zeroDayHelper3;
   public static ZeroDayHelper zeroDayHelper4;
   private static String augustText;
   public static ZeroDayHelper zeroDayHelper5;
   public static ZeroDayHelper zeroDayHelper6;
   public static ZeroDayHelper zeroDayHelper7;
   public static ZeroDayHelper zeroDayHelper8;
   public static ZeroDayHelper zeroDayHelper9;
   public static ZeroDayHelper zeroDayHelper10;
   public static ZeroDayHelper zeroDayHelper11;
   public static ZeroDayHelper zeroDayHelper12;
   public static ZeroDayHelper zeroDayHelper13;
   public static ZeroDayHelper zeroDayHelper14;
   public static ZeroDayHelper zeroDayHelper15;
   public static ZeroDayHelper zeroDayHelper16;
   public static ZeroDayHelper zeroDayHelper17;
   public static ZeroDayHelper zeroDayHelper18;
   public static ZeroDayHelper zeroDayHelper19;
   public static ZeroDayHelper zeroDayHelper20;
   public static ZeroDayHelper zeroDayHelper21;
   public static ZeroDayHelper zeroDayHelper22;
   public static ZeroDayHelper zeroDayHelper23;
   public static ZeroDayHelper zeroDayHelper24;
   public static ZeroDayHelper zeroDayHelper25;
   public static ZeroDayHelper zeroDayHelper34;
   public static ZeroDayHelper zeroDayHelper26;
   public static ZeroDayHelper zeroDayHelper27;
   public static ZeroDayHelper zeroDayHelper28;
   public static ZeroDayHelper zeroDayHelper29;
   public static ZeroDayHelper zeroDayHelper30;
   public static ZeroDayHelper zeroDayHelper31;
   public static ZeroDayHelper zeroDayHelper32;
   public static ZeroDayHelper zeroDayHelper33;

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

   static {
      String[] textArr = new String[]{
         "September 7, 2020",
         "September 18, 2017",
         "Caves & Cliffs: Part I",
         "June 8, 2021",
         "April 9, 2014 - June 26, 2014",
         "Caves & Cliffs: Part II",
         "June 23, 2020",
         "May 13, 2019",
         "August 22, 2018",
         "July 18, 2018",
         "The Update that Changed the World",
         "October 22, 2013 - February 26, 2014",
         "September 2, 2014 - December 9, 2015",
         "World of Color Update",
         "World of Color Update",
         "August 3, 2017",
         "Nether Update",
         "No Description Available",
         "May 27, 2019",
         "June 7, 2017",
         "Combat Update",
         "June 24, 2019",
         "May 10, 2016",
         "No Description Available",
         "Caves & Cliffs: Part I",
         "Exploration Update",
         "February 29, 2016",
         "Combat Update",
         "March 30, 2016",
         "No Description Available",
         "June 8, 2016 - June 23, 2016",
         "Village & Pillage",
         "December 17, 2019",
         "November 14, 2016",
         "The Update that Changed the World",
         "Nether Update",
         "April 23, 2019",
         "Exploration Update",
         "March 30, 2016",
         "December 10, 2019",
         "Update Aquatic",
         "Update Aquatic",
         "November 30, 2021 - December 10, 2021",
         "The Wild Update",
         "June 7, 2022",
         "Caves & Cliffs: Part II",
         "January 21, 2020",
         "December 20, 2016 - December 21, 2016",
         "July 6, 2021",
         "July 19, 2019",
         "Village & Pillage",
         "November 2, 2020 - January 13, 2021",
         "Buzzy Bees",
         "February 28, 2022",
         "Frostburn Update",
         "Buzzy Bees",
         "June 24, 2020",
         "October 22, 2018",
         "Bountiful Update",
         "August 11, 2020"
      };
      augustText = textArr[29];
      zeroDayHelper10 = new ZeroDayHelper(textArr[43], textArr[17], textArr[44]);
      zeroDayHelper17 = new ZeroDayHelper(textArr[45], textArr[23], textArr[53]);
      zeroDayHelper = new ZeroDayHelper(textArr[5], textArr[23], textArr[42]);
      zeroDayHelper16 = new ZeroDayHelper(textArr[2], textArr[23], textArr[48]);
      zeroDayHelper5 = new ZeroDayHelper(textArr[24], textArr[23], textArr[3]);
      zeroDayHelper12 = new ZeroDayHelper(textArr[35], textArr[23], textArr[51]);
      zeroDayHelper20 = new ZeroDayHelper(textArr[16], textArr[23], textArr[0]);
      zeroDayHelper19 = new ZeroDayHelper(textArr[16], textArr[23], textArr[59]);
      zeroDayHelper6 = new ZeroDayHelper(textArr[16], textArr[23], textArr[56]);
      zeroDayHelper2 = new ZeroDayHelper(textArr[16], textArr[23], textArr[6]);
      zeroDayHelper13 = new ZeroDayHelper(textArr[52], textArr[23], textArr[46]);
      zeroDayHelper3 = new ZeroDayHelper(textArr[55], textArr[23], textArr[32]);
      zeroDayHelper21 = new ZeroDayHelper(textArr[55], textArr[23], textArr[39]);
      zeroDayHelper8 = new ZeroDayHelper(textArr[31], textArr[23], textArr[49]);
      zeroDayHelper14 = new ZeroDayHelper(textArr[50], textArr[23], textArr[21]);
      zeroDayHelper27 = new ZeroDayHelper(textArr[50], textArr[23], textArr[18]);
      zeroDayHelper4 = new ZeroDayHelper(textArr[50], textArr[23], textArr[7]);
      zeroDayHelper22 = new ZeroDayHelper(textArr[50], textArr[23], textArr[36]);
      zeroDayHelper23 = new ZeroDayHelper(textArr[40], textArr[23], textArr[57]);
      zeroDayHelper11 = new ZeroDayHelper(textArr[41], textArr[23], textArr[8]);
      zeroDayHelper28 = new ZeroDayHelper(textArr[41], textArr[23], textArr[9]);
      zeroDayHelper7 = new ZeroDayHelper(textArr[13], textArr[23], textArr[1]);
      zeroDayHelper29 = new ZeroDayHelper(textArr[14], textArr[23], textArr[15]);
      zeroDayHelper31 = new ZeroDayHelper(textArr[14], textArr[23], textArr[19]);
      zeroDayHelper33 = new ZeroDayHelper(textArr[37], textArr[23], textArr[47]);
      zeroDayHelper18 = new ZeroDayHelper(textArr[25], textArr[23], textArr[33]);
      zeroDayHelper25 = new ZeroDayHelper(textArr[54], textArr[23], textArr[30]);
      zeroDayHelper9 = new ZeroDayHelper(textArr[20], textArr[23], textArr[22]);
      zeroDayHelper24 = new ZeroDayHelper(textArr[27], textArr[23], textArr[28]);
      zeroDayHelper34 = new ZeroDayHelper(textArr[27], textArr[23], textArr[38]);
      zeroDayHelper26 = new ZeroDayHelper(textArr[27], textArr[23], textArr[26]);
      zeroDayHelper15 = new ZeroDayHelper(textArr[58], textArr[23], textArr[12]);
      zeroDayHelper32 = new ZeroDayHelper(textArr[10], textArr[23], textArr[4]);
      zeroDayHelper30 = new ZeroDayHelper(textArr[34], textArr[23], textArr[11]);
   }
}
