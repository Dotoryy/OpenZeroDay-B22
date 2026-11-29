package intent.zeroday.ui.component;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.ARBShaderObjects;
import org.lwjgl.opengl.GL11;

public final class GuiBackCreatingUtil {
   

   public static final void handleAngle(float amountF, float amountF2, float amountF3, float amountF4, float amountF5, int value, int value2) {
      renderAngle5(amountF, amountF2, amountF3, amountF4, value2);
      float amountF6 = (value >> 24 & 0xFF) / 255.0F;
      float amountF7 = (value >> 16 & 0xFF) / 255.0F;
      float amountF8 = (value >> 8 & 0xFF) / 255.0F;
      float amountF9 = (value & 0xFF) / 255.0F;
      renderAngle5(amountF - 1.0F, amountF2 - 1.0F, amountF3 + 1.0F, amountF2, value);
      renderAngle5(amountF - 1.0F, amountF2, amountF, amountF4, value);
      renderAngle5(amountF - 1.0F, amountF4, amountF3 + 1.0F, amountF4 + 1.0F, value);
      renderAngle5(amountF3, amountF2, amountF3 + 1.0F, amountF4, value);
   }

   public static final void renderAxisAlignedBB(AxisAlignedBB box) {
      GL11.glPushMatrix();
      GL11.glBegin(2);
      GL11.glVertex3d(box.minX, box.minY, box.minZ);
      GL11.glVertex3d(box.minX, box.maxY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.minX, box.maxY, box.minZ);
      GL11.glVertex3d(box.minX, box.minY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.minY, box.minZ);
      GL11.glVertex3d(box.maxX, box.maxY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.maxY, box.minZ);
      GL11.glVertex3d(box.maxX, box.minY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.minY, box.maxZ);
      GL11.glVertex3d(box.minX, box.maxY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.maxY, box.maxZ);
      GL11.glVertex3d(box.minX, box.minY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.minY, box.minZ);
      GL11.glVertex3d(box.minX, box.maxY, box.minZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.maxY, box.minZ);
      GL11.glVertex3d(box.minX, box.minY, box.minZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.minX, box.maxY, box.minZ);
      GL11.glVertex3d(box.maxX, box.maxY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.maxY, box.minZ);
      GL11.glVertex3d(box.minX, box.maxY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.minX, box.minY, box.minZ);
      GL11.glVertex3d(box.maxX, box.minY, box.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box.maxX, box.minY, box.minZ);
      GL11.glVertex3d(box.minX, box.minY, box.maxZ);
      GL11.glEnd();
      GL11.glPopMatrix();
   }

   public static final boolean canAcceptIndex(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      return destY >= srcX && destY <= srcZ && destZ >= srcY && destZ <= destX;
   }

   public static final double transformDistance(double posX, double posY, double posZ) {
      return posX + (posY - posX) * posZ;
   }

   public static final int resolveIndex(String str, int value) throws Exception {
      
      int value2 = 0;

      try {
         value2 = ARBShaderObjects.glCreateShaderObjectARB(value);
         if (value2 == 0) {
            return 0;
         }

         try {
            ARBShaderObjects.glShaderSourceARB(value2, str);
            ARBShaderObjects.glCompileShaderARB(value2);
            if (ARBShaderObjects.glGetObjectParameteriARB(value2, 35713) == 0) {
               throw new RuntimeException("Error creating shader: " + resolveString(value2));
            }
         } catch (Exception ex) {
            throw ex;
         }

         return value2;
      } catch (Exception ex2) {
         ARBShaderObjects.glDeleteObjectARB(value2);
         throw ex2;
      }
   }

   

