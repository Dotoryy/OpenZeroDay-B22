package intent.zeroday.ui.component;

import java.awt.Color;

public final class GuiModernRainbowUtil {
   

   

   public static final String resolveString(int value) {
      return resolveString2(new Color(value));
   }

   public static final Color resolveColor(long timestampMs, float amountF) {
      float amountF2 = (float)((System.currentTimeMillis() * 2L * (0.001) + timestampMs / 1000000L * (0.001)) % (1.0));
      long timestampMs2 = Long.parseLong(Integer.toHexString(Color.HSBtoRGB(amountF2, 0.6058824F, 1.0F)), 16);
      Color color = new Color((int)timestampMs2);
      return new Color(
         color.getRed() / 255.0F * amountF / 1.0F, color.getGreen() / 255.0F * amountF / 1.0F, color.getBlue() / 255.0F * amountF / 1.0F, color.getAlpha() / 255.0F
      );
   }

   public static final String resolveString2(Color color2) {
      return Integer.toHexString(color2.getRGB()).substring(2);
   }

   public static final Color transformColor(Color color3, Color color4) {
      return transformColor4(color3, color4, 0.5);
   }

   public static final double transformDistance(double srcX, double srcY, double srcZ, double destX, double destY, double destZ) {
      double amountD = destX - srcX;
      double amountD2 = destY - srcY;
      double amountD3 = destZ - srcZ;
      return Math.sqrt(amountD * amountD + amountD2 * amountD2 + amountD3 * amountD3);
   }

   public static final String resolveString3(Color color5) {
      
      int red = color5.getRed();
      
      int green = color5.getGreen();
      int blue = color5.getBlue();
      String toString = Integer.toString(red, 16);
      String toString2 = Integer.toString(green, 16);
      String toString3 = Integer.toString(blue, 16);
      StringBuilder builder = new StringBuilder(String.valueOf(String.valueOf(toString.length() == 2 ? toString : "0" + toString)));
      String str = toString2;
      StringBuilder builder2 = builder;
      StringBuilder builder3;
      String str2;
      builder3 = builder2;
         str2 = str.length() == 2 ? toString2 : "0" + toString2;

      StringBuilder builder4 = builder3.append(str2);
      String str3 = toString3;
      StringBuilder builder5 = builder4;
      StringBuilder builder6;
      builder6 = builder5;
         str2 = str3.length() == 2 ? toString3 : "0" + toString3;

      return builder6.append(str2).toString();
   }

   public static final Color resolveColor2(long timestampMs, float amountF) {
      float amountF2 = (float)((System.currentTimeMillis() * 2L * (1.0E-4) + timestampMs / 10000000L * (0.001)) % (1.0));
      long timestampMs2 = Long.parseLong(Integer.toHexString(Color.HSBtoRGB(amountF2, 0.6058824F, 1.0F)), 16);
      Color color6 = new Color((int)timestampMs2);
      return new Color(
         color6.getRed() / 255.0F * amountF / 1.0F, color6.getGreen() / 255.0F * amountF / 1.0F, color6.getBlue() / 255.0F * amountF / 1.0F, color6.getAlpha() / 255.0F
      );
   }

   

   public static final int transformIndex(int value, double amountD) {
      Color color7 = new Color(value);
      float amountF = 0.003921569F * color7.getRed();
      float amountF2 = 0.003921569F * color7.getGreen();
      float amountF3 = 0.003921569F * color7.getBlue();
      return new Color(amountF, amountF2, amountF3, (float)amountD).getRGB();
   }

   public static final Color resolveColor3(long timestampMs, float amountF) {
      float amountF2 = (float)((System.currentTimeMillis() * 2L * (1.0E-4) + timestampMs / 10000000L * (0.001)) % (1.0));
      long timestampMs2 = Long.parseLong(Integer.toHexString(Color.HSBtoRGB(amountF2, 1.0F, 1.0F)), 16);
      Color color8 = new Color((int)timestampMs2);
      return new Color(color8.getRed() / 255.0F * amountF, color8.getGreen() / 255.0F * amountF, color8.getBlue() / 255.0F * amountF, color8.getAlpha() / 600.0F);
   }

   public static final double resolveDistance(Color color9, Color color10) {
      float[] floatValArr = new float[3];
      float[] floatValArr2 = new float[3];
      color9.getColorComponents(floatValArr);
      color10.getColorComponents(floatValArr2);
      return transformDistance(floatValArr[0], floatValArr[1], floatValArr[2], floatValArr2[0], floatValArr2[1], floatValArr2[2]);
   }

