package intent.zeroday.ui.component;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.opengl.Texture;

public final class GuiCustomTextureUtil {
   public static final float[] resolveAngleArray(Texture texture, int value, int value2) {
      if (texture == null) {
         return null;
      }

      float amountF = (float)texture.getImageWidth() / texture.getImageHeight();
      float minVal = Math.min(value, texture.getImageWidth() / 2.0F);
      float amountF2 = minVal / amountF;
      amountF2 = Math.min(value2, amountF2);
      minVal = amountF2 * amountF;
      return new float[]{minVal, amountF2};
   }

   public static final void renderAngle(float left, float top, float right, float bottom, GuiCustomFinishedHelper guiCustomFinishedHelper, int posX, int posY, int posZ) {
      
      
      if (guiCustomFinishedHelper != null) {
         Texture texture2 = guiCustomFinishedHelper.getTexture();
         if (texture2 != null) {
            float amountF = (posX >> 24 & 0xFF) / 255.0F;
            float amountF2 = (posX >> 16 & 0xFF) / 255.0F;
            float amountF3 = (posX >> 8 & 0xFF) / 255.0F;
            float amountF4 = (posX & 0xFF) / 255.0F;
            GlStateManager.color(amountF2, amountF3, amountF4, amountF);
            texture2.bind();
            float amountF5 = guiCustomFinishedHelper.hasByteValArray ? (float)texture2.getImageHeight() / guiCustomFinishedHelper.offsetPx : texture2.getImageHeight();
            float amountF6 = (float)(
               guiCustomFinishedHelper.hasByteValArray && guiCustomFinishedHelper.offsetPx > 0 && guiCustomFinishedHelper.offsetPx4 > 0
                  ? guiCustomFinishedHelper.offsetPx8 * (System.currentTimeMillis() / guiCustomFinishedHelper.offsetPx4 % guiCustomFinishedHelper.offsetPx)
                  : 0L
            );
            float amountF7 = guiCustomFinishedHelper.hasByteValArray && guiCustomFinishedHelper.offsetPx > 0 && guiCustomFinishedHelper.offsetPx4 > 0
               ? (amountF6 - amountF6 / texture2.getTextureHeight()) / texture2.getTextureHeight()
               : 0.0F;
            float amountF8 = texture2.getImageWidth() / amountF5;
            right = Math.min(posY, texture2.getImageWidth() / 2.0F);
            bottom = right / amountF8;
            bottom = Math.min(posZ, bottom);
            right = bottom * amountF8;
            float amountF9 = right / texture2.getTextureWidth() / (right / texture2.getImageWidth());
            float amountF10 = bottom / texture2.getTextureHeight() / (bottom / amountF5);
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
            GL11.glBegin(7);
            GL11.glTexCoord2f(0.0F, 0.0F + amountF7);
            GL11.glVertex2f(left, top);
            GL11.glTexCoord2f(0.0F, amountF10 + amountF7);
            GL11.glVertex2f(left, top + bottom);
            GL11.glTexCoord2f(amountF9, amountF10 + amountF7);
            GL11.glVertex2f(left + right, top + bottom);
            GL11.glTexCoord2f(amountF9, 0.0F + amountF7);
            GL11.glVertex2f(left + right, top);
            GL11.glEnd();
         }
      }
   }

   public static final void renderAngle2(float left, float top, float right, float bottom, ThreadDownloadImageData threadDownloadImageData, int posX, int posY, int posZ) {
      
      
      if (threadDownloadImageData.bufferedImage != null) {
         float amountF = (posX >> 24 & 0xFF) / 255.0F;
         float amountF2 = (posX >> 16 & 0xFF) / 255.0F;
         float amountF3 = (posX >> 8 & 0xFF) / 255.0F;
         float amountF4 = (posX & 0xFF) / 255.0F;
         GlStateManager.color(amountF2, amountF3, amountF4, amountF);
         GlStateManager.bindTexture(threadDownloadImageData.getGlTextureId());
         float amountF5 = (float)threadDownloadImageData.bufferedImage.getWidth() / threadDownloadImageData.bufferedImage.getHeight();
         right = Math.min(posY, threadDownloadImageData.bufferedImage.getWidth() / 2.0F);
         bottom = right / amountF5;
         bottom = Math.min(posZ, bottom);
         right = bottom * amountF5;
         float amountF6 = right / threadDownloadImageData.bufferedImage.getTileWidth() / (right / threadDownloadImageData.bufferedImage.getWidth());
         float amountF7 = bottom / threadDownloadImageData.bufferedImage.getTileHeight() / (bottom / threadDownloadImageData.bufferedImage.getHeight());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex2f(left, top);
         GL11.glTexCoord2f(0.0F, amountF7);
         GL11.glVertex2f(left, top + bottom);
         GL11.glTexCoord2f(amountF6, amountF7);
         GL11.glVertex2f(left + right, top + bottom);
         GL11.glTexCoord2f(amountF6, 0.0F);
         GL11.glVertex2f(left + right, top);
         GL11.glEnd();
      }
   }