   public static final void renderAngle(float left, float top, float right, float bottom, float amountF, int value, int value2) {
      float amountF2 = (value >> 24 & 0xFF) / 255.0F;
      float amountF3 = (value >> 16 & 0xFF) / 255.0F;
      float amountF4 = (value >> 8 & 0xFF) / 255.0F;
      float amountF5 = (value & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      GL11.glColor4f(amountF3, amountF4, amountF5, amountF2);
      GL11.glLineWidth(amountF);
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
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
   }

   public static final void handleAngle2(float amountF, float amountF2, float amountF3, float amountF4, float amountF5, int value, boolean enabled) {
      float amountF6 = amountF5 / 2.0F;
      float amountF7 = amountF5 / 2.0F;
      if (enabled) {
         renderAngle5(amountF - amountF7, amountF2 - amountF6, amountF + amountF7, amountF4 + amountF6, value);
         renderAngle5(amountF3 - amountF7, amountF2 - amountF6, amountF3 + amountF7, amountF4 + amountF6, value);
         renderAngle5(amountF - amountF6, amountF2 - amountF7, amountF3 + amountF6, amountF2 + amountF7, value);
         renderAngle5(amountF - amountF6, amountF4 - amountF7, amountF3 + amountF6, amountF4 + amountF7, value);
      } else {
         renderAngle5(amountF - amountF5, amountF2 - amountF6, amountF, amountF4 + amountF6, value);
         renderAngle5(amountF3, amountF2 - amountF6, amountF3 + amountF5, amountF4 + amountF6, value);
         renderAngle5(amountF - amountF6, amountF2 - amountF5, amountF3 + amountF6, amountF2, value);
         renderAngle5(amountF - amountF6, amountF4, amountF3 + amountF6, amountF4 + amountF5, value);
      }
   }

   public static final void renderOverlay() {
      GL11.glStencilFunc(514, 1, 15);
      GL11.glStencilOp(7680, 7680, 7680);
      GL11.glPolygonMode(1028, 6913);
   }

   public static final void renderColor(Color color2) {
      GL11.glColor4f(color2.getRed() / 255.0F, color2.getGreen() / 255.0F, color2.getBlue() / 255.0F, color2.getAlpha() / 255.0F);
   }

   public static final double transformDistance2(double amountD, double amountD2) {
      return amountD2 + (amountD - amountD2) * Minecraft.getMinecraft().timer.renderPartialTicks;
   }

   public static final double getDistance() {
      return transformDistance(
         Minecraft.getMinecraft().thePlayer.lastTickPosY, Minecraft.getMinecraft().thePlayer.posY, Minecraft.getMinecraft().timer.renderPartialTicks
      );
   }

   public static final ScaledResolution getScaledResolution() {
      return new ScaledResolution(Minecraft.getMinecraft());
   }

   public static final Color resolveColor(long timestampMs, float amountF) {
      float amountF2 = (float)(System.nanoTime() + timestampMs) / 1.0E10F % 1.0F;
      long timestampMs2 = Long.parseLong(Integer.toHexString(Integer.valueOf(Color.HSBtoRGB(amountF2, 1.0F, 1.0F))), 16);
      Color color3 = new Color((int)timestampMs2);
      return new Color(color3.getRed() / 255.0F * amountF, color3.getGreen() / 255.0F * amountF, color3.getBlue() / 255.0F * amountF, color3.getAlpha() / 255.0F);
   }

   public static final void renderOverlay2() {
      GL11.glStencilFunc(512, 0, 15);
      GL11.glStencilOp(7681, 7681, 7681);
      GL11.glPolygonMode(1028, 6914);
   }

   public static final double getDistance2() {
      return transformDistance(
         Minecraft.getMinecraft().thePlayer.lastTickPosX, Minecraft.getMinecraft().thePlayer.posX, Minecraft.getMinecraft().timer.renderPartialTicks
      );
   }

   public static final void renderAngle2(float left, float top, float right, float bottom, float amountF, int value, int value2) {
      renderAngle5(left, top, right, bottom, value2);
      float amountF2 = (value >> 24 & 0xFF) / 255.0F;
      float amountF3 = (value >> 16 & 0xFF) / 255.0F;
      float amountF4 = (value >> 8 & 0xFF) / 255.0F;
      float amountF5 = (value & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      GL11.glColor4f(amountF3, amountF4, amountF5, amountF2);
      GL11.glLineWidth(amountF);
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
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
   }

   public static final String transformString(String str, String str2) {
      String str3 = "";
      String[] textArr = str.split(str2);
      if (textArr.length > 0) {
         String[] textArr2 = textArr;
         int length = textArr.length;

         for (int idx = 0; idx < length; idx++) {
            String str4 = textArr2[idx];
            str4 = String.valueOf(str4.substring(0, 1).toUpperCase()) + str4.substring(1, str4.length()).toLowerCase();
            str3 = String.valueOf(str3) + str4 + " ";
         }
      } else {
         str3 = String.valueOf(textArr[0].substring(0, 1).toUpperCase()) + textArr[0].substring(1, textArr[0].length()).toLowerCase();
      }

      return str3.trim();
   }

   public static final double[] resolveDistanceArray(Entity entity2) {
      double deltaX = transformDistance2(entity2.posX, entity2.lastTickPosX) - RenderManager.renderPosX;
      double deltaY = transformDistance2(entity2.posY, entity2.lastTickPosY) - RenderManager.renderPosY;
      double deltaZ = transformDistance2(entity2.posZ, entity2.lastTickPosZ) - RenderManager.renderPosZ;
      return new double[]{deltaX, deltaY, deltaZ};
   }

   public static final double getDistance3() {
      return transformDistance(
         Minecraft.getMinecraft().thePlayer.lastTickPosZ, Minecraft.getMinecraft().thePlayer.posZ, Minecraft.getMinecraft().timer.renderPartialTicks
      );
   }

   public static final void renderAxisAlignedBB2(AxisAlignedBB box2) {
      
      
      
      
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      worldRenderer.begin(3, DefaultVertexFormats.POSITION);
      worldRenderer.pos(box2.minX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.minY, box2.minZ).endVertex();
      tessellator.draw();
      worldRenderer.begin(3, DefaultVertexFormats.POSITION);
      worldRenderer.pos(box2.minX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.minZ).endVertex();
      tessellator.draw();
      worldRenderer.begin(1, DefaultVertexFormats.POSITION);
      worldRenderer.pos(box2.minX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.minZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.maxX, box2.maxY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.minY, box2.maxZ).endVertex();
      worldRenderer.pos(box2.minX, box2.maxY, box2.maxZ).endVertex();
      tessellator.draw();
   }

   

   public static final void renderAngle3(float left, float top, float right, float bottom, int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GL11.glDisable(3553);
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
      GL11.glDisable(2848);
   }

   public static final void renderAxisAlignedBB3(AxisAlignedBB box3) {
      GL11.glPushMatrix();
      GL11.glBegin(2);
      GL11.glVertex3d(box3.minX, box3.minY, box3.minZ);
      GL11.glVertex3d(box3.minX, box3.maxY, box3.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box3.maxX, box3.minY, box3.minZ);
      GL11.glVertex3d(box3.maxX, box3.maxY, box3.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box3.maxX, box3.minY, box3.maxZ);
      GL11.glVertex3d(box3.minX, box3.maxY, box3.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box3.maxX, box3.minY, box3.minZ);
      GL11.glVertex3d(box3.minX, box3.maxY, box3.minZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box3.maxX, box3.minY, box3.minZ);
      GL11.glVertex3d(box3.minX, box3.minY, box3.maxZ);
      GL11.glEnd();
      GL11.glBegin(2);
      GL11.glVertex3d(box3.maxX, box3.maxY, box3.minZ);
      GL11.glVertex3d(box3.minX, box3.maxY, box3.maxZ);
      GL11.glEnd();
      GL11.glPopMatrix();
   }

   public static final void renderOverlay3() {
      GL11.glPolygonOffset(1.0F, 2000000.0F);
      GL11.glDisable(10754);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(2960);
      GL11.glDisable(2848);
      GL11.glHint(3154, 4352);
      GL11.glEnable(3042);
      GL11.glEnable(2896);
      GL11.glEnable(3553);
      GL11.glEnable(3008);
      GL11.glPopAttrib();
   }

   public static final void renderAngle4(float left, float top, float right, float bottom, int value, int value2) {
      GL11.glEnable(1536);
      GL11.glShadeModel(7425);
      GL11.glBegin(7);
      renderIndex(value);
      GL11.glVertex2f(left, bottom);
      GL11.glVertex2f(right, bottom);
      renderIndex(value2);
      GL11.glVertex2f(right, top);
      GL11.glVertex2f(left, top);
      GL11.glEnd();
      GL11.glShadeModel(7424);
      GL11.glDisable(1536);
   }

   public static final void renderAngle5(float left, float top, float right, float bottom, int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      GL11.glColor4f(amountF2, amountF3, amountF4, 0.5F);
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

   public static final void renderIndex(int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
   }

   public static final String resolveString(int value) {
      return ARBShaderObjects.glGetInfoLogARB(value, ARBShaderObjects.glGetObjectParameteriARB(value, 35716));
   }

   public static final void renderOverlay4() {
      GL11.glDepthMask(false);
      GL11.glDisable(2929);
      GL11.glEnable(10754);
      GL11.glPolygonOffset(1.0F, -2000000.0F);
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
   }

   public static final void renderMinecraft(Minecraft mcClient, Entity entity3) {
      
      
      
      float[] floatValArr = new float[]{0.0F, 0.9F, 0.0F};
      if (entity3 instanceof EntityLivingBase) {
         EntityLivingBase living = (EntityLivingBase)entity3;
         float distance = mcClient.thePlayer.getDistanceToEntity(living);
         if (living instanceof EntityPlayer) {
            floatValArr = new float[]{0.3F, 0.7F, 1.0F};
         } else if (living.isInvisibleToPlayer(mcClient.thePlayer)) {
            floatValArr = new float[]{1.0F, 0.9F, 0.0F};
         } else if (living.hurtTime > 0) {
            floatValArr = new float[]{1.0F, 0.66F, 0.0F};
         } else if (distance <= 3.9F) {
            floatValArr = new float[]{0.9F, 0.0F, 0.0F};
         }
      } else {
         float distance2 = mcClient.thePlayer.getDistanceToEntity(entity3);
         if (entity3.isInvisibleToPlayer(mcClient.thePlayer)) {
            floatValArr = new float[]{1.0F, 0.9F, 0.0F};
         } else if (distance2 <= 3.9F) {
            floatValArr = new float[]{0.9F, 0.0F, 0.0F};
         }
      }

      GlStateManager.color(floatValArr[0], floatValArr[1], floatValArr[2], 1.0F);
      renderOverlay4();
   }

   public static final void renderOverlay5() {
      GL11.glPushAttrib(1048575);
      GL11.glDisable(3008);
      GL11.glDisable(3553);
      GL11.glDisable(2896);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(2.0F);
      GL11.glEnable(2848);
      GL11.glEnable(2960);
      GL11.glClear(1024);
      GL11.glClearStencil(15);
      GL11.glStencilFunc(512, 1, 15);
      GL11.glStencilOp(7681, 7681, 7681);
      GL11.glPolygonMode(1028, 6913);
   }

   public static final void handleAngle3(float amountF, float amountF2, float amountF3, float amountF4, float amountF5, int posX, int posY, int posZ, boolean enabled) {
      renderAngle4(amountF, amountF2, amountF3, amountF4, posY, posZ);
      handleAngle2(amountF, amountF2, amountF3, amountF4, amountF5, posX, enabled);
   }
}
