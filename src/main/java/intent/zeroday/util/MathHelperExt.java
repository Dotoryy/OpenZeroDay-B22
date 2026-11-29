package intent.zeroday.util;

import java.util.Random;
import java.util.UUID;
import net.minecraft.util.Vec3i;

public final class MathHelperExt {
   private static double coordVal;
   private static float[] floatValueArray = new float[65536];
   private static int[] intValueArray;
   public static float factor = transformAngle4(2.0F);
   private static double[] doubleValueArray;
   private static double[] doubleValueArray2;
   
   private static Random random = new Random();
   
   

   public static final double transformDistance(double amountD, double amountD2) {
      if (amountD < 0.0) {
         amountD = -amountD;
      }

      if (amountD2 < 0.0) {
         amountD2 = -amountD2;
      }

      return amountD > amountD2 ? amountD : amountD2;
   }

   public static final UUID resolveUUID(Random random2) {
      long timestampMs = random2.nextLong() & -61441L | 16384L;
      long timestampMs2 = random2.nextLong() & 0x3FFFFFFFFFFFFFFFL | Long.MIN_VALUE;
      return new UUID(timestampMs, timestampMs2);
   }

   public static final double transformDistance2(double amountD, double amountD2) {
      return (amountD % amountD2 + amountD2) % amountD2;
   }

   public static final int transformIndex(int posX, int posY, int posZ) {
      if (posX < posY) {
         return posY;
      } else {
         return posX > posZ ? posZ : posX;
      }
   }

   public static final float resolveAngle(double amountD) {
      return (float)Math.sqrt(amountD);
   }

   public static final int resolveIndex(double amountD) {
      return (int)(amountD >= 0.0 ? amountD : -amountD + (1.0));
   }

   public static final int transformIndex2(int posX, int posY, int posZ) {
      int value = (posX << 8) + posY;
      return (value << 8) + posZ;
   }

   public static final double resolveDistance(Random random3, double amountD, double amountD2) {
      return amountD >= amountD2 ? amountD : random3.nextDouble() * (amountD2 - amountD) + amountD;
   }

   

   private static final boolean canAcceptIndex(int value) {
      return value != 0 && (value & value - 1) == 0;
   }

   public static final int resolveIndex2(float amountF) {
      int value = (int)amountF;
      return amountF < value ? value - 1 : value;
   }

   public static final UUID getUUID() {
      return resolveUUID(random);
   }

   public static final float transformAngle(float amountF) {
      return floatValueArray[(int)(amountF * 10430.378F + 16384.0F) & 65535];
   }

   static {
      for (int idx = 0; idx < 65536; idx++) {
         floatValueArray[idx] = (float)Math.sin(idx * (Math.PI - 0.0) * (2.0) / (65536.0));
      }
      intValueArray = new int[]{0, 1, 28, 2, 29, 14, 24, 3, 30, 22, 20, 15, 25, 17, 4, 8, 31, 27, 13, 23, 21, 19, 16, 7, 26, 12, 18, 6, 11, 5, 10, 9};
      coordVal = Double.longBitsToDouble(0x42B0000000000000L);
      doubleValueArray2 = new double[257];
      doubleValueArray = new double[257];
      for (int idx2 = 0; idx2 < 257; idx2++) {
         double amountD = idx2 / (256.0);
         double amountD2 = Math.asin(amountD);
         doubleValueArray[idx2] = Math.cos(amountD2);
         doubleValueArray2[idx2] = amountD2;
      }
   }

   public static final int transformIndex3(int value) {
      value %= 360;
      if (value >= 180) {
         value -= 360;
      }

      if (value < -180) {
         value += 360;
      }

      return value;
   }

   public static final float transformAngle2(float amountF, float amountF2) {
      return (amountF % amountF2 + amountF2) % amountF2;
   }

   public static final double transformDistance3(double amountD, double amountD2) {
      double amountD3 = amountD2 * amountD2 + amountD * amountD;
      if (Double.isNaN(amountD3)) {
         return Double.NaN - 0.0;
      }

      boolean condition = amountD < 0.0;
      if (condition) {
         amountD = -amountD;
      }

      boolean condition2 = amountD2 < 0.0;
      if (condition2) {
         amountD2 = -amountD2;
      }

      boolean condition3 = amountD > amountD2;
      if (condition3) {
         double amountD4 = amountD2;
         amountD2 = amountD;
         amountD = amountD4;
      }

      double amountD5 = transformDistance9(amountD3);
      amountD2 *= amountD5;
      amountD *= amountD5;
      double amountD6 = coordVal + amountD;
      int value = (int)Double.doubleToRawLongBits(amountD6);
      double amountD7 = doubleValueArray2[value];
      double amountD8 = doubleValueArray[value];
      double amountD9 = amountD6 - coordVal;
      double amountD10 = amountD * amountD8 - amountD2 * amountD9;
      double amountD11 = (6.0 + amountD10 * amountD10) * amountD10 * (0.16666666666666666);
      double amountD12 = amountD7 + amountD11;
      if (condition3) {
         amountD12 = 1.5707963267948966 - amountD12;
      }

      if (condition2) {
         amountD12 = 3.141592653589793 - amountD12;
      }

      if (condition) {
         amountD12 = -amountD12;
      }

      return amountD12;
   }