   public static final Color transformColor2(Color color11, double amountD) {
      
      int value = (int)Math.round(color11.getRed() * (1.0 + amountD));
      int value2 = (int)Math.round(color11.getGreen() * (1.0 + amountD));
      int value3 = (int)Math.round(color11.getBlue() * (1.0 + amountD));
      if (value < 0) {
         value = 0;
      } else if (value > 255) {
         value = 255;
      }

      if (value2 < 0) {
         value2 = 0;
      } else if (value2 > 255) {
         value2 = 255;
      }

      if (value3 < 0) {
         value3 = 0;
      } else if (value3 > 255) {
         value3 = 255;
      }

      int alpha = color11.getAlpha();
      return new Color(value, value2, value3, alpha);
   }

   public static final Color transformColor3(Color color12, double amountD) {
      int value = (int)Math.round(color12.getRed() * (1.0 - amountD));
      int value2 = (int)Math.round(color12.getGreen() * (1.0 - amountD));
      int value3 = (int)Math.round(color12.getBlue() * (1.0 - amountD));
      if (value < 0) {
         value = 0;
      } else if (value > 255) {
         value = 255;
      }

      if (value2 < 0) {
         value2 = 0;
      } else if (value2 > 255) {
         value2 = 255;
      }

      if (value3 < 0) {
         value3 = 0;
      } else if (value3 > 255) {
         value3 = 255;
      }

      int alpha = color12.getAlpha();
      return new Color(value, value2, value3, alpha);
   }

   public static final Color resolveColor4(long timestampMs, float amountF) {
      float amountF2 = (float)((System.currentTimeMillis() * 2L * (1.0E-4) + timestampMs / 10000000L * (0.001)) % (1.0));
      long timestampMs2 = Long.parseLong(Integer.toHexString(Color.HSBtoRGB(amountF2, 0.6058824F, 1.0F)), 16);
      Color color13 = new Color((int)timestampMs2);
      return new Color(
         color13.getRed() / 255.0F * amountF / 1.0F, color13.getGreen() / 255.0F * amountF / 1.0F, color13.getBlue() / 255.0F * amountF / 1.0F, color13.getAlpha() / 320.0F
      );
   }

   public static final boolean canAcceptColor(Color color14) {
      float amountF = color14.getRed() / 255.0F;
      float amountF2 = color14.getGreen() / 255.0F;
      float amountF3 = color14.getBlue() / 255.0F;
      return canAcceptDistance(amountF, amountF2, amountF3);
   }

   public static final double resolveDistance2(double[] doubleValArr, double[] doubleValArr2) {
      return transformDistance(doubleValArr[0], doubleValArr[1], doubleValArr[2], doubleValArr2[0], doubleValArr2[1], doubleValArr2[2]);
   }

   public static final Color transformColor4(Color color15, Color color16, double amountD) {
      float amountF = (float)amountD;
      float amountF2 = 1.0F - amountF;
      float[] floatValArr3 = new float[3];
      float[] floatValArr4 = new float[3];
      color15.getColorComponents(floatValArr3);
      color16.getColorComponents(floatValArr4);
      return new Color(floatValArr3[0] * amountF + floatValArr4[0] * amountF2, floatValArr3[1] * amountF + floatValArr4[1] * amountF2, floatValArr3[2] * amountF + floatValArr4[2] * amountF2);
   }

   public static final boolean canAcceptDistance(double posX, double posY, double posZ) {
      double amountD = transformDistance(posX, posY, posZ, 1.0, 1.0, 1.0);
      double amountD2 = transformDistance(posX, posY, posZ, 0.0, 0.0, 0.0);
      return amountD2 < amountD;
   }

   public static final float[] resolveAngleArray(int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      return new float[]{amountF2, amountF3, amountF4, amountF};
   }

   public static final int resolveIndex(String str) {
      

      try {
         return str.equalsIgnoreCase("rainbow") ? resolveColor5(0L, 1.0F).getRGB() : Integer.parseInt(str, 16);
      } catch (NumberFormatException numberFormatException) {
         return -1;
      }
   }

   public static final Color resolveColor5(long timestampMs, float amountF) {
      float amountF2 = (float)((System.currentTimeMillis() * 2L * (1.0E-4) + timestampMs / 10000000L * (0.001)) % (1.0));
      long timestampMs2 = Long.parseLong(Integer.toHexString(Color.HSBtoRGB(amountF2, 1.0F, 1.0F)), 16);
      Color color17 = new Color((int)timestampMs2);
      return new Color(color17.getRed() / 255.0F * amountF, color17.getGreen() / 255.0F * amountF, color17.getBlue() / 255.0F * amountF, color17.getAlpha() / 255.0F);
   }
}
