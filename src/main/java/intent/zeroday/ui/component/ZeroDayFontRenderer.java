package intent.zeroday.ui.component;

import net.minecraft.client.gui.*;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.ArrayList;
import intent.zeroday.ui.hud.HudRenderer;
import intent.zeroday.ui.component.GuiModernRainbowUtil;
import intent.zeroday.util.EntityUtil;
import intent.zeroday.ui.component.FontGlyphMetrics;
import intent.zeroday.ui.component.CustomFontRendererUtil;
import intent.zeroday.util.GuiFeaturesHelper;
import java.awt.Color;
import java.awt.Font;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

public final class ZeroDayFontRenderer extends CustomFontRendererUtil {
   private transient int[] intValueArray;
   public transient FontGlyphMetrics[] fontGlyphMetricsArray2;
   
   public transient FontGlyphMetrics[] fontGlyphMetricsArray3;
   public transient DynamicTexture dynamicTexture2;
   public transient FontGlyphMetrics[] fontGlyphMetricsArray4;
   
   public transient DynamicTexture dynamicTexture3;
   
   private transient String abcdefklmnorText;
   public transient DynamicTexture dynamicTexture4;

   @Override
   public String transformString3(String replaceAll, int value, boolean enabled) {
      
      replaceAll = replaceAll.replaceAll(".", ".");
      return this.trimStringToWidth(replaceAll, value, enabled);
   }

   @Override
   public int resolveIndex5(String str, float amountF, float amountF2, int value) {
      
      float amountF3 = this.resolveAngle10(str, amountF + (0.5), amountF2 + (0.5), value, true);
      return (int)Math.max(amountF3, this.resolveAngle10(str, amountF, amountF2, value, false));
   }

   @Override
   public void renderFont(Font font2) {
      
      
      super.renderFont(font2);
      this.renderOverlay();
   }

   @Override
   public int resolveIndex7(String str, double amountD, float amountF, int value) {
      
      return (int)this.resolveAngle12(str.replaceAll(".", "."), amountD, amountF, value, false, 8.0F);
   }

   private float resolveAngle9(char charCode) {
      
      if (charCode == 167) {
         return -1.0F;
      } else if (charCode == ' ') {
         return 2.0F;
      } else {
         int value = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000"
            .indexOf(charCode);
         if (charCode > 0 && value != -1) {
            return this.fontGlyphMetricsArray[value].count3 / 2.0F - 4.0F;
         } else if (this.fontGlyphMetricsArray[charCode].count3 / 2.0F - 4.0F != 0.0F) {
            int value2 = (int)(this.fontGlyphMetricsArray[charCode].count3 / 2.0F - 4.0F) >>> 4;
            int value3 = (int)(this.fontGlyphMetricsArray[charCode].count3 / 2.0F - 4.0F) & 15;
            value2 &= 15;
            value3++;
            return (value3 - value2) / 2 + 1;
         } else {
            return 0.0F;
         }
      }
   }

   @Override
   public double resolveDistance(String str) {
      
      return this.resolveDistance2(str.replaceAll(".", "."), 8.0F);
   }

   

   @Override
   public float resolveAngle8(String str, float amountF, float amountF2, int value) {
      
      
      return (int)this.resolveAngle10(str, amountF - this.resolveIndex4(str) / 2, amountF2, value, false);
   }

   

   private void resetState() {
      for (int idx = 0; idx < 32; idx++) {
         int value = (idx >> 3 & 1) * 85;
         int value2 = (idx >> 2 & 1) * 170 + value;
         int value3 = (idx >> 1 & 1) * 170 + value;
         int value4 = (idx >> 0 & 1) * 170 + value;
         if (idx == 6) {
            value2 += 85;
         }

         if (idx >= 16) {
            value2 /= 4;
            value3 /= 4;
            value4 /= 4;
         }

         this.intValueArray[idx] = (value2 & 0xFF) << 16 | (value3 & 0xFF) << 8 | value4 & 0xFF;
      }
   }

   @Override
   public float resolveAngle7(String str, float amountF, float amountF2, double amountD, int value, float amountF3, GuiFeaturesHelper guiFeaturesHelper) {
      
      
      float amountF4 = 0.0F;

      for (String str2 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (this.resolveList(str, amountD))) {
         guiFeaturesHelper.renderString(str2, amountF, amountF2 + amountF4, value);
         amountF4 += amountF3;
      }

      return 0.0F;
   }