   public static final float[] resolveAngleArray2(Texture texture3) {
      if (texture3 == null) {
         return null;
      }

      float amountF = (float)texture3.getImageWidth() / texture3.getImageHeight();
      float minVal = Math.min(100.0F, texture3.getImageWidth() / 2.0F);
      float amountF2 = minVal / amountF;
      amountF2 = Math.min(100.0F, amountF2);
      minVal = amountF2 * amountF;
      return new float[]{minVal, amountF2};
   }

   public static final void renderAngle3(float left, float top, float right, float bottom, Texture texture4, int value) {
      if (texture4 != null) {
         float amountF = (value >> 24 & 0xFF) / 255.0F;
         float amountF2 = (value >> 16 & 0xFF) / 255.0F;
         float amountF3 = (value >> 8 & 0xFF) / 255.0F;
         float amountF4 = (value & 0xFF) / 255.0F;
         GlStateManager.color(amountF2, amountF3, amountF4, amountF);
         texture4.bind();
         float amountF5 = (float)texture4.getImageWidth() / texture4.getImageHeight();
         right = Math.min(100.0F, texture4.getImageWidth() / 2.0F);
         bottom = right / amountF5;
         bottom = Math.min(100.0F, bottom);
         right = bottom * amountF5;
         float amountF6 = right / texture4.getTextureWidth() / (right / texture4.getImageWidth());
         float amountF7 = bottom / texture4.getTextureHeight() / (bottom / texture4.getImageHeight());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex2f(left, top);
         GL11.glTexCoord2f(0.0F, amountF7);
         GL11.glVertex2f(left, top + bottom);
         GL11.glTexCoord2f(amountF6, amountF7);
         GL11.glVertex2f(left + right, top + bottom);
         GL11.glTexCoord2f(amountF6, 0.0F);
         GL11.glVertex2f(left + right, top);
         GL11.glEnd();
      }
   }

   public static final float[] resolveAngleArray3(GuiCustomFinishedHelper guiCustomFinishedHelper2, int value, int value2) {
      
      
      if (guiCustomFinishedHelper2 == null) {
         return null;
      }

      Texture texture5 = guiCustomFinishedHelper2.getTexture();
      if (texture5 == null) {
         return null;
      }

      float amountF = guiCustomFinishedHelper2.hasByteValArray ? (float)texture5.getImageHeight() / guiCustomFinishedHelper2.offsetPx : texture5.getImageHeight();
      float amountF2 = texture5.getImageWidth() / amountF;
      float minVal = Math.min(value, texture5.getImageWidth() / 2.0F);
      float amountF3 = minVal / amountF2;
      amountF3 = Math.min(value2, amountF3);
      minVal = amountF3 * amountF2;
      return new float[]{minVal, amountF3};
   }

   public static final float[] resolveAngleArray4(GuiCustomFinishedHelper guiCustomFinishedHelper3, float amountF, float amountF2) {
      if (guiCustomFinishedHelper3 == null) {
         return null;
      }

      float amountF3 = guiCustomFinishedHelper3.hasByteValArray ? guiCustomFinishedHelper3.offsetPx8 : guiCustomFinishedHelper3.height;
      float amountF4 = guiCustomFinishedHelper3.hasByteValArray ? guiCustomFinishedHelper3.offsetPx3 : guiCustomFinishedHelper3.width;
      float amountF5 = amountF4 / amountF3;
      float minVal = Math.min(amountF, amountF4 / 2.0F);
      float amountF6 = minVal / amountF5;
      amountF6 = Math.min(amountF2, amountF6);
      minVal = amountF6 * amountF5;
      return new float[]{minVal, amountF6};
   }