   public static final int resolveIndex3(String str, int value) {
      try {
         return Integer.parseInt(str);
      } catch (Throwable err) {
         return value;
      }
   }

   public static final float resolveAngle2(Random random4, float amountF, float amountF2) {
      return amountF >= amountF2 ? amountF : random4.nextFloat() * (amountF2 - amountF) + amountF;
   }

   public static final int transformIndex4(int value, int value2) {
      return (value % value2 + value2) % value2;
   }

   public static final long resolveTime(double amountD) {
      long timestampMs = (long)amountD;
      return amountD < timestampMs ? timestampMs - 1L : timestampMs;
   }

   public static final double resolveDistance2(long[] longValArr) {
      long timestampMs = 0L;
      long[] longValArr2 = longValArr;
      int length = longValArr.length;

      for (int idx = 0; idx < length; idx++) {
         long timestampMs2 = longValArr2[idx];
         timestampMs += timestampMs2;
      }

      return (double)timestampMs / longValArr.length;
   }

   public static final int transformIndex5(int value, int value2) {
      if (value2 == 0) {
         return 0;
      }

      if (value == 0) {
         return value2;
      }

      if (value < 0) {
         value2 *= -1;
      }

      int value3 = value % value2;
      return value3 == 0 ? value : value + value2 - value3;
   }

   public static final float transformAngle3(float amountF) {
      return amountF >= 0.0F ? amountF : -amountF;
   }

   public static final int transformIndex6(int value, int value2) {
      int value3 = (value & 0xFF0000) >> 16;
      int value4 = (value2 & 0xFF0000) >> 16;
      int value5 = (value & 0xFF00) >> 8;
      int value6 = (value2 & 0xFF00) >> 8;
      int value7 = (value & 0xFF) >> 0;
      int value8 = (value2 & 0xFF) >> 0;
      int value9 = (int)((float)value3 * value4 / 255.0F);
      int value10 = (int)((float)value5 * value6 / 255.0F);
      int value11 = (int)((float)value7 * value8 / 255.0F);
      return value & 0xFF000000 | value9 << 16 | value10 << 8 | value11;
   }

   public static final int resolveIndex4(float amountF, float amountF2, float amountF3) {
      return transformIndex2(resolveIndex2(amountF * 255.0F), resolveIndex2(amountF2 * 255.0F), resolveIndex2(amountF3 * 255.0F));
   }

   public static final int resolveIndex5(float amountF, float amountF2, float amountF3) {
      
      
      int value = (int)(amountF * 6.0F) % 6;
      
      float amountF4 = amountF * 6.0F - value;
      float amountF5 = amountF3 * (1.0F - amountF2);
      float amountF6 = amountF3 * (1.0F - amountF4 * amountF2);
      float amountF7 = amountF3 * (1.0F - (1.0F - amountF4) * amountF2);
      float amountF8;
      float amountF9;
      float amountF10;
      switch (value) {
         case 0:
            amountF8 = amountF3;
            amountF9 = amountF7;
            amountF10 = amountF5;
            break;
         case 1:
            amountF8 = amountF6;
            amountF9 = amountF3;
            amountF10 = amountF5;
            break;
         case 2:
            amountF8 = amountF5;
            amountF9 = amountF3;
            amountF10 = amountF7;
            break;
         case 3:
            amountF8 = amountF5;
            amountF9 = amountF6;
            amountF10 = amountF3;
            break;
         case 4:
            amountF8 = amountF7;
            amountF9 = amountF5;
            amountF10 = amountF3;
            break;
         case 5:
            amountF8 = amountF3;
            amountF9 = amountF5;
            amountF10 = amountF6;
            
            break;
         default:
            throw new RuntimeException(
               "Something went wrong when converting from HSV to RGB. Input was " + amountF + ", " + amountF2 + ", " + amountF3
            );
      }

      int value2 = transformIndex((int)(amountF8 * 255.0F), 0, 255);
      int value3 = transformIndex((int)(amountF9 * 255.0F), 0, 255);
      int value4 = transformIndex((int)(amountF10 * 255.0F), 0, 255);
      return value2 << 16 | value3 << 8 | value4;
   }