   public float resolveAngle10(String str, double amountD, double amountD2, int value, boolean enabled) {
      
      
      
      amountD -= 1.0;
      if (str == null) {
         return 0.0F;
      }

      if (value == 553648127) {
         value = 16777215;
      }

      if ((value & -67108864) == 0) {
         value |= -16777216;
      }

      if (enabled) {
         value = (value & 16579836) >> 2 | value & 0xFF000000;
      }

      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      boolean enabled2 = false;
      boolean enabled3 = false;
      boolean enabled4 = false;
      boolean enabled5 = false;
      amountD *= 2.0;
      amountD2 = (amountD2 - (3.0)) * (2.0);
      GL11.glPushMatrix();
      GlStateManager.scale(0.5, 0.5, 0.5);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
      int count = str.length();
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
      GL11.glBindTexture(3553, this.dynamicTexture.getGlTextureId());

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value2 = 21;

            try {
               value2 = "0123456789abcdefklmnor".indexOf(str.charAt(idx + 1));
            } catch (Exception ex) {
               ex.printStackTrace();
            }

            if (value2 >= 16) {
               if (value2 != 16) {
                  if (value2 == 17) {
                     enabled2 = true;
                     if (enabled3) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture4.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray4;
                     }
                  } else if (value2 == 18) {
                     enabled4 = true;
                  } else if (value2 == 19) {
                     enabled5 = true;
                  } else if (value2 == 20) {
                     enabled3 = true;
                     if (enabled2) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture3.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray3;
                     }
                  } else if (value2 == 21) {
                     enabled2 = false;
                     enabled3 = false;
                     enabled5 = false;
                     enabled4 = false;
                     GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
                     GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
                     fontGlyphMetricsArray = this.fontGlyphMetricsArray;
                  }
               }
            } else {
               enabled2 = false;
               enabled3 = false;
               enabled5 = false;
               enabled4 = false;
               GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
               if (value2 < 0 || value2 > 15) {
                  value2 = 15;
               }

               if (enabled) {
                  value2 += 16;
               }

               int value3 = this.intValueArray[value2];
               GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF);
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            GL11.glBegin(4);
            this.renderFontGlyphMetricsArray(fontGlyphMetricsArray, charCode, (float)amountD, (float)amountD2);
            GL11.glEnd();
            if (enabled4) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  1.0F
               );
            }

            if (enabled5) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  1.0F
               );
            }

            amountD += fontGlyphMetricsArray[charCode].count3 - 8 + this.count;
         }
      }

      GL11.glHint(3155, 4352);
      GL11.glPopMatrix();
      EntityUtil.renderColor(Color.WHITE);
      return (float)amountD / 2.0F;
   }

   public float resolveAngle11(String str, double amountD, double amountD2, int value, boolean enabled) {
      
      
      
      amountD -= 1.0;
      if (str == null) {
         return 0.0F;
      }

      if (enabled) {
         value = (value & 16579836) >> 2 | value & 0xFF000000;
      }

      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      boolean enabled2 = false;
      boolean enabled3 = false;
      boolean enabled4 = false;
      boolean enabled5 = false;
      amountD *= 2.0;
      amountD2 = (amountD2 - (3.0)) * (2.0);
      GL11.glPushMatrix();
      GlStateManager.scale(0.5, 0.5, 0.5);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
      int count = str.length();
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
      GL11.glBindTexture(3553, this.dynamicTexture.getGlTextureId());

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value2 = 21;

            try {
               value2 = "0123456789abcdefklmnor".indexOf(str.charAt(idx + 1));
            } catch (Exception ex2) {
               ex2.printStackTrace();
            }

            if (value2 >= 16) {
               if (value2 != 16) {
                  if (value2 == 17) {
                     enabled2 = true;
                     if (enabled3) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture4.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray4;
                     }
                  } else if (value2 == 18) {
                     enabled4 = true;
                  } else if (value2 == 19) {
                     enabled5 = true;
                  } else if (value2 == 20) {
                     enabled3 = true;
                     if (enabled2) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture3.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray3;
                     }
                  } else if (value2 == 21) {
                     enabled2 = false;
                     enabled3 = false;
                     enabled5 = false;
                     enabled4 = false;
                     GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
                     GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
                     fontGlyphMetricsArray = this.fontGlyphMetricsArray;
                  }
               }
            } else {
               enabled2 = false;
               enabled3 = false;
               enabled5 = false;
               enabled4 = false;
               GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
               if (value2 < 0 || value2 > 15) {
                  value2 = 15;
               }

               if (enabled) {
                  value2 += 16;
               }

               int value3 = this.intValueArray[value2];
               GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF);
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            GL11.glBegin(4);
            this.renderFontGlyphMetricsArray(fontGlyphMetricsArray, charCode, (float)amountD, (float)amountD2);
            GL11.glEnd();
            if (enabled4) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  1.0F
               );
            }

            if (enabled5) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  1.0F
               );
            }

            amountD += fontGlyphMetricsArray[charCode].count3 - 9 + this.count;
         }
      }

      GL11.glHint(3155, 4352);
      GL11.glPopMatrix();
      EntityUtil.renderColor(Color.WHITE);
      return (float)amountD / 2.0F;
   }

   @Override
   public int resolveIndex4(String str) {
      if (str == null) {
         return 0;
      }

      int value = 0;
      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      boolean enabled = false;
      boolean enabled2 = false;
      int count = str.length();

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value2 = "0123456789abcdefklmnor".indexOf(charCode);
            if (value2 < 16) {
               enabled = false;
               enabled2 = false;
            } else if (value2 == 17) {
               enabled = true;
               fontGlyphMetricsArray = enabled2 ? this.fontGlyphMetricsArray2 : this.fontGlyphMetricsArray4;
            } else if (value2 == 20) {
               enabled2 = true;
               fontGlyphMetricsArray = enabled ? this.fontGlyphMetricsArray2 : this.fontGlyphMetricsArray3;
            } else if (value2 == 21) {
               enabled = false;
               enabled2 = false;
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            value += fontGlyphMetricsArray[charCode].count3 - 8 + this.count;
         }
      }

      return value / 2;
   }

   @Override
   public float resolveAngle2(String replace, float amountF, float amountF2, int value) {
      
      float amountF3 = amountF;
      int value2 = 50;
      if (replace.contains("\u00a77")) {
         value2 = replace.indexOf("\u00a77");
         replace = replace.replace("\u00a77", "");
      }

      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      ArrayList list = ZeroDayClient.computeObjectFromClass(ArrayList.class);
      char[] charValArr = replace.toCharArray();
      int length = charValArr.length;

      int value3;
      for (value3 = 0; value3 < length; value3++) {
         char charCode = charValArr[value3];
         String str = String.valueOf(charCode);
         this.resolveIndex9(
            (value3 >= value2 ? "\u00a77" : "") + str,
            (float)(amountF3 / (1.0)),
            (float)(amountF2 / (1.0)),
            value3 >= value2
               ? -1
               : (
                  list.candySetting.getMode().equals("Chill")
                     ? GuiModernRainbowUtil.resolveColor2((value + value3 * 3) * 40000000L, 1.0F).getRGB()
                     : (
                        list.candySetting.getMode().equals("Candy")
                           ? GuiModernRainbowUtil.resolveColor((value + value3 * 3) * 40000000L, 1.0F).getRGB()
                           : GuiModernRainbowUtil.resolveColor5((value + value3 * 3) * 50000000L, 1.0F).getRGB()
                     )
               )
         );
         amountF3 += (fontGlyphMetricsArray[charCode].count3 - 8 + this.count) / 2.0F;
      }

      return value3;
   }

   @Override
   public void renderFlag2(boolean enabled) {
      
      
      super.renderFlag2(enabled);
      this.renderOverlay();
   }

   public float resolveAngle12(String str, double amountD, double amountD2, int value, boolean enabled, float amountF) {
      
      
      
      amountD -= 1.0;
      if (str == null) {
         return 0.0F;
      }

      if (value == 553648127) {
         value = 16777215;
      }

      if ((value & -67108864) == 0) {
         value |= -16777216;
      }

      if (enabled) {
         value = (value & 16579836) >> 2 | value & 0xFF000000;
      }

      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      float amountF2 = (value >> 24 & 0xFF) / 255.0F;
      boolean enabled2 = false;
      boolean enabled3 = false;
      boolean enabled4 = false;
      boolean enabled5 = false;
      amountD *= 2.0;
      amountD2 = (amountD2 - (3.0)) * (2.0);
      GL11.glPushMatrix();
      GlStateManager.scale(0.5, 0.5, 0.5);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF2);
      int count = str.length();
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
      GL11.glBindTexture(3553, this.dynamicTexture.getGlTextureId());

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value2 = 21;

            try {
               value2 = "0123456789abcdefklmnor".indexOf(str.charAt(idx + 1));
            } catch (Exception ex3) {
               ex3.printStackTrace();
            }

            if (value2 >= 16) {
               if (value2 != 16) {
                  if (value2 == 17) {
                     enabled2 = true;
                     if (enabled3) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture4.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray4;
                     }
                  } else if (value2 == 18) {
                     enabled4 = true;
                  } else if (value2 == 19) {
                     enabled5 = true;
                  } else if (value2 == 20) {
                     enabled3 = true;
                     if (enabled2) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture3.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray3;
                     }
                  } else if (value2 == 21) {
                     enabled2 = false;
                     enabled3 = false;
                     enabled5 = false;
                     enabled4 = false;
                     GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF2);
                     GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
                     fontGlyphMetricsArray = this.fontGlyphMetricsArray;
                  }
               }
            } else {
               enabled2 = false;
               enabled3 = false;
               enabled5 = false;
               enabled4 = false;
               GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
               if (value2 < 0 || value2 > 15) {
                  value2 = 15;
               }

               if (enabled) {
                  value2 += 16;
               }

               int value3 = this.intValueArray[value2];
               GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF2);
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            GL11.glBegin(4);
            this.renderFontGlyphMetricsArray(fontGlyphMetricsArray, charCode, (float)amountD, (float)amountD2);
            GL11.glEnd();
            if (enabled4) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  1.0F
               );
            }

            if (enabled5) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  1.0F
               );
            }

            amountD += fontGlyphMetricsArray[charCode].count3 - amountF + this.count;
         }
      }

      GL11.glHint(3155, 4352);
      GL11.glPopMatrix();
      EntityUtil.renderColor(Color.WHITE);
      return (float)amountD / 2.0F;
   }

   @Override
   public float getStringWidth(String str) {
      if (str == null) {
         return 0.0F;
      }

      int value = 0;
      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      boolean enabled = false;
      boolean enabled2 = false;
      int count = str.length();

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value2 = "0123456789abcdefklmnor".indexOf(charCode);
            if (value2 < 16) {
               enabled = false;
               enabled2 = false;
            } else if (value2 == 17) {
               enabled = true;
               fontGlyphMetricsArray = enabled2 ? this.fontGlyphMetricsArray2 : this.fontGlyphMetricsArray4;
            } else if (value2 == 20) {
               enabled2 = true;
               fontGlyphMetricsArray = enabled ? this.fontGlyphMetricsArray2 : this.fontGlyphMetricsArray3;
            } else if (value2 == 21) {
               enabled = false;
               enabled2 = false;
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            value += fontGlyphMetricsArray[charCode].count3 - 9 + this.count;
         }
      }

      return value / 2.0F;
   }

   public float resolveAngle13(String str, double amountD, double amountD2, int value, boolean enabled) {
      
      
      
      amountD -= 1.0;
      if (str == null) {
         return 0.0F;
      }

      if (enabled) {
         value = (value & 16579836) >> 2 | value & 0xFF000000;
      }

      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      boolean enabled2 = false;
      boolean enabled3 = false;
      boolean enabled4 = false;
      boolean enabled5 = false;
      amountD *= 2.0;
      amountD2 = (amountD2 - (3.0)) * (2.0);
      GL11.glPushMatrix();
      GlStateManager.scale(0.5, 0.5, 0.5);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
      int count = str.length();
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
      GL11.glBindTexture(3553, this.dynamicTexture.getGlTextureId());
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value2 = 21;

            try {
               value2 = "0123456789abcdefklmnor".indexOf(str.charAt(idx + 1));
            } catch (Exception ex4) {
               ex4.printStackTrace();
            }

            if (value2 >= 16) {
               if (value2 != 16) {
                  if (value2 == 17) {
                     enabled2 = true;
                     if (enabled3) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture4.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray4;
                     }
                  } else if (value2 == 18) {
                     enabled4 = true;
                  } else if (value2 == 19) {
                     enabled5 = true;
                  } else if (value2 == 20) {
                     enabled3 = true;
                     if (enabled2) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture3.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray3;
                     }
                  } else if (value2 == 21) {
                     enabled2 = false;
                     enabled3 = false;
                     enabled5 = false;
                     enabled4 = false;
                     GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
                     GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
                     fontGlyphMetricsArray = this.fontGlyphMetricsArray;
                  }
               }
            } else {
               enabled2 = false;
               enabled3 = false;
               enabled5 = false;
               enabled4 = false;
               GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
               if (value2 < 0 || value2 > 15) {
                  value2 = 15;
               }

               if (enabled) {
                  value2 += 16;
               }

               int value3 = this.intValueArray[value2];
               GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF);
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            GL11.glBegin(4);
            this.renderFontGlyphMetricsArray2(fontGlyphMetricsArray, charCode, (float)amountD, (float)amountD2);
            GL11.glEnd();
            if (enabled4) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  1.0F
               );
            }

            if (enabled5) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  1.0F
               );
            }

            amountD += fontGlyphMetricsArray[charCode].count3 - 8 + this.count;
         }
      }

      GL11.glHint(3155, 4352);
      GL11.glPopMatrix();
      EntityUtil.renderColor(Color.WHITE);
      return (float)amountD / 2.0F;
   }

   public double resolveDistance2(String str, float amountF) {
      
      if (str == null) {
         return 0.0;
      }

      float amountF2 = 0.0F;
      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      boolean enabled = false;
      boolean enabled2 = false;
      int count = str.length();

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value = "0123456789abcdefklmnor".indexOf(charCode);
            if (value < 16) {
               enabled = false;
               enabled2 = false;
            } else if (value == 17) {
               enabled = true;
               fontGlyphMetricsArray = enabled2 ? this.fontGlyphMetricsArray2 : this.fontGlyphMetricsArray4;
            } else if (value == 20) {
               enabled2 = true;
               fontGlyphMetricsArray = enabled ? this.fontGlyphMetricsArray2 : this.fontGlyphMetricsArray3;
            } else if (value == 21) {
               enabled = false;
               enabled2 = false;
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            amountF2 += fontGlyphMetricsArray[charCode].count3 - amountF + this.count;
         }
      }

      return amountF2 / 2.0F;
   }

   @Override
   public int resolveIndex(String str, float amountF, float amountF2, int value) {
      
      return (int)this.resolveAngle13(str, amountF, amountF2, value, false);
   }

   private void renderDistance(double left, double top, double right, double bottom, float amountF) {
      GL11.glDisable(3553);
      GL11.glLineWidth(amountF);
      GL11.glBegin(1);
      GL11.glVertex2d(left, top);
      GL11.glVertex2d(right, bottom);
      GL11.glEnd();
      GL11.glEnable(3553);
   }

   public ZeroDayFontRenderer(Font font3, boolean enabled, boolean enabled2, boolean enabled3) {
      super(font3, enabled, enabled2, enabled3);
      
      
      
      this.fontGlyphMetricsArray4 = new FontGlyphMetrics[256];
      this.fontGlyphMetricsArray3 = new FontGlyphMetrics[256];
      this.fontGlyphMetricsArray2 = new FontGlyphMetrics[256];
      this.intValueArray = new int[32];
      this.abcdefklmnorText = "0123456789abcdefklmnor";
      this.resetState();
      this.renderOverlay();
   }

   private void renderOverlay() {
      
      
      this.dynamicTexture4 = this.resolveDynamicTexture(this.font.deriveFont(1), this.active2, this.active, this.fontGlyphMetricsArray4);
      this.dynamicTexture3 = this.resolveDynamicTexture(this.font.deriveFont(2), this.active2, this.active, this.fontGlyphMetricsArray3);
      this.dynamicTexture2 = this.resolveDynamicTexture(
         this.font.deriveFont(3), this.active2, this.active, this.fontGlyphMetricsArray2
      );
   }

   @Override
   public float resolveAngle(String str, double amountD, double amountD2, int value) {
      
      float amountF = this.resolveAngle16(str, amountD + (1.0), amountD2 + (3.5), -1, true, value);
      return (int)Math.max(amountF, this.resolveAngle16(str, amountD, amountD2 + (2.5), -1, false, value));
   }

   @Override
   public String trimStringToWidth(String str, int value) {
      
      return this.trimStringToWidth(str, value, false);
   }

   @Override
   public int resolveIndex2(String str, double amountD, float amountF, int value) {
      
      return (int)this.resolveAngle15(str, amountD, amountF, value, false);
   }

   


   

   @Override
   public int resolveIndex10(String str, float amountF, float amountF2, int value) {
      
      return (int)this.resolveAngle10(str, amountF, amountF2, value, false);
   }

   @Override
   public String transformString(String str, int value, boolean enabled) {
      
      StringBuilder builder = new StringBuilder();
      float amountF = 0.0F;
      int value2 = enabled ? str.length() - 1 : 0;
      int value3 = enabled ? -1 : 1;
      boolean enabled2 = false;
      boolean enabled3 = false;

      for (int idx = value2; idx >= 0 && idx < str.length() && amountF < value; idx += value3) {
         char charCode = str.charAt(idx);
         float amountF2 = this.resolveAngle9(charCode);
         if (enabled2) {
            enabled2 = false;
            if (charCode == 'l' || charCode == 'L') {
               enabled3 = true;
            } else if (charCode == 'r' || charCode == 'R') {
               enabled3 = false;
            }
         } else if (amountF2 < 0.0F) {
            enabled2 = true;
         } else {
            amountF += amountF2 / 1.1F;
            if (enabled3) {
               amountF++;
            }
         }

         if (amountF > value) {
            break;
         }

         if (enabled) {
            builder.insert(0, charCode);
         } else {
            builder.append(charCode);
         }
      }

      return builder.toString();
   }

   @Override
   public int resolveIndex3(String str, float amountF, float amountF2, int value, int value2) {
      
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.resolveAngle11(str, amountF - 0.5F, amountF2, value2, false);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.resolveAngle11(str, amountF + 0.5F, amountF2, value2, false);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.resolveAngle11(str, amountF, amountF2 + 0.5F, value2, false);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.resolveAngle11(str, amountF, amountF2 - 0.5F, value2, false);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      return (int)this.resolveAngle11(str, amountF, amountF2, value, false);
   }

   @Override
   public List resolveList2(String str, double amountD) {
      
      java.util.ArrayList list = new java.util.ArrayList();
      String str2 = "";
      char charCode = '\uffff';
      char[] charValArr2 = str.toCharArray();

      for (int idx = 0; idx < charValArr2.length; idx++) {
         char charCode2 = charValArr2[idx];
         if (charCode2 == 167 && idx < charValArr2.length - 1) {
            charCode = charValArr2[idx + 1];
         }

         if (this.resolveIndex4(String.valueOf(String.valueOf(String.valueOf(str2))) + charCode2) < amountD) {
            str2 = String.valueOf(String.valueOf(String.valueOf(str2))) + charCode2;
         } else {
            list.add(str2);
            str2 = "\u00a7" + charCode + charCode2;
         }
      }

      if (str2.length() > 0) {
         list.add(str2);
      }

      return list;
   }

   private float resolveAngle14(char charCode) {
      
      if (charCode == 167) {
         return -1.0F;
      } else if (charCode == ' ') {
         return 2.0F;
      } else {
         int value = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000"
            .indexOf(charCode);
         if (charCode > 0 && value != -1) {
            return this.fontGlyphMetricsArray[value].count3 / 2.0F - 4.0F;
         } else if (this.fontGlyphMetricsArray[charCode].count3 / 2.0F - 4.0F != 0.0F) {
            int value2 = (int)(this.fontGlyphMetricsArray[charCode].count3 / 2.0F - 4.0F) >>> 4;
            int value3 = (int)(this.fontGlyphMetricsArray[charCode].count3 / 2.0F - 4.0F) & 15;
            value2 &= 15;
            value3++;
            return (value3 - value2) / 2 + 1;
         } else {
            return 0.0F;
         }
      }
   }

   @Override
   public int getHeight() {
      return (this.FONT_HEIGHT - 8) / 2;
   }

   @Override
   public int resolveIndex8(String str, float amountF, float amountF2, int value) {
      
      return (int)this.resolveAngle11(str, amountF, amountF2, value, false);
   }

   @Override
   public void renderFlag(boolean enabled) {
      
      
      super.renderFlag(enabled);
      this.renderOverlay();
   }

   @Override
   public float resolveAngle4(String str, float amountF, float amountF2, int value) {
      
      
      float amountF3 = this.resolveAngle15(str, amountF + (1.0) - this.resolveIndex4(str) / 2, amountF2 + (3.5), value, true);
      return (int)Math.max(amountF3, this.resolveAngle15(str, amountF - this.resolveIndex4(str) / 2, amountF2 + (2.5), value, false));
   }

   public float resolveAngle15(String str, double amountD, double amountD2, int value, boolean enabled) {
      
      
      
      amountD -= 1.0;
      if (str == null) {
         return 0.0F;
      }

      if (enabled) {
         value = (value & 16579836) >> 2 | value & 0xFF000000;
      }

      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      boolean enabled2 = false;
      boolean enabled3 = false;
      boolean enabled4 = false;
      boolean enabled5 = false;
      amountD *= 2.0;
      amountD2 = (amountD2 - (3.0)) * (2.0);
      GL11.glPushMatrix();
      GlStateManager.scale(0.5, 0.5, 0.5);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
      int count = str.length();
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
      GL11.glBindTexture(3553, this.dynamicTexture.getGlTextureId());
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value2 = 21;

            try {
               value2 = "0123456789abcdefklmnor".indexOf(str.charAt(idx + 1));
            } catch (Exception ex5) {
               ex5.printStackTrace();
            }

            if (value2 >= 16) {
               if (value2 != 16) {
                  if (value2 == 17) {
                     enabled2 = true;
                     if (enabled3) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture4.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray4;
                     }
                  } else if (value2 == 18) {
                     enabled4 = true;
                  } else if (value2 == 19) {
                     enabled5 = true;
                  } else if (value2 == 20) {
                     enabled3 = true;
                     if (enabled2) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture3.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray3;
                     }
                  } else if (value2 == 21) {
                     enabled2 = false;
                     enabled3 = false;
                     enabled5 = false;
                     enabled4 = false;
                     GlStateManager.color((value >> 16 & 0xFF) / 255.0F, (value >> 8 & 0xFF) / 255.0F, (value & 0xFF) / 255.0F, amountF);
                     GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
                     fontGlyphMetricsArray = this.fontGlyphMetricsArray;
                  }
               }
            } else {
               enabled2 = false;
               enabled3 = false;
               enabled5 = false;
               enabled4 = false;
               GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
               if (value2 < 0 || value2 > 15) {
                  value2 = 15;
               }

               if (enabled) {
                  value2 += 16;
               }

               int value3 = this.intValueArray[value2];
               GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF);
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            GL11.glBegin(4);
            this.renderFontGlyphMetricsArray(fontGlyphMetricsArray, charCode, (float)amountD, (float)amountD2);
            GL11.glEnd();
            if (enabled4) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  1.0F
               );
            }

            if (enabled5) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  1.0F
               );
            }

            amountD += fontGlyphMetricsArray[charCode].count3 - 8.3F + this.count;
         }
      }

      GL11.glHint(3155, 4352);
      GL11.glPopMatrix();
      EntityUtil.renderColor(Color.WHITE);
      return (float)amountD / 2.0F;
   }

   public float resolveAngle16(String str, double amountD, double amountD2, int value, boolean enabled, int value2) {
      
      
      
      
      
      amountD -= 1.0;
      if (str == null) {
         return 0.0F;
      }

      if (value == 553648127) {
         value = 16777215;
      }

      if ((value & -67108864) == 0) {
         value |= -16777216;
      }

      if (enabled) {
         value = (value & 16579836) >> 2 | value & 0xFF000000;
      }

      FontGlyphMetrics[] fontGlyphMetricsArray = this.fontGlyphMetricsArray;
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      boolean enabled2 = false;
      boolean enabled3 = false;
      boolean enabled4 = false;
      boolean enabled5 = false;
      boolean enabled6 = false;
      amountD *= 2.0;
      amountD2 = (amountD2 - (3.0)) * (2.0);
      GL11.glPushMatrix();
      GlStateManager.scale(0.5, 0.5, 0.5);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(770, 771);
      int value3 = HudRenderer.resolveIndex4((intent.zeroday.module.Module)null, value2);
      if (enabled) {
         value3 = (value3 & 16579836) >> 2 | value3 & 0xFF000000;
      }

      GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF);
      value2 += 2;
      int count = str.length();
      GlStateManager.enableTexture2D();
      GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
      GL11.glBindTexture(3553, this.dynamicTexture.getGlTextureId());

      for (int idx = 0; idx < count; idx++) {
         char charCode = str.charAt(idx);
         if (charCode == 167 && idx < count) {
            int value4 = 21;

            try {
               value4 = "0123456789abcdefklmnor".indexOf(str.charAt(idx + 1));
            } catch (Exception ex6) {
               ex6.printStackTrace();
            }

            if (value4 >= 16) {
               if (value4 != 16) {
                  if (value4 == 17) {
                     enabled2 = true;
                     if (enabled3) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture4.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray4;
                     }
                  } else if (value4 == 18) {
                     enabled4 = true;
                  } else if (value4 == 19) {
                     enabled5 = true;
                  } else if (value4 == 20) {
                     enabled3 = true;
                     if (enabled2) {
                        GlStateManager.bindTexture(this.dynamicTexture2.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray2;
                     } else {
                        GlStateManager.bindTexture(this.dynamicTexture3.getGlTextureId());
                        fontGlyphMetricsArray = this.fontGlyphMetricsArray3;
                     }
                  } else if (value4 == 21) {
                     enabled2 = false;
                     enabled6 = false;
                     enabled3 = false;
                     enabled5 = false;
                     enabled4 = false;
                     GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF);
                     GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
                     fontGlyphMetricsArray = this.fontGlyphMetricsArray;
                     value2 += 2;
                  }
               }
            } else {
               enabled2 = false;
               enabled3 = false;
               enabled5 = false;
               enabled4 = false;
               GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
               if (value4 < 0 || value4 > 15) {
                  value4 = 15;
               }

               if (enabled) {
                  value4 += 16;
               }

               int value5 = this.intValueArray[value4];
               GlStateManager.color((value5 >> 16 & 0xFF) / 255.0F, (value5 >> 8 & 0xFF) / 255.0F, (value5 & 0xFF) / 255.0F, amountF);
               enabled6 = true;
            }

            idx++;
         } else if (charCode < fontGlyphMetricsArray.length && charCode >= 0) {
            GL11.glBegin(4);
            if (!enabled6) {
               value3 = HudRenderer.resolveIndex4((intent.zeroday.module.Module)null, value2);
               if (enabled) {
                  value3 = (value3 & 16579836) >> 2 | value3 & 0xFF000000;
               }

               GlStateManager.color((value3 >> 16 & 0xFF) / 255.0F, (value3 >> 8 & 0xFF) / 255.0F, (value3 & 0xFF) / 255.0F, amountF);
               GlStateManager.bindTexture(this.dynamicTexture.getGlTextureId());
               fontGlyphMetricsArray = this.fontGlyphMetricsArray;
            }

            value2 += 3;
            this.renderFontGlyphMetricsArray(fontGlyphMetricsArray, charCode, (float)amountD, (float)amountD2);
            GL11.glEnd();
            if (enabled4) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 / 2,
                  1.0F
               );
            }

            if (enabled5) {
               this.renderDistance(
                  amountD,
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  amountD + fontGlyphMetricsArray[charCode].count3 - (8.0),
                  amountD2 + fontGlyphMetricsArray[charCode].count4 - (2.0),
                  1.0F
               );
            }

            amountD += fontGlyphMetricsArray[charCode].count3 - 8 + this.count;
         }
      }

      GL11.glHint(3155, 4352);
      GL11.glPopMatrix();
      EntityUtil.renderColor(Color.WHITE);
      return (float)amountD / 2.0F;
   }

   @Override
   public int resolveIndex9(String str, float amountF, float amountF2, int value) {
      
      float amountF3 = this.resolveAngle10(str, amountF + (1.0), amountF2 + (3.5), value, true);
      return (int)Math.max(amountF3, this.resolveAngle10(str, amountF, amountF2 + (2.5), value, false));
   }

   @Override
   public List resolveList(String str, double amountD) {
      
      
      java.util.ArrayList list = new java.util.ArrayList();
      if (this.resolveIndex4(str) > amountD) {
         String[] textArr = str.split(" ");
         String str2 = "";
         char charCode = '\uffff';

         for (String str3 : textArr) {
            for (int idx = 0; idx < str3.toCharArray().length; idx++) {
               char charCode2 = str3.toCharArray()[idx];
               if (charCode2 == 167 && idx < str3.toCharArray().length - 1) {
                  charCode = str3.toCharArray()[idx + 1];
               }
            }

            if (this.resolveIndex4(str2 + str3 + " ") < amountD) {
               str2 = str2 + str3 + " ";
            } else {
               list.add(str2);
               str2 = "\u00a7" + charCode + str3 + " ";
            }
         }

         if (str2.length() > 0) {
            if (this.resolveIndex4(str2) < amountD) {
               list.add("\u00a7" + charCode + str2 + " ");
               str2 = "";
            } else {
               for (String str4 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (this.resolveList2(str2, amountD))) {
                  list.add(str4);
               }
            }
         }
      } else {
         list.add(str);
      }

      if (str.contains("\n") && list.size() == 1) {
         list = new java.util.ArrayList<>(Arrays.asList(str.split("\n")));
      }

      return list;
   }

   @Override
   public float resolveAngle3(String str, float amountF, float amountF2, double amountD, int value, float amountF3, int value2, GuiFeaturesHelper guiFeaturesHelper2) {
      
      
      float amountF4 = 0.0F;
      int value3 = 0;

      for (String str2 : (java.lang.Iterable<java.lang.String>) (java.lang.Iterable<?>) (this.resolveList(str, amountD))) {
         if (value3 >= value2) {
            return 0.0F;
         }

         guiFeaturesHelper2.renderString(str2, amountF, amountF2 + amountF4, value);
         amountF4 += amountF3;
         value3++;
      }

      return value3;
   }

   @Override
   public String trimStringToWidth(String str, int value, boolean enabled) {
      
      StringBuilder builder2 = new StringBuilder();
      float amountF = 0.0F;
      int value2 = enabled ? str.length() - 1 : 0;
      int value3 = enabled ? -1 : 1;
      boolean enabled2 = false;
      boolean enabled3 = false;

      for (int idx = value2; idx >= 0 && idx < str.length() && amountF < value; idx += value3) {
         char charCode = str.charAt(idx);
         float amountF2 = this.resolveAngle14(charCode);
         if (enabled2) {
            enabled2 = false;
            if (charCode == 'l' || charCode == 'L') {
               enabled3 = true;
            } else if (charCode == 'r' || charCode == 'R') {
               enabled3 = false;
            }
         } else if (amountF2 < 0.0F) {
            enabled2 = true;
         } else {
            amountF += amountF2;
            if (enabled3) {
               amountF++;
            }
         }

         if (amountF > value) {
            break;
         }

         if (enabled) {
            builder2.insert(0, charCode);
         } else {
            builder2.append(charCode);
         }
      }

      return builder2.toString();
   }

   @Override
   public String transformString2(String str, int value) {
      
      return this.transformString(str, value, false);
   }

   @Override
   public float resolveAngle5(String str, float amountF, float amountF2, int value) {
      
      
      return this.resolveAngle15(str, (double)amountF - (float)(this.resolveDistance2(str, 8.3F) / (2.0)), amountF2, value, false);
   }

   @Override
   public int resolveIndex6(String str, float amountF, float amountF2, int value) {
      
      float amountF3 = this.resolveAngle13(str, amountF + (1.0), amountF2 + (3.5), value, true);
      return (int)Math.max(amountF3, this.resolveAngle13(str, amountF, amountF2 + (2.5), value, false));
   }

   @Override
   public float resolveAngle6(String str, float amountF, float amountF2, int value) {
      
      
      float amountF3 = this.resolveAngle10(str, amountF + (1.0) - this.resolveIndex4(str) / 2, amountF2 + (3.5), value, true);
      return (int)Math.max(amountF3, this.resolveAngle10(str, amountF - this.resolveIndex4(str) / 2, amountF2 + (2.5), value, false));
   }
}