   public static final void renderAngle4(float left, float top, float right, float bottom, Texture texture6, int value) {
      if (texture6 != null) {
         float amountF = (value >> 24 & 0xFF) / 255.0F;
         float amountF2 = (value >> 16 & 0xFF) / 255.0F;
         float amountF3 = (value >> 8 & 0xFF) / 255.0F;
         float amountF4 = (value & 0xFF) / 255.0F;
         GlStateManager.color(amountF2, amountF3, amountF4, amountF);
         texture6.bind();
         float amountF5 = bottom;
         float amountF6 = (float)texture6.getImageWidth() / texture6.getImageHeight();
         right = Math.min(right, texture6.getImageWidth() / 2.0F);
         bottom = right / amountF6;
         bottom = Math.min(bottom, bottom);
         right = bottom * amountF6;
         top -= (bottom - amountF5) / 2.0F;
         float amountF7 = right / texture6.getTextureWidth() / (right / texture6.getImageWidth());
         float amountF8 = bottom / texture6.getTextureHeight() / (bottom / texture6.getImageHeight());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex2f(left, top);
         GL11.glTexCoord2f(0.0F, amountF8);
         GL11.glVertex2f(left, top + bottom);
         GL11.glTexCoord2f(amountF7, amountF8);
         GL11.glVertex2f(left + right, top + bottom);
         GL11.glTexCoord2f(amountF7, 0.0F);
         GL11.glVertex2f(left + right, top);
         GL11.glEnd();
      }
   }

   public static final void renderAngle5(float left, float top, float right, float bottom, Texture texture7, int posX, int posY, int posZ) {
      if (texture7 != null) {
         float amountF = (posX >> 24 & 0xFF) / 255.0F;
         float amountF2 = (posX >> 16 & 0xFF) / 255.0F;
         float amountF3 = (posX >> 8 & 0xFF) / 255.0F;
         float amountF4 = (posX & 0xFF) / 255.0F;
         GlStateManager.color(amountF2, amountF3, amountF4, amountF);
         texture7.bind();
         float amountF5 = (float)texture7.getImageWidth() / texture7.getImageHeight();
         right = Math.min(posY, texture7.getImageWidth() / 2.0F);
         bottom = right / amountF5;
         bottom = Math.min(posZ, bottom);
         right = bottom * amountF5;
         float amountF6 = right / texture7.getTextureWidth() / (right / texture7.getImageWidth());
         float amountF7 = bottom / texture7.getTextureHeight() / (bottom / texture7.getImageHeight());
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex2f(left, top);
         GL11.glTexCoord2f(0.0F, amountF7);
         GL11.glVertex2f(left, top + bottom);
         GL11.glTexCoord2f(amountF6, amountF7);
         GL11.glVertex2f(left + right, top + bottom);
         GL11.glTexCoord2f(amountF6, 0.0F);
         GL11.glVertex2f(left + right, top);
         GL11.glEnd();
      }
   }

