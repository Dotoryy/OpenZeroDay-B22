package intent.zeroday.audio;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.newdawn.slick.opengl.Texture;

public final class GuiMusicEntityLiving {
   public static final void renderAngle(float left, float top, float right, float bottom, float amountF, float amountF2, int value) {
      
      
      GlStateManager.color(0.0F, 0.0F, 0.0F);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      float amountF3 = (value >> 24 & 0xFF) / 255.0F;
      float amountF4 = (value >> 16 & 0xFF) / 255.0F;
      float amountF5 = (value >> 8 & 0xFF) / 255.0F;
      float amountF6 = (value & 0xFF) / 255.0F;
      Tessellator tessellator = Tessellator.getInstance();
      WorldRenderer worldRenderer = tessellator.getWorldRenderer();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(amountF4, amountF5, amountF6, amountF3);
      GL11.glBegin(6);
      GL11.glVertex2f(left, top);
      GL11.glVertex2f(amountF, amountF2);
      GL11.glVertex2f(right, bottom);
      GL11.glVertex2f(left, top);
      GL11.glEnd();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
   }

   public static final void renderAngle2(float left, float top, float right, float bottom, int value, int value2) {
      
      
      
      
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      float amountF5 = (value2 >> 24 & 0xFF) / 255.0F;
      float amountF6 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF7 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF8 = (value2 & 0xFF) / 255.0F;
      GlStateManager.disableTexture2D();
      GlStateManager.enableBlend();
      GlStateManager.disableAlpha();
      GlStateManager.disableDepth();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.shadeModel(7425);
      Tessellator tessellator2 = Tessellator.getInstance();
      WorldRenderer worldRenderer2 = tessellator2.getWorldRenderer();
      worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
      worldRenderer2.color(amountF2, amountF3, amountF4, amountF);
      worldRenderer2.pos(right, top, 0.0);
      worldRenderer2.pos(left, top, 0.0);
      worldRenderer2.color(amountF6, amountF7, amountF8, amountF5);
      worldRenderer2.pos(left, bottom, 0.0);
      worldRenderer2.pos(right, bottom, 0.0);
      tessellator2.draw();
      GlStateManager.shadeModel(7424);
      GlStateManager.disableBlend();
      GlStateManager.enableAlpha();
      GlStateManager.enableDepth();
      GlStateManager.enableTexture2D();
   }

   public static final void handleAngle(float amountF, float amountF2, float amountF3, int value) {
      
      
      handleAngle3(amountF, amountF2, 0.0F, 360.0F, amountF3 - 1.0F, value);
   }

