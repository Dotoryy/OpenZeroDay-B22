package intent.zeroday.util;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public final class EntityUtil {
   public static final void handleIndex(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      handleIndex3(srcX + 1, srcY + 1, srcZ, destX, destZ);
      handleIndex5(srcX, srcY, destX, destY);
      handleIndex5(srcZ, srcY, destX, destY);
      handleIndex4(srcX + 1, srcY, srcZ, destY);
      handleIndex4(srcX, destX, srcZ + 1, destY);
   }

   public static final void renderIndex(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      srcX *= 2;
      srcY *= 2;
      srcZ *= 2;
      destX *= 2;
      GL11.glScaled(0.5, 0.5, 0.5);
      handleIndex3(srcX + 1, srcY + 1, srcZ, destX, destZ);
      handleIndex5(srcX, srcY + 1, destX, destY);
      handleIndex5(srcZ, srcY + 1, destX, destY);
      handleIndex4(srcX + 1, srcY, srcZ, destY);
      handleIndex4(srcX + 1, destX, srcZ, destY);
      GL11.glScaled(2.0, 2.0, 2.0);
   }

   public static final void renderAngle(float amountF, float amountF2, float amountF3, int value, int value2) {
      amountF *= 2.0F;
      amountF2 *= 2.0F;
      float amountF4 = (value2 >> 24 & 0xFF) / 255.0F;
      float amountF5 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF6 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF7 = (value2 & 0xFF) / 255.0F;
      float amountF8 = (float)((6.2831852) / value);
      float cosVal = (float)Math.cos(amountF8);
      float sinVal = (float)Math.sin(amountF8);
      float amountF9;
      float amountF10 = amountF9 = amountF3 * 2.0F;
      float amountF11 = 0.0F;
      renderOverlay2();
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      GL11.glColor4f(amountF5, amountF6, amountF7, amountF4);
      GL11.glBegin(2);

      for (int idx = 0; idx < value; idx++) {
         GL11.glVertex2f(amountF10 + amountF, amountF11 + amountF2);
         float amountF12 = amountF10;
         amountF10 = cosVal * amountF10 - sinVal * amountF11;
         amountF11 = sinVal * amountF12 + cosVal * amountF11;
      }

      GL11.glEnd();
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      renderOverlay();
   }

   public static final void renderIndex2(int value, int value2, float amountF, int value3) {
      float amountF2 = (value3 >> 24 & 0xFF) / 255.0F;
      float amountF3 = (value3 >> 16 & 0xFF) / 255.0F;
      float amountF4 = (value3 >> 8 & 0xFF) / 255.0F;
      float amountF5 = (value3 & 0xFF) / 255.0F;
      GL11.glColor4f(amountF3, amountF4, amountF5, amountF2);
      GL11.glBegin(9);

      for (int idx = 0; idx <= 360; idx++) {
         GL11.glVertex2d(value + Math.sin(idx * (3.141526) / (180.0)) * amountF, value2 + Math.cos(idx * (3.141526) / (180.0)) * amountF);
      }

      GL11.glEnd();
   }

   public static final void renderOverlay() {
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glEnable(2929);
      GL11.glDisable(2848);
      GL11.glHint(3154, 4352);
      GL11.glHint(3155, 4352);
   }

   public static final void handleAngle(float amountF, float amountF2, float amountF3, int value) {
      if (amountF3 < amountF2) {
         float amountF4 = amountF2;
         amountF2 = amountF3;
         amountF3 = amountF4;
      }

      renderAngle6(amountF, amountF2 + 1.0F, amountF + 1.0F, amountF3, value);
   }

   public static final void renderIndex3(int left, int top, int right, int bottom, int value, int value2, int value3) {
      GL11.glScaled(0.5, 0.5, 0.5);
      left *= 2;
      top *= 2;
      right *= 2;
      bottom *= 2;
      float amountF = (value2 >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value2 & 0xFF) / 255.0F;
      float amountF5 = (value3 >> 24 & 0xFF) / 255.0F;
      float amountF6 = (value3 >> 16 & 0xFF) / 255.0F;
      float amountF7 = (value3 >> 8 & 0xFF) / 255.0F;
      float amountF8 = (value3 & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glShadeModel(7425);
      GL11.glPushMatrix();
      GL11.glBegin(7);
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
      GL11.glVertex2d(right, top + 1);
      GL11.glVertex2d(left + 1, top + 1);
      GL11.glColor4f(amountF6, amountF7, amountF8, amountF5);
      GL11.glVertex2d(left + 1, bottom);
      GL11.glVertex2d(right, bottom);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
      handleAngle((float)left, (float)top, (float)(bottom - 1), value);
      handleAngle((float)(right - 1), (float)top, (float)(bottom - 1), value);
      handleAngle2((float) (left), (float) (right - 1), (float) (top), value);
      handleAngle2((float) (left), (float) (right - 1), (float) (bottom - 1), value);
      GL11.glScaled(2.0, 2.0, 2.0);
   }

   public static final void renderIndex4(int value, int value2, double amountD, int value3) {
      amountD *= 2.0;
      value *= 2;
      value2 *= 2;
      float amountF = (value3 >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value3 >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value3 >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value3 & 0xFF) / 255.0F;
      renderOverlay2();
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
      GL11.glBegin(6);

      for (int idx = 0; idx <= 360; idx++) {
         double amountD2 = Math.sin(idx * (3.141592653589793) / (180.0)) * amountD;
         double amountD3 = Math.cos(idx * (3.141592653589793) / (180.0)) * amountD;
         GL11.glVertex2d(value + amountD2, value2 + amountD3);
      }

      GL11.glEnd();
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      renderOverlay();
   }

   public static final void renderIndex5(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      GL11.glScaled(0.5, 0.5, 0.5);
      srcX *= 2;
      srcY *= 2;
      srcZ *= 2;
      destX *= 2;
      handleIndex3(srcX + 1, srcY + 1, srcZ, destX, destZ);
      handleIndex5(srcX, srcY, destX, destY);
      handleIndex5(srcZ, srcY, destX, destY);
      handleIndex4(srcX + 1, srcY, srcZ, destY);
      handleIndex4(srcX, destX, srcZ + 1, destY);
      GL11.glScaled(2.0, 2.0, 2.0);
   }

   public static final double resolveDistance(int value) {
      return (value >> 16 & 0xFF) / 255.0F;
   }

   public static final void renderAngle2(float amountF, int posX, int posY, int posZ) {
      float amountF2 = 0.003921569F * posX;
      float amountF3 = 0.003921569F * posY;
      float amountF4 = 0.003921569F * posZ;
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
   }

   public static final void handleIndex2(int posX, int posY, int posZ) {
      
      
      handleIndex3(posX, posY, posX + 1, posY + 1, posZ);
   }

   public static final void renderIndex6(int value, int value2, float amountF, double amountD, float amountF2, float amountF3, int value3) {
      float amountF4 = (value3 >> 24 & 0xFF) / 255.0F;
      float amountF5 = (value3 >> 16 & 0xFF) / 255.0F;
      float amountF6 = (value3 >> 8 & 0xFF) / 255.0F;
      float amountF7 = (value3 & 0xFF) / 255.0F;
      GL11.glPushMatrix();
      GL11.glTranslated(value, value2, 0.0);
      GL11.glColor4f(amountF5, amountF6, amountF7, amountF4);
      GL11.glLineWidth(amountF);
      if (amountD > 0.0) {
         GL11.glBegin(3);

         for (int idx = 0; idx < amountD; idx++) {
            float amountF8 = (float)(idx * (amountD * (3.141592653589793) / amountF2));
            float amountF9 = (float)(Math.cos(amountF8) * amountF3);
            float amountF10 = (float)(Math.sin(amountF8) * amountF3);
            GL11.glVertex2f(amountF9, amountF10);
         }

         GL11.glEnd();
      }

      if (amountD < 0.0) {
         GL11.glBegin(3);

         for (int idx2 = 0; idx2 > amountD; idx2--) {
            float amountF11 = (float)(idx2 * (amountD * (3.141592653589793) / amountF2));
            float amountF12 = (float)(Math.cos(amountF11) * -amountF3);
            float amountF13 = (float)(Math.sin(amountF11) * -amountF3);
            GL11.glVertex2f(amountF12, amountF13);
         }

         GL11.glEnd();
      }

      renderOverlay();
      GL11.glDisable(3479);
      GL11.glPopMatrix();
   }

   public static final void handleIndex3(int value, int value2, int value3, int value4, int value5) {
      
      
      GuiScreen.processInt14(value, value2, value3, value4, value5);
   }

   public static final void renderIndex7(int posX, int posY, int posZ, Color color) {
      Minecraft.getMinecraft().getRenderManager();
      posX = (int)(posX + (0.5 - RenderManager.renderPosX));
      Minecraft.getMinecraft().getRenderManager();
      posY = (int)(posY + (0.5 - RenderManager.renderPosY));
      Minecraft.getMinecraft().getRenderManager();
      posZ = (int)(posZ + (0.5 - RenderManager.renderPosZ));
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      renderColor(color);
      GL11.glBegin(1);
      Minecraft.getMinecraft();
      Minecraft.getMinecraft();
      GL11.glVertex3d(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0);
      GL11.glVertex3d(posX, posY, posZ);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
   }

   public static final double resolveDistance2(int value) {
      return (value & 0xFF) / 255.0F;
   }

   public static final void renderIndex8(int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
   }

   public static final void renderAngle3(float left, float top, float right, float bottom, float amountF, int posX, int posY, int posZ) {
      renderOverlay2();
      renderDistance3((double)left, (double)top, (double)right, (double)bottom, posZ, posY);
      renderIndex8(posX);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(amountF);
      GL11.glBegin(3);
      GL11.glVertex2f(left, top);
      GL11.glVertex2f(left, bottom);
      GL11.glVertex2f(right, bottom);
      GL11.glVertex2f(right, top);
      GL11.glVertex2f(left, top);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      renderOverlay();
   }

   public static final void handleIndex4(int value, int value2, int value3, int value4) {
      
      
      handleIndex3(value, value2, value3, value2 + 1, value4);
   }

   public static final void renderColor(Color color2) {
      GL11.glColor4f(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F, color2.getAlpha() / 255.0F);
   }

   public static final void handleAngle2(float amountF, float amountF2, float amountF3, int value) {
      if (amountF2 < amountF) {
         float amountF4 = amountF;
         amountF = amountF2;
         amountF2 = amountF4;
      }

      renderAngle6(amountF, amountF3, amountF2 + 1.0F, amountF3 + 1.0F, value);
   }

   public static final void renderAngle4(float left, float top, float right, float bottom, int value, int value2) {
      renderOverlay2();
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      float amountF;
      float amountF2;
      float amountF3;
      handleAngle(amountF = left * 2.0F, amountF2 = top * 3.0F, amountF3 = bottom * 0.0F, value);
      float amountF4;
      handleAngle(amountF4 = right * 1.0F, amountF2 + 1.0F, amountF3 - 2.0F, value);
      handleAngle2(amountF + 2.0F, amountF4 - 3.0F, amountF2, value);
      handleAngle2(amountF + 2.0F, amountF4 - 3.0F, amountF3 - 1.0F, value);
      handleAngle2(amountF + 1.0F, amountF + 1.0F, amountF2 + 1.0F, value);
      handleAngle2(amountF4 - 2.0F, amountF4 - 2.0F, amountF2 + 1.0F, value);
      handleAngle2(amountF4 - 2.0F, amountF4 - 2.0F, amountF3 - 2.0F, value);
      handleAngle2(amountF + 1.0F, amountF + 1.0F, amountF3 - 2.0F, value);
      renderAngle6(amountF + 1.0F, amountF2 + 1.0F, amountF4 - 1.0F, amountF3 - 1.0F, value2);
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      renderOverlay();
   }

   public static final void renderDistance(double left, double top, double right, double bottom, int value, int value2) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      float amountF5 = (value2 >> 24 & 0xFF) / 255.0F;
      float amountF6 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF7 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF8 = (value2 & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glShadeModel(7425);
      GL11.glPushMatrix();
      GL11.glBegin(7);
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
      GL11.glVertex2d(left, top);
      GL11.glVertex2d(left, bottom);
      GL11.glColor4f(amountF6, amountF7, amountF8, amountF5);
      GL11.glVertex2d(right, bottom);
      GL11.glVertex2d(right, top);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
   }

   public static final void renderIndex9(int value, int value2, float amountF, int value3, int value4) {
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      
      GL11.glScalef(0.1F, 0.1F, 0.1F);
      value *= 10;
      value2 *= 10;
      amountF *= 10.0F;
      renderIndex2(value, value2, amountF, value4);
      renderIndex10(value, value2, amountF, 1.0F, value3);
      GL11.glScalef(10.0F, 10.0F, 10.0F);
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
   }

   public static final double resolveDistance3(int value) {
      return (value >> 8 & 0xFF) / 255.0F;
   }

   public static final void renderDistance2(double left, double top, double right, double bottom, float amountF, int posX, int posY, int posZ) {
      float amountF2 = (posX >> 24 & 0xFF) / 255.0F;
      float amountF3 = (posX >> 16 & 0xFF) / 255.0F;
      float amountF4 = (posX >> 8 & 0xFF) / 255.0F;
      float amountF5 = (posX & 0xFF) / 255.0F;
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glDisable(3042);
      GL11.glPushMatrix();
      GL11.glColor4f(amountF3, amountF4, amountF5, amountF2);
      GL11.glLineWidth(1.0F);
      GL11.glBegin(1);
      GL11.glVertex2d(left, top);
      GL11.glVertex2d(left, bottom);
      GL11.glVertex2d(right, bottom);
      GL11.glVertex2d(right, top);
      GL11.glVertex2d(left, top);
      GL11.glVertex2d(right, top);
      GL11.glVertex2d(left, bottom);
      GL11.glVertex2d(right, bottom);
      GL11.glEnd();
      GL11.glPopMatrix();
      renderDistance3(left, top, right, bottom, posY, posZ);
      GL11.glEnable(3042);
      GL11.glEnable(3553);
      GL11.glDisable(2848);
   }

   public static final void renderEntity(Entity entity2, int value) {
      
      Minecraft.getMinecraft().getRenderManager();
      double deltaX = entity2.posX - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      double deltaY = entity2.posY + entity2.height / 2.0F - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      double deltaZ = entity2.posZ - RenderManager.renderPosZ;
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      if (value == 0) {
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         Minecraft.getMinecraft();
         GL11.glColor4d(
            1.0F - Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity2) / 40.0F,
            Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity2) / 40.0F,
            0.0,
            0.5
         );
      } else if (value == 1) {
         GL11.glColor4d(0.0, 0.0, 1.0, 0.5);
      } else if (value == 2) {
         GL11.glColor4d(1.0, 1.0, 0.0, 0.5);
      } else if (value == 3) {
         GL11.glColor4d(1.0, 0.0, 0.0, 0.5);
      } else if (value == 4) {
         GL11.glColor4d(0.0, 1.0, 0.0, 0.5);
      }

      GL11.glBegin(1);
      Minecraft.getMinecraft();
      Minecraft.getMinecraft();
      GL11.glVertex3d(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0);
      GL11.glVertex3d(deltaX, deltaY, deltaZ);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
   }

   public static final void renderOverlay2() {
      GL11.glDisable(2929);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glDepthMask(true);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      GL11.glHint(3155, 4354);
   }

   public static final void renderAngle5(float left, float top, float right, float bottom, float amountF, int value, int value2) {
      renderOverlay2();
      renderAngle6(left, top, right, bottom, value);
      renderIndex8(value2);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(amountF);
      GL11.glBegin(3);
      GL11.glVertex2f(left, top);
      GL11.glVertex2f(left, bottom);
      GL11.glVertex2f(right, bottom);
      GL11.glVertex2f(right, top);
      GL11.glVertex2f(left, top);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      renderOverlay();
   }

   public static final void renderAngle6(float left, float top, float right, float bottom, int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
      GL11.glBegin(7);
      GL11.glVertex2d(right, top);
      GL11.glVertex2d(left, top);
      GL11.glVertex2d(left, bottom);
      GL11.glVertex2d(right, bottom);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
   }

   public static final void renderEntity2(Entity entity3, Color color3) {
      Minecraft.getMinecraft().getRenderManager();
      double deltaX = entity3.posX - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      double deltaY = entity3.posY + entity3.height / 2.0F - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      double deltaZ = entity3.posZ - RenderManager.renderPosZ;
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      renderColor(color3);
      GL11.glBegin(1);
      Minecraft.getMinecraft();
      Minecraft.getMinecraft();
      GL11.glVertex3d(0.0, Minecraft.getMinecraft().thePlayer.getEyeHeight(), 0.0);
      GL11.glVertex3d(deltaX, deltaY, deltaZ);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
   }

   public static final void renderDistance3(double left, double top, double right, double bottom, int value, int value2) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      float amountF5 = (value2 >> 24 & 0xFF) / 255.0F;
      float amountF6 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF7 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF8 = (value2 & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glShadeModel(7425);
      GL11.glPushMatrix();
      GL11.glBegin(7);
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
      GL11.glVertex2d(right, top);
      GL11.glVertex2d(left, top);
      GL11.glColor4f(amountF6, amountF7, amountF8, amountF5);
      GL11.glVertex2d(left, bottom);
      GL11.glVertex2d(right, bottom);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
   }

   public static final double resolveDistance4(int value) {
      return (value >> 24 & 0xFF) / 255.0F;
   }

   public static final void handleIndex5(int value, int value2, int value3, int value4) {
      
      
      handleIndex3(value, value2, value + 1, value3, value4);
   }

   public static final void renderIndex10(int value, int value2, float amountF, float amountF2, int value3) {
      float amountF3 = (value3 >> 24 & 0xFF) / 255.0F;
      float amountF4 = (value3 >> 16 & 0xFF) / 255.0F;
      float amountF5 = (value3 >> 8 & 0xFF) / 255.0F;
      float amountF6 = (value3 & 0xFF) / 255.0F;
      GL11.glColor4f(amountF4, amountF5, amountF6, amountF3);
      GL11.glLineWidth(amountF2);
      GL11.glEnable(2848);
      GL11.glBegin(2);

      for (int idx = 0; idx <= 360; idx++) {
         GL11.glVertex2d(value + Math.sin(idx * (3.141526) / (180.0)) * amountF, value2 + Math.cos(idx * (3.141526) / (180.0)) * amountF);
      }

      GL11.glEnd();
      GL11.glDisable(2848);
   }
}