   public static final void renderAngle6(float left, float top, float right, float bottom, GuiCustomFinishedHelper guiCustomFinishedHelper4, int value, float amountF, float amountF2) {
      float amountF3;
      float amountF4;
      float amountF5;
      float amountF6;
      if (guiCustomFinishedHelper4 != null) {
         boolean enabled;
         label90: {
            float amountF7 = (value >> 24 & 0xFF) / 255.0F;
            float amountF8 = (value >> 16 & 0xFF) / 255.0F;
            float amountF9 = (value >> 8 & 0xFF) / 255.0F;
            float amountF10 = (value & 0xFF) / 255.0F;
            GlStateManager.color(amountF8, amountF9, amountF10, amountF7);
            boolean hasByteValArray = guiCustomFinishedHelper4.hasByteValArray;
            if (hasByteValArray) {
               int offsetPx4 = guiCustomFinishedHelper4.offsetPx4;
               if (offsetPx4 > 0) {
                  enabled = true;
                  break label90;
               }
            }

            enabled = false;
         }

         boolean enabled2;
         float amountF11;
         float amountF12;
         int value2;
         label84: {
            enabled2 = enabled;
            boolean enabled3 = enabled2;
            amountF11 = enabled3 ? guiCustomFinishedHelper4.offsetPx8 : guiCustomFinishedHelper4.height;
            boolean enabled4 = enabled2;
            amountF12 = enabled4 ? guiCustomFinishedHelper4.offsetPx3 : guiCustomFinishedHelper4.width;
            boolean enabled5 = enabled2;
            value2 = enabled5 ? (int)(System.currentTimeMillis() / guiCustomFinishedHelper4.offsetPx4 % guiCustomFinishedHelper4.offsetPx) : 0;
            boolean enabled6 = enabled2;
            if (enabled6) {
               int offsetPx = guiCustomFinishedHelper4.offsetPx;
               if (offsetPx > 0) {
                  int offsetPx2 = guiCustomFinishedHelper4.offsetPx4;
                  if (offsetPx2 > 0) {
                     amountF3 = guiCustomFinishedHelper4.intValueArray2[value2] + (float)guiCustomFinishedHelper4.intValueArray2[value2] / guiCustomFinishedHelper4.height;
                     break label84;
                  }
               }
            }

            amountF3 = 0.0F;
         }

         label78: {
            float amountF13 = amountF3;
            boolean enabled7 = enabled2;
            if (enabled7) {
               int offsetPx3 = guiCustomFinishedHelper4.offsetPx;
               if (offsetPx3 > 0 && guiCustomFinishedHelper4.offsetPx4 > 0) {
                  amountF4 = (amountF13 - amountF13 / guiCustomFinishedHelper4.height) / guiCustomFinishedHelper4.height;
                  break label78;
               }
            }

            amountF4 = 0.0F;
         }

         float amountF14;
         label72: {
            amountF14 = amountF4;
            boolean enabled8 = enabled2;
            if (enabled8) {
               int offsetPx5 = guiCustomFinishedHelper4.offsetPx;
               if (offsetPx5 > 0) {
                  int offsetPx6 = guiCustomFinishedHelper4.offsetPx4;
                  if (offsetPx6 > 0) {
                     amountF5 = guiCustomFinishedHelper4.intValueArray[value2] + (float)guiCustomFinishedHelper4.intValueArray[value2] / guiCustomFinishedHelper4.width;
                     break label72;
                  }
               }
            }

            amountF5 = 0.0F;
         }

         label66: {
            float amountF15 = amountF5;
            boolean enabled9 = enabled2;
            if (enabled9) {
               int offsetPx7 = guiCustomFinishedHelper4.offsetPx;
               if (offsetPx7 > 0 && guiCustomFinishedHelper4.offsetPx4 > 0) {
                  amountF6 = (amountF15 - amountF15 / guiCustomFinishedHelper4.width) / guiCustomFinishedHelper4.width;
                  break label66;
               }
            }

            amountF6 = 0.0F;
         }

         float amountF16 = amountF6;
         float amountF17 = amountF12 / amountF11;
         right = Math.min(amountF, amountF12 / 2.0F);
         bottom = right / amountF17;
         bottom = Math.min(amountF2, bottom);
         right = bottom * amountF17;
         float amountF18 = right / guiCustomFinishedHelper4.width / (right / amountF12);
         float amountF19 = bottom / guiCustomFinishedHelper4.height / (bottom / amountF11);
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F + amountF16, 0.0F + amountF14);
         GL11.glVertex2f(left, top);
         GL11.glTexCoord2f(0.0F + amountF16, amountF19 + amountF14);
         GL11.glVertex2f(left, top + bottom);
         GL11.glTexCoord2f(amountF18 + amountF16, amountF19 + amountF14);
         GL11.glVertex2f(left + right, top + bottom);
         GL11.glTexCoord2f(amountF18 + amountF16, 0.0F + amountF14);
         GL11.glVertex2f(left + right, top);
         GL11.glEnd();
      }
   }

   public static final void handleAngle(float amountF, float amountF2, float amountF3, float amountF4, Texture texture8) {
      renderAngle4(amountF, amountF2, amountF3, amountF4, texture8, -1);
   }

   public static final void renderAngle7(float left, float top, float right, float bottom, float amountF, float amountF2, float amountF3, float amountF4, Texture texture9, int value) {
      if (texture9 != null) {
         amountF3 += 0.5F * (right / amountF);
         amountF4 += 0.5F * (bottom / amountF2);
         texture9.bind();
         float amountF5 = amountF3 / texture9.getTextureWidth() / (amountF / texture9.getImageWidth());
         float amountF6 = amountF4 / texture9.getTextureHeight() / (amountF2 / texture9.getImageHeight());
         GL11.glTexParameteri(3553, 10241, 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
         float amountF7 = (right - 1.0F * (right / amountF)) / texture9.getTextureWidth() * 2.0F;
         float amountF8 = (bottom - 1.0F * (bottom / amountF2)) / texture9.getTextureHeight() * 2.0F;
         GL11.glBegin(7);
         GL11.glTexCoord2f(amountF7, amountF8);
         GL11.glVertex2f(left, top);
         GL11.glTexCoord2f(amountF7, amountF6 + amountF8);
         GL11.glVertex2f(left, top + amountF4);
         GL11.glTexCoord2f(amountF5 + amountF7, amountF6 + amountF8);
         GL11.glVertex2f(left + amountF3, top + amountF4);
         GL11.glTexCoord2f(amountF5 + amountF7, amountF8);
         GL11.glVertex2f(left + amountF3, top);
         GL11.glEnd();
      }
   }
}
