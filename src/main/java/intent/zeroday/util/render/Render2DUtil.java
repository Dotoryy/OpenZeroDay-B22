package intent.zeroday.util.render;

import intent.zeroday.ui.screen.GuiRender2DUtilScreen;
import intent.zeroday.util.module.KillAuraChestESP;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public interface Render2DUtil {
   static int transformIndex(int posX, int posY, int posZ, float amountF) {
      float amountF2;
         int value = (amountF2 = amountF - 0.0F) == 0.0F ? 0 : (amountF2 < 0.0F ? -1 : 1);
         if (!((value) != 0)) {
            return posX;
         } else {
            float amountF3;
            int value2 = (amountF3 = amountF - 1.0F) == 0.0F ? 0 : (amountF3 < 0.0F ? -1 : 1);
            if (!((value2) != 0)) {
               return posZ;
            } else {
               double amountD;
               int value3 = (amountD = amountF - 0.5) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
               if (!((value3) != 0)) {
                  return posY;
               } else {
                  Color color2 = new Color(posX);
                  Color color3 = new Color(posY);
                  Color color4 = new Color(posZ);
                  if (amountF <= 0.5) {
                     float amountF4 = amountF * 2.0F;
                     return new Color(
                           (color2.getRed() + (color3.getRed() - color2.getRed()) * amountF4) / 255.0F,
                           (color2.getGreen() + (color3.getGreen() - color2.getGreen()) * amountF4) / 255.0F,
                           (color2.getBlue() + (color3.getBlue() - color2.getBlue()) * amountF4) / 255.0F
                        )
                        .getRGB();
                  } else {
                     float amountF5 = (amountF - 0.5F) * 2.0F;
                     return new Color(
                           (color3.getRed() + (color4.getRed() - color3.getRed()) * amountF5) / 255.0F,
                           (color3.getGreen() + (color4.getGreen() - color3.getGreen()) * amountF5) / 255.0F,
                           (color3.getBlue() + (color4.getBlue() - color3.getBlue()) * amountF5) / 255.0F
                        )
                        .getRGB();
                  }
               }
            }
         }
   }

   static void renderOverlay2() {
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
   }

   static void b_(float amountF, float amountF2, float amountF3) {
      GlStateManager.translate(amountF2, amountF3, 0.0F);
      GlStateManager.rotate(-amountF, 0.0F, 0.0F, 1.0F);
      GlStateManager.translate(-amountF2, -amountF3, 0.0F);
   }

   static void renderAngle2(float amountF, float amountF2, float amountF3, long timestampMs) {
      float amountF4 = amountF;
      float amountF5 = amountF2;
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/AltManager/status-sheet.png"));
      GlStateManager.pushMatrix();
      GlStateManager.translate(amountF4 + 5.0F, amountF5 + 5.0F, 0.0F);
      GlStateManager.rotate((float)(System.currentTimeMillis() / 2L % 360L), 0.0F, 0.0F, 1.0F);
      GlStateManager.translate(-(amountF4 + 5.0F), -(amountF5 + 5.0F), 0.0F);
      B_();
      GlStateManager.enableBlend();
      GlStateManager.color(1.0F, 1.0F, 1.0F, amountF3);
      Gui.processDouble10(amountF4, amountF5, 0.0, 0.0, 10.0, 10.0, 30.0, 10.0);
      renderOverlay2();
      GlStateManager.popMatrix();
   }

   static int transformIndex2(int value, int value2, float amountF) {
      if (amountF == 0.0F) {
         return value;
      }

      if (amountF == 1.0F) {
         return value2;
      }

      Color color5 = new Color(value);
      Color color6 = new Color(value2);
      return new Color(
            (color5.getRed() + (color6.getRed() - color5.getRed()) * amountF) / 255.0F,
            (color5.getGreen() + (color6.getGreen() - color5.getGreen()) * amountF) / 255.0F,
            (color5.getBlue() + (color6.getBlue() - color5.getBlue()) * amountF) / 255.0F
         )
         .getRGB();
   }

   static void a_(float amountF, float amountF2, float amountF3) {
      GlStateManager.translate(amountF2, amountF3, 0.0F);
      GlStateManager.rotate(amountF, 0.0F, 0.0F, 1.0F);
      GlStateManager.translate(-amountF2, -amountF3, 0.0F);
   }

   static void handleAngle2(float amountF, float amountF2, float amountF3, float amountF4, int value) {
      
      
      Gui.processDouble9(amountF, amountF2, amountF + amountF3, amountF2 + amountF4, value);
   }

   static void renderAngle3(float left, float top, float right, float bottom, float amountF, int value, int value2) {
      GL11.glPushAttrib(8192);
      KillAuraChestESP.renderIndex2(value2);
      GL11.glEnable(3042);
      GL11.glEnable(2848);
      GL11.glDisable(3553);
      GL11.glLineWidth(amountF);
      GL11.glLineStipple(value, (short)-26215);
      GL11.glEnable(2852);
      GL11.glBegin(1);
      GL11.glVertex3d(left, top, 0.0);
      GL11.glVertex3d(right, bottom, 0.0);
      GL11.glEnd();
      GL11.glDisable(2852);
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glPopAttrib();
   }

   static int transformIndex3(int value, float maxVal) {
      maxVal = Math.max(0.0F, Math.min(1.0F, maxVal));
      Color color7 = new Color(value);
      return new Color(color7.getRed(), color7.getGreen(), color7.getBlue(), (int)(maxVal * (value >> 24 & 0xFF))).getRGB();
   }

   static boolean canAcceptAngle2(float amountF, float amountF2, float amountF3, float amountF4) {
      return GuiRender2DUtilScreen.insideWindow >= amountF
         && GuiRender2DUtilScreen.offsetPx6 >= amountF2
         && GuiRender2DUtilScreen.insideWindow < amountF + amountF3
         && GuiRender2DUtilScreen.offsetPx6 < amountF2 + amountF4;
   }

   static void renderAngle4(float amountF, float amountF2, float amountF3) {
      GlStateManager.translate(amountF, amountF2, 0.0F);
      GlStateManager.scale(amountF3, amountF3, 1.0F);
      GlStateManager.translate(-amountF, -amountF2, 0.0F);
   }

   static boolean a_(float amountF, float amountF2, float amountF3, float amountF4, int value, int value2) {
      return value >= amountF && value2 >= amountF2 && value < amountF + amountF3 && value2 < amountF2 + amountF4;
   }

   static void B_() {
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static void renderAngle5(float left, float top, float right, float bottom, float amountF) {
      
      
      left = Math.round(left * 2.0F) / 2.0F;
      
      top = Math.round(top * 2.0F) / 2.0F;
      right = Math.round(right * 2.0F) / 2.0F;
      
      bottom = Math.round(bottom * 2.0F) / 2.0F;
      int value = 0;
      if ((value < 1)) {
         do {
            float amountF2 = Math.max(0.0F, 85.0F - right) / 2.0F;
            
            float amountF3 = Math.max(0.0F, 75.0F - right) / 2.0F;
            
            float amountF4 = 0.0F;
            float amountF5 = amountF4 + Math.max(0.0F, 61.0F - bottom) / 2.0F;
            float amountF6 = top - 10.5F + Math.min(60.0F, (bottom + 21.0F) / 2.0F);
            float amountF7 = top + bottom - 65.0F + 34.5F + amountF5 - amountF4;
            
            float amountF8 = Math.max(0.0F, Math.min(1.0F, bottom / 40.0F)) * amountF;
            renderString3(
               "clickgui/top-left.png",
               left - 22.5F,
               top - 10.5F,
               0.0F,
               0.0F,
               60.0F - Math.max(0.0F, 75.0F - right) / 2.0F,
               Math.min(60.0F, (bottom + 21.0F) / 2.0F),
               60.0F,
               60.0F,
               amountF,
               true
            );
            
            
            renderString3(
               "clickgui/top-right.png",
               left + right - 60.0F + 22.5F + amountF3,
               top - 10.5F,
               amountF3,
               0.0F,
               60.0F - amountF3,
               Math.min(60.0F, (bottom + 21.0F) / 2.0F),
               60.0F,
               60.0F,
               amountF,
               true
            );
            
            
            renderString3(
               "clickgui/bottom-left.png",
               left - 22.5F,
               top + bottom - 65.0F + 34.5F + amountF5 - amountF4,
               0.0F,
               amountF5,
               65.0F - Math.max(0.0F, 85.0F - right) / 2.0F,
               65.0F - amountF5,
               65.0F,
               65.0F,
               amountF8,
               true
            );
            
            
            renderString3(
               "clickgui/bottom-right.png",
               left + right - 65.0F + 22.5F + amountF2,
               top + bottom - 65.0F + 34.5F + amountF5 - amountF4,
               amountF2,
               amountF5,
               65.0F - amountF2,
               65.0F - amountF5,
               65.0F,
               65.0F,
               amountF8,
               true
            );
            
            
            renderString3("clickgui/top.png", left + 37.5F, top - 10.5F, 0.0F, 0.0F, right - 75.0F, 10.5F, 120.0F, 10.5F, amountF, true);
            
            
            renderString3("clickgui/bottom.png", left + 42.5F, top + bottom, 0.0F, 0.0F, right - 85.0F, 34.5F, 150.0F, 34.5F, amountF8, true);
            
            
            renderString3("clickgui/left.png", left - 22.5F, amountF6, 0.0F, 0.0F, 22.5F, amountF7 - amountF6, 22.5F, 65.0F, amountF, true);
            
            
            renderString3("clickgui/right.png", left + right, amountF6, 0.0F, 0.0F, 22.5F, amountF7 - amountF6, 22.5F, 65.0F, amountF, true);
         } while (++value < 1);
      }
   }

   static void renderString(
      String str, float left, float top, float right, float bottom, float amountF, float amountF2, float amountF3, float amountF4, boolean... booleanValArr
   ) {
      
      
      
      
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/" + str));
      GlStateManager.enableBlend();
      if (booleanValArr != null) {
         B_();
      }

      Gui.processDouble10(left, top, right, bottom, amountF, amountF2, amountF3, amountF4);
   }

   static int transformIndex4(int value, int value2, float amountF) {
      if (amountF == 0.0F) {
         return value;
      }

      if (amountF == 1.0F) {
         return value2;
      }

      Color color8 = new Color(value);
      Color color9 = new Color(value2);
      float[] floatValArr = new float[3];
      Color.RGBtoHSB(color8.getRed(), color8.getGreen(), color8.getBlue(), floatValArr);
      float[] floatValArr2 = new float[3];
      Color.RGBtoHSB(color9.getRed(), color9.getGreen(), color9.getBlue(), floatValArr2);
      return Color.HSBtoRGB(floatValArr[0] + (floatValArr2[0] - floatValArr[0]) * amountF, floatValArr[1] + (floatValArr2[1] - floatValArr[1]) * amountF, floatValArr[2] + (floatValArr2[2] - floatValArr[2]) * amountF);
   }

   static void renderString2(String str, float left, float top, float right, float bottom, float amountF, boolean... booleanValArr2) {
      
      
      renderString3(str, left, top, 0.0F, 0.0F, right, bottom, right, bottom, amountF, booleanValArr2);
   }

   static void renderString3(
      String str, float left, float top, float right, float bottom, float amountF, float amountF2, float amountF3, float amountF4, float amountF5, boolean... booleanValArr3
   ) {
      
      
      
      
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation("ZeroDay/" + str));
      GlStateManager.color(1.0F, 1.0F, 1.0F, amountF5);
      GlStateManager.enableBlend();
      if (booleanValArr3 != null) {
         B_();
      }

      Gui.processDouble10(left, top, right, bottom, amountF, amountF2, amountF3, amountF4);
   }

   static void renderAngle6(float amountF, float amountF2, float amountF3) {
      GlStateManager.translate(amountF, amountF2, 0.0F);
      GlStateManager.scale(1.0F / amountF3, 1.0F / amountF3, 1.0F);
      GlStateManager.translate(-amountF, -amountF2, 0.0F);
   }
}