   public static final void renderIndex(int posX, int posY, int posZ, float amountF, float amountF2, EntityLivingBase living, int value) {
      
      
      float amountF3 = (value >> 24 & 0xFF) / 255.0F;
      float amountF4 = (value >> 16 & 0xFF) / 255.0F;
      float amountF5 = (value >> 8 & 0xFF) / 255.0F;
      float amountF6 = (value & 0xFF) / 255.0F;
      GlStateManager.color(amountF4, amountF5, amountF6, amountF3);
      GlStateManager.enableDepth();
      GlStateManager.depthMask(true);
      GlStateManager.disableColorMaterial();
      GlStateManager.pushMatrix();
      GlStateManager.translate(posX, posY, 50.0F);
      GlStateManager.scale(-posZ, posZ, posZ);
      GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(135.0F, 0.0F, 1.0F, 0.0F);
      RenderHelper.enableStandardItemLighting();
      GlStateManager.rotate(-135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate(-((float)Math.atan(0.0)) * 20.0F, 1.0F, 0.0F, 0.0F);
      living.renderYawOffset = (float)Math.atan(0.0) * 20.0F;
      living.rotationYaw = (float)Math.atan(amountF / 40.0F) * 40.0F;
      living.rotationPitch = -((float)Math.atan(amountF2 / 40.0F)) * 20.0F;
      living.rotationYawHead = living.rotationYaw;
      living.prevRotationYawHead = living.rotationYaw;
      RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
      renderManager.setPlayerViewY(180.0F);
      renderManager.setRenderShadow(false);
      renderManager.renderEntityWithPosYaw(living, 0.0, 0.0, 0.0, 0.0F, 1.0F);
      renderManager.setRenderShadow(true);
      GlStateManager.popMatrix();
      RenderHelper.disableStandardItemLighting();
      GlStateManager.disableRescaleNormal();
      GlStateManager.setActiveTexture(OpenGlHelper.lightmapTexUnit);
      GlStateManager.disableTexture2D();
      GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
      GlStateManager.disableDepth();
      GlStateManager.disablePolygonOffset();
   }

   public static final void handleAngle2(float amountF, float amountF2, float amountF3, float amountF4, int value) {
      
      
      renderAngle3(amountF, amountF2, 0.0F, 360.0F, amountF3 - 1.0F, amountF4 - 1.0F, value);
   }

   public static final void renderAngle3(float left, float top, float right, float bottom, float amountF, float amountF2, int value) {
      
      
      
      GlStateManager.color(0.0F, 0.0F, 0.0F);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      float amountF3 = 0.0F;
      if (right > bottom) {
         amountF3 = bottom;
         bottom = right;
         right = amountF3;
      }

      float amountF4 = (value >> 24 & 0xFF) / 255.0F;
      float amountF5 = (value >> 16 & 0xFF) / 255.0F;
      float amountF6 = (value >> 8 & 0xFF) / 255.0F;
      float amountF7 = (value & 0xFF) / 255.0F;
      Tessellator tessellator3 = Tessellator.getInstance();
      WorldRenderer worldRenderer3 = tessellator3.getWorldRenderer();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(amountF5, amountF6, amountF7, amountF4);
      if (amountF4 > 0.5F) {
         GL11.glEnable(2848);
         GL11.glLineWidth(2.0F);
         GL11.glBegin(3);

         for (float amountF8 = bottom; amountF8 >= right; amountF8 -= 4.0F) {
            float amountF9 = (float)Math.cos(amountF8 * (3.141592653589793) / (180.0)) * (amountF * 1.001F);
            float amountF10 = (float)Math.sin(amountF8 * (3.141592653589793) / (180.0)) * (amountF2 * 1.001F);
            GL11.glVertex2f(left + amountF9, top + amountF10);
         }

         GL11.glEnd();
         GL11.glDisable(2848);
      }

      GL11.glBegin(6);

      for (float amountF11 = bottom; amountF11 >= right; amountF11 -= 4.0F) {
         float amountF12 = (float)Math.cos(amountF11 * (3.141592653589793) / (180.0)) * amountF;
         float amountF13 = (float)Math.sin(amountF11 * (Math.PI - 0.0) / (180.0)) * amountF2;
         GL11.glVertex2f(left + amountF12, top + amountF13);
      }

      GL11.glEnd();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
   }

   public static final void renderAngle4(float left, float top, float right, float bottom) {
      if (top > bottom) {
         float amountF = bottom;
         bottom = top;
         top = amountF;
      }

      GL11.glScissor((int)left, (int)(Display.getHeight() - bottom), (int)(right - left), (int)(bottom - top));
      GL11.glEnable(3089);
   }

   public static final void renderAngle5(float left, float top, float right, float bottom) {
      ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
      left *= scaledRes.getScaleFactor();
      top *= scaledRes.getScaleFactor();
      right *= scaledRes.getScaleFactor();
      bottom *= scaledRes.getScaleFactor();
      if (top > bottom) {
         float amountF = bottom;
         bottom = top;
         top = amountF;
      }

      GL11.glScissor((int)left, (int)(Display.getHeight() - bottom), (int)(right - left), (int)(bottom - top));
      GL11.glEnable(3089);
   }

   public static final void handleAngle3(float amountF, float amountF2, float amountF3, float amountF4, float amountF5, int value) {
      
      
      renderAngle3(amountF, amountF2, amountF3, amountF4, amountF5, amountF5, value);
   }

   public static final void renderAngle6(float amountF, float amountF2, float[] floatValArr, float[] floatValArr2, int value) {
      
      
      GlStateManager.color(0.0F, 0.0F, 0.0F);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      float amountF3 = (value >> 24 & 0xFF) / 255.0F;
      float amountF4 = (value >> 16 & 0xFF) / 255.0F;
      float amountF5 = (value >> 8 & 0xFF) / 255.0F;
      float amountF6 = (value & 0xFF) / 255.0F;
      Tessellator tessellator4 = Tessellator.getInstance();
      WorldRenderer worldRenderer4 = tessellator4.getWorldRenderer();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(amountF4, amountF5, amountF6, amountF3);
      GL11.glBegin(6);

      for (int idx = floatValArr.length - 1; idx >= 0; idx--) {
         GL11.glVertex2f(amountF + floatValArr[idx], amountF2 + floatValArr2[idx]);
      }

      GL11.glEnd();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
   }

   public static final void handleAngle4(float amountF, float amountF2, float amountF3, float amountF4, int value) {
      
      
      renderAngle8(amountF, amountF4 - 1.0F, amountF3, amountF4, value);
      renderAngle8(amountF, amountF2, amountF3, amountF2 + 1.0F, value);
      renderAngle8(amountF, amountF2, amountF + 1.0F, amountF4, value);
      renderAngle8(amountF3 - 1.0F, amountF2, amountF3, amountF4, value);
   }

   public static final void handleAngle5(float amountF, float amountF2, float amountF3, int value) {
      
      
      float amountF4 = (float)System.nanoTime() / 5000000.0F % 360.0F;

      for (int idx = 0; idx < 360; idx = (int)(idx + 51.42857F)) {
         float amountF5 = (float)Math.cos((idx + amountF4) * (3.141592653589793) / (180.0)) * amountF3;
         float amountF6 = (float)Math.sin((idx + amountF4) * (3.141592653589793) / (180.0)) * amountF3;
         handleAngle(amountF + amountF5, amountF2 + amountF6, amountF3 / 4.0F, value);
      }
   }

   public static final void renderAngle7(float left, float top, float right, float bottom, Texture texture, int value) {
      
      
      if (texture != null) {
         GlStateManager.color(0.0F, 0.0F, 0.0F);
         GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
         left = Math.round(left);
         right = Math.round(right);
         top = Math.round(top);
         bottom = Math.round(bottom);
         float amountF = (value >> 24 & 0xFF) / 255.0F;
         float amountF2 = (value >> 16 & 0xFF) / 255.0F;
         float amountF3 = (value >> 8 & 0xFF) / 255.0F;
         float amountF4 = (value & 0xFF) / 255.0F;
         GlStateManager.enableBlend();
         GlStateManager.disableTexture2D();
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.color(amountF2, amountF3, amountF4, amountF);
         GL11.glEnable(3042);
         GL11.glEnable(3553);
         texture.bind();
         float amountF5 = right / texture.getTextureWidth() / (right / texture.getImageWidth());
         float amountF6 = bottom / texture.getTextureHeight() / (bottom / texture.getImageHeight());
         GL11.glBegin(7);
         GL11.glTexCoord2f(0.0F, 0.0F);
         GL11.glVertex2f(left, top);
         GL11.glTexCoord2f(0.0F, amountF6);
         GL11.glVertex2f(left, top + bottom);
         GL11.glTexCoord2f(amountF5, amountF6);
         GL11.glVertex2f(left + right, top + bottom);
         GL11.glTexCoord2f(amountF5, 0.0F);
         GL11.glVertex2f(left + right, top);
         GL11.glEnd();
         GL11.glDisable(3553);
         GL11.glDisable(3042);
         GlStateManager.enableTexture2D();
         GlStateManager.disableBlend();
      }
   }

   public static final void renderAngle8(float left, float top, float right, float bottom, int value) {
      
      
      
      
      GlStateManager.color(0.0F, 0.0F, 0.0F);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      if (left < right) {
         float amountF = left;
         left = right;
         right = amountF;
      }

      if (top < bottom) {
         float amountF2 = top;
         top = bottom;
         bottom = amountF2;
      }

      float amountF3 = (value >> 24 & 0xFF) / 255.0F;
      float amountF4 = (value >> 16 & 0xFF) / 255.0F;
      float amountF5 = (value >> 8 & 0xFF) / 255.0F;
      float amountF6 = (value & 0xFF) / 255.0F;
      Tessellator tessellator5 = Tessellator.getInstance();
      WorldRenderer worldRenderer5 = tessellator5.getWorldRenderer();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(amountF4, amountF5, amountF6, amountF3);
      worldRenderer5.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
      worldRenderer5.pos(left, bottom, 0.0);
      worldRenderer5.pos(right, bottom, 0.0);
      worldRenderer5.pos(right, top, 0.0);
      worldRenderer5.pos(left, top, 0.0);
      tessellator5.draw();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
   }

   public static final void handleAngle6(float amountF, float amountF2, float amountF3, float amountF4, Texture texture2) {
      
      
      renderAngle7(amountF, amountF2, amountF3, amountF4, texture2, -1);
   }

   public static final void renderAngle9(float left, float top, float right, float bottom, int value, float amountF) {
      
      
      
      
      GlStateManager.color(0.0F, 0.0F, 0.0F);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      GL11.glLineWidth(amountF);
      float amountF2 = (value >> 24 & 0xFF) / 255.0F;
      float amountF3 = (value >> 16 & 0xFF) / 255.0F;
      float amountF4 = (value >> 8 & 0xFF) / 255.0F;
      float amountF5 = (value & 0xFF) / 255.0F;
      Tessellator tessellator6 = Tessellator.getInstance();
      WorldRenderer worldRenderer6 = tessellator6.getWorldRenderer();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(amountF3, amountF4, amountF5, amountF2);
      GL11.glEnable(2848);
      worldRenderer6.begin(1, DefaultVertexFormats.POSITION_TEX_NORMAL);
      worldRenderer6.pos(left, top, 0.0);
      worldRenderer6.pos(right, bottom, 0.0);
      tessellator6.draw();
      GL11.glDisable(2848);
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
   }

   public static final void renderOverlay() {
      GL11.glDisable(3089);
   }
}