   public static final int transformIndex7(int value, int value2) {
      return value < 0 ? -((-value - 1) / value2) - 1 : value / value2;
   }

   public static final int transformIndex8(int value) {
      int value2 = value - 1;
      value2 |= value2 >> 1;
      value2 |= value2 >> 2;
      value2 |= value2 >> 4;
      value2 |= value2 >> 8;
      value2 |= value2 >> 16;
      return value2 + 1;
   }

   public static final long resolveTime2(Vec3i vec3i) {
      return resolveTime3(vec3i.getX(), vec3i.getY(), vec3i.getZ());
   }

   public static final float transformAngle4(float amountF) {
      return (float)Math.sqrt(amountF);
   }

   public static final double transformDistance4(double amountD) {
      return amountD - Math.floor(amountD);
   }

   public static final long resolveTime3(int posX, int posY, int posZ) {
      long timestampMs = posX * 3129871 ^ posZ * 116129781L ^ posY;
      return timestampMs * timestampMs * 42317861L + timestampMs * 11L;
   }

   

   public static final float transformAngle5(float amountF) {
      amountF %= 360.0F;
      if (amountF >= 180.0F) {
         amountF -= 360.0F;
      }

      if (amountF < -180.0F) {
         amountF += 360.0F;
      }

      return amountF;
   }

   public static final int transformIndex9(int value) {
      return transformIndex11(value) - (canAcceptIndex(value) ? 0 : 1);
   }

   public static final int resolveIndex6(String str, int value, int value2) {
      return Math.max(value2, resolveIndex3(str, value));
   }

   public static final int transformIndex10(int value) {
      value ^= value >>> 16;
      value *= -2048144789;
      value ^= value >>> 13;
      value *= -1028477387;
      return value ^ value >>> 16;
   }

   public static final double transformDistance5(double amountD) {
      amountD %= 360.0;
      if (amountD >= 180.0) {
         amountD -= 360.0;
      }

      if (amountD < (-180.0)) {
         amountD += 360.0;
      }

      return amountD;
   }

   public static final int resolveIndex7(double amountD) {
      int value = (int)amountD;
      return amountD < value ? value - 1 : value;
   }

   public static final int transformIndex11(int value) {
      value = canAcceptIndex(value) ? value : transformIndex8(value);
      return intValueArray[(int)(value * 125613361L >> 27) & 31];
   }

   public static final double transformDistance6(double posX, double posY, double posZ) {
      if (posZ < 0.0) {
         return posX;
      } else {
         return posZ > 1.0 ? posY : posX + (posY - posX) * posZ;
      }
   }

   public static final float transformAngle6(float amountF) {
      return floatValueArray[(int)(amountF * 10430.378F) & 65535];
   }

   public static final boolean canAcceptAngle(float amountF, float amountF2) {
      return transformAngle3(amountF2 - amountF) < 1.0E-5F;
   }

   public static final float transformAngle7(float amountF, float amountF2, float amountF3) {
      if (amountF < amountF2) {
         return amountF2;
      } else {
         return amountF > amountF3 ? amountF3 : amountF;
      }
   }

   public static final int resolveIndex8(Random random5, int value, int value2) {
      return value >= value2 ? value : random5.nextInt(value2 - value + 1) + value;
   }

   public static final int resolveIndex9(double amountD) {
      return (int)(amountD + (1024.0)) - 1024;
   }

   public static final double resolveDistance3(String str, double amountD) {
      try {
         return Double.parseDouble(str);
      } catch (Throwable err2) {
         return amountD;
      }
   }

   public static final double resolveDistance4(String str, double amountD, double amountD2) {
      return Math.max(amountD2, resolveDistance3(str, amountD));
   }

   public static final int resolveIndex10(double amountD) {
      int value = (int)amountD;
      return amountD > value ? value + 1 : value;
   }

   public static final double transformDistance7(double posX, double posY, double posZ) {
      if (posX < posY) {
         return posY;
      } else {
         return posX > posZ ? posZ : posX;
      }
   }

   public static final double transformDistance8(double posX, double posY, double posZ) {
      return (posX - posY) / (posZ - posY);
   }

   public static final int transformIndex12(int value) {
      return value >= 0 ? value : -value;
   }

   public static final int resolveIndex11(float amountF) {
      int value = (int)amountF;
      return amountF > value ? value + 1 : value;
   }

   public static final double transformDistance9(double amountD) {
      double amountD2 = (0.5) * amountD;
      long timestampMs = Double.doubleToRawLongBits(amountD);
      timestampMs = 0x5FE6EB50C7B537AAL - (timestampMs >> 1);
      amountD = Double.longBitsToDouble(timestampMs);
      return amountD * (1.5 - amountD2 * amountD * amountD);
   }
}
