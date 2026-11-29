package intent.zeroday.util.module;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;

public final class SpeedUtil {
   private static Random random = new Random();

   public static final float resolveAngle(String str, String str2) {
      int value = Math.min(str.length(), str2.length()) / 2 + Math.min(str.length(), str2.length()) % 2;
      
      StringBuffer stringBuffer = resolveStringBuffer(str, str2, value);
      StringBuffer stringBuffer2 = resolveStringBuffer(str2, str, value);
      if (stringBuffer.length() != 0 && stringBuffer2.length() != 0) {
         if (stringBuffer.length() != stringBuffer2.length()) {
            return 0.0F;
         }

         int value2 = 0;
         int count = stringBuffer.length();

         for (int idx = 0; idx < count; idx++) {
            if (stringBuffer.charAt(idx) != stringBuffer2.charAt(idx)) {
               value2++;
            }
         }

         value2 = (int)(value2 / 2.0F);
         return ((float)stringBuffer.length() / str.length() + (float)stringBuffer2.length() / str2.length() + (float)(stringBuffer.length() - value2) / stringBuffer.length()) / 3.0F;
      } else {
         return 0.0F;
      }
   }

   public static final Random getRandom() {
      return random;
   }

   public static final int transformIndex(int value, int value2) {
      return new Random().nextInt(value2 - value + 1) + value;
   }

   public static final double transformDistance(double amountD, double amountD2) {
      double amountD3 = (1.0) / amountD2;
      return Math.round(amountD * amountD3) / amountD3;
   }

   public static final int transformIndex2(int value, int value2) {
      return value + random.nextInt(value2 - value + 1);
   }

   public static final float getAngle() {
      return random.nextFloat();
   }

   public static final int transformIndex3(int value, int value2) {
      return new Random().nextInt(value2 - value + 1) + value;
   }

   public static final double transformDistance2(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal = new BigDecimal(amountD);
      bigDecimal = bigDecimal.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal.doubleValue();
   }

   private SpeedUtil() {
   }

   public static final double transformDistance3(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal2 = new BigDecimal(amountD);
      bigDecimal2 = bigDecimal2.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal2.doubleValue();
   }

   public static final float transformAngle(float amountF, float amountF2, float amountF3) {
      if (amountF < amountF2) {
         return amountF2;
      } else {
         return amountF > amountF3 ? amountF3 : amountF;
      }
   }

   private static final StringBuffer resolveStringBuffer(String str, String str2, int value) {
      StringBuffer stringBuffer3 = new StringBuffer();
      StringBuffer stringBuffer4 = new StringBuffer(str2);
      int count = str.length();
      int count2 = str2.length();

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         boolean enabled = false;

         for (int idx2 = Math.max(0, idx - value); !enabled && idx2 < Math.min(idx + value, count2 - 1); idx2++) {
            if (stringBuffer4.charAt(idx2) == charCode) {
               enabled = true;
               stringBuffer3.append(charCode);
               stringBuffer4.setCharAt(idx2, '\u0000');
            }
         }
      }

      return stringBuffer3;
   }

   public static final int transformIndex4(int value) {
      return random.nextInt(value);
   }
}
