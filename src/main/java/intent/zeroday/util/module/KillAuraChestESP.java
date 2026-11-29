package intent.zeroday.util.module;
import intent.zeroday.ui.component.GuiModernRainbowUtil;
import intent.zeroday.ui.component.HudRendererMinecraftUtil;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.ChestESP;
import intent.zeroday.module.impl.render.Xray$StateType;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import org.lwjgl.opengl.GL11;

public final class KillAuraChestESP {
   public static final void renderAxisAlignedBB(AxisAlignedBB box) {
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glColor4d(0.0, 1.0, 0.0, 0.15000000596046448);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      GL11.glColor4d(0.0, 1.0, 0.0, 1.0);
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
   }

   public static final void renderDistance(double amountD, double amountD2, float amountF, int value) {
      float amountF2 = (value >> 24 & 0xFF) / 255.0F;
      float amountF3 = (value >> 16 & 0xFF) / 255.0F;
      float amountF4 = (value >> 8 & 0xFF) / 255.0F;
      float amountF5 = (value & 0xFF) / 255.0F;
      if (!(Minecraft.getMinecraft().currentScreen instanceof GuiMainMenu)) {
         GL11.glColor4f(amountF3, amountF4, amountF5, amountF2);
      }

      GL11.glBegin(9);

      for (int idx = 0; idx <= 360; idx++) {
         GL11.glVertex2d(
            amountD + Math.sin(idx * (3.141526) / (180.0)) * amountF, amountD2 + Math.cos(idx * (3.141526) / (180.0)) * amountF
         );
      }

      GL11.glEnd();
   }

   public static final void renderDistance2(double left, double top, double right, double bottom, float amountF, int value) {
      renderOverlay2();
      renderIndex2(value);
      GL11.glLineWidth(amountF);
      GL11.glBegin(1);
      GL11.glVertex2d(left, top);
      GL11.glVertex2d(right, bottom);
      GL11.glEnd();
      renderOverlay();
   }

   public static final void renderAxisAlignedBB2(AxisAlignedBB box2, int value, boolean enabled) {
      if (box2 != null) {
         GL11.glBegin(7);
         GL11.glVertex3d(box2.minX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.minX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.minX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.minX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.maxY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.maxY, box2.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.minX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.minX, box2.minY, box2.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.minY, box2.minZ);
         GL11.glVertex3d(box2.minX, box2.minY, box2.maxZ);
         GL11.glVertex3d(box2.maxX, box2.minY, box2.maxZ);
         GL11.glEnd();
      }
   }

   public static final int transformIndex(int value, int value2, float amountF) {
      Color color2 = new Color(value);
      float[] floatValArr = Color.RGBtoHSB(color2.getRed(), color2.getGreen(), color2.getBlue(), null);
      Color color3 = new Color(value2);
      float[] floatValArr2 = Color.RGBtoHSB(color3.getRed(), color3.getGreen(), color3.getBlue(), null);
      return Color.HSBtoRGB(floatValArr[0] + (floatValArr2[0] - floatValArr[0]) * amountF, floatValArr[1] + (floatValArr2[1] - floatValArr[1]) * amountF, floatValArr[2] + (floatValArr2[2] - floatValArr[2]) * amountF);
   }

   public static final void renderAxisAlignedBB3(AxisAlignedBB box3, int value, boolean enabled) {
      if (box3 != null) {
         renderFlag(enabled);
         renderIndex2(value);
         GL11.glBegin(3);
         GL11.glVertex3d(box3.minX, box3.minY, box3.minZ);
         GL11.glVertex3d(box3.maxX, box3.minY, box3.minZ);
         GL11.glVertex3d(box3.maxX, box3.minY, box3.maxZ);
         GL11.glVertex3d(box3.minX, box3.minY, box3.maxZ);
         GL11.glVertex3d(box3.minX, box3.minY, box3.minZ);
         GL11.glEnd();
         GL11.glBegin(3);
         GL11.glVertex3d(box3.minX, box3.maxY, box3.minZ);
         GL11.glVertex3d(box3.maxX, box3.maxY, box3.minZ);
         GL11.glVertex3d(box3.maxX, box3.maxY, box3.maxZ);
         GL11.glVertex3d(box3.minX, box3.maxY, box3.maxZ);
         GL11.glVertex3d(box3.minX, box3.maxY, box3.minZ);
         GL11.glEnd();
         GL11.glBegin(1);
         GL11.glVertex3d(box3.minX, box3.minY, box3.minZ);
         GL11.glVertex3d(box3.minX, box3.maxY, box3.minZ);
         GL11.glVertex3d(box3.maxX, box3.minY, box3.minZ);
         GL11.glVertex3d(box3.maxX, box3.maxY, box3.minZ);
         GL11.glVertex3d(box3.maxX, box3.minY, box3.maxZ);
         GL11.glVertex3d(box3.maxX, box3.maxY, box3.maxZ);
         GL11.glVertex3d(box3.minX, box3.minY, box3.maxZ);
         GL11.glVertex3d(box3.minX, box3.maxY, box3.maxZ);
         GL11.glEnd();
         renderFlag2(enabled);
      }
   }

   public static final void renderFlag(boolean enabled) {
      if (enabled) {
         GL11.glDepthMask(false);
         GL11.glDisable(2929);
      }

      GL11.glDisable(3008);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      GL11.glLineWidth(1.0F);
   }

   public static final void renderIndex(int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GlStateManager.color(amountF2, amountF3, amountF4, amountF);
   }

   public static final void renderOverlay() {
      GL11.glDisable(3042);
      GL11.glEnable(2884);
      GL11.glEnable(3553);
      GL11.glDisable(2848);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.shadeModel(7424);
      GlStateManager.disableBlend();
      GlStateManager.enableTexture2D();
   }

   public static final void renderEntity(Entity entity2, int value) {
      
      
      
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      
      GL11.glDepthMask(false);
      int rgbColor = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0F).getRGB();
      float amountF = (rgbColor >> 16 & 0xFF) / 255.0F;
      float amountF2 = (rgbColor >> 8 & 0xFF) / 255.0F;
      float amountF3 = (rgbColor & 0xFF) / 255.0F;
      Color color4 = Color.getHSBColor(
         Math.max(0.0F, Math.min(1.0F, Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity2) / 60.0F)) / 2.8333333F, 1.0F, 1.0F
      );
      float amountF4 = (color4.getRGB() >> 16 & 0xFF) / 255.0F;
      float amountF5 = (color4.getRGB() >> 8 & 0xFF) / 255.0F;
      float amountF6 = (color4.getRGB() & 0xFF) / 255.0F;
      Color color5 = Color.getHSBColor(
         Math.max(0.0F, Math.min(1.0F, 1.0F - Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity2) / 40.0F)) / 2.8333333F, 1.0F, 1.0F
      );
      float amountF7 = (color5.getRGB() >> 16 & 0xFF) / 255.0F;
      float amountF8 = (color5.getRGB() >> 8 & 0xFF) / 255.0F;
      float amountF9 = (color5.getRGB() & 0xFF) / 255.0F;
      int value2 = ZeroDayClient.getIndex();
      float amountF10 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF11 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF12 = (value2 & 0xFF) / 255.0F;
      if (value == 0) {
         GL11.glColor4d(amountF4, amountF5, 0.0, 1.0);
      } else if (value == 1) {
         GL11.glColor4d(0.0, 0.0, 1.0, 0.5);
      } else if (value == 2) {
         GL11.glColor4d(amountF10, amountF11, amountF12, 1.0);
      } else if (value == 3) {
         GL11.glColor4d(1.0, 0.0, 0.0, 0.5);
      } else if (value == 4) {
         GL11.glColor4d(0.0, 1.0, 0.0, 0.5);
      } else if (value == 5) {
         GL11.glColor4d(amountF, amountF2, amountF3, 1.0);
      } else if (value == 6) {
         GL11.glColor4d(1.0, 0.0, 1.0, 1.0);
      } else if (value == 7) {
         GL11.glColor4d(0.0, 0.0, 0.0, 1.0);
      } else if (value == 8) {
         GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
      } else if (value == 36) {
         GL11.glColor4d(amountF10, amountF11, amountF12, 1.0);
      } else if (value == 37) {
         GL11.glColor4d(amountF7, amountF8, 0.0, 1.0);
      }

      double amountD = entity2.lastTickPosX + (entity2.posX - entity2.lastTickPosX) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD2 = entity2.lastTickPosY + (entity2.posY - entity2.lastTickPosY) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD3 = entity2.lastTickPosZ + (entity2.posZ - entity2.lastTickPosZ) * Minecraft.getMinecraft().timer.renderPartialTicks;
      float amountF13 = entity2.prevRotationYaw + (entity2.rotationYaw - entity2.prevRotationYaw) * Minecraft.getMinecraft().timer.renderPartialTicks;
      Minecraft.getMinecraft().getRenderManager();
      double amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      double amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(-amountF13, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      renderOverlay3();
      HudRendererMinecraftUtil.renderFlag2(false);
      GlStateManager.disableAlpha();
      GL11.glColor4d(amountF4, amountF5, 0.0, 0.0);
      double amountD6 = amountD - entity2.width / 2.0F - (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD6 += amountD - RenderManager.renderPosX;
      double amountD7 = amountD2 - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD7 += amountD2 - RenderManager.renderPosY;
      double amountD8 = amountD3 - entity2.width / 2.0F - (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      amountD8 += amountD3 - RenderManager.renderPosZ;
      double amountD9 = amountD + entity2.width / 2.0F + (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD9 += amountD - RenderManager.renderPosX;
      double amountD10 = amountD2 + entity2.height + (0.1) - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD10 += amountD2 - RenderManager.renderPosY;
      double amountD11 = amountD3 + entity2.width / 2.0F + (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      renderAxisAlignedBB2(
         new AxisAlignedBB(amountD6, amountD7, amountD8, amountD9, amountD10, amountD11 + (amountD3 - RenderManager.renderPosZ))
            .contract(0.0018, 0.0018, 0.0018),
         new Color(255, 255, 255, 255).getRGB(),
         false
      );
      HudRendererMinecraftUtil.renderFlag4(false);
      if (value == 0) {
         GL11.glColor4d(amountF4, amountF5, 0.0, 1.0);
      } else if (value == 1) {
         GL11.glColor4d(0.0, 0.0, 1.0, 0.5);
      } else if (value == 2) {
         GL11.glColor4d(amountF10, amountF11, amountF12, 1.0);
      } else if (value == 3) {
         GL11.glColor4d(1.0, 0.0, 0.0, 0.5);
      } else if (value == 4) {
         GL11.glColor4d(0.0, 1.0, 0.0, 0.5);
      } else if (value == 5) {
         GL11.glColor4d(amountF, amountF2, amountF3, 1.0);
      } else if (value == 6) {
         GL11.glColor4d(1.0, 0.0, 1.0, 1.0);
      } else if (value == 7) {
         GL11.glColor4d(0.0, 0.0, 0.0, 1.0);
      } else if (value == 8) {
         GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
      } else if (value == 36) {
         GL11.glColor4d(amountF10, amountF11, amountF12, 1.0);
      } else if (value == 37) {
         GL11.glColor4d(amountF7, amountF8, 0.0, 1.0);
      }

      GL11.glLineWidth(3.0F);
      amountD6 = amountD - entity2.width / 2.0F - (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD6 += amountD - RenderManager.renderPosX;
      amountD7 = amountD2 - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD7 += amountD2 - RenderManager.renderPosY;
      amountD8 = amountD3 - entity2.width / 2.0F - (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      amountD8 += amountD3 - RenderManager.renderPosZ;
      amountD9 = amountD + entity2.width / 2.0F + (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD9 += amountD - RenderManager.renderPosX;
      amountD10 = amountD2 + entity2.height + (0.1) - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD10 += amountD2 - RenderManager.renderPosY;
      amountD11 = amountD3 + entity2.width / 2.0F + (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      RenderGlobal.drawSelectionBoundingBox(
         new AxisAlignedBB(amountD6, amountD7, amountD8, amountD9, amountD10, amountD11 + (amountD3 - RenderManager.renderPosZ))
      );
      HudRendererMinecraftUtil.renderOverlay2();
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(amountF13, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GlStateManager.enableAlpha();
   }

   public static final void renderDistance3(double amountD, double amountD2, float amountF, float amountF2, int value) {
      float amountF3 = (value >> 24 & 0xFF) / 255.0F;
      float amountF4 = (value >> 16 & 0xFF) / 255.0F;
      float amountF5 = (value >> 8 & 0xFF) / 255.0F;
      float amountF6 = (value & 0xFF) / 255.0F;
      GL11.glColor4f(amountF4, amountF5, amountF6, amountF3);
      GL11.glLineWidth(amountF2);
      GL11.glEnable(2848);
      GL11.glBegin(2);

      for (int idx = 0; idx <= 360; idx++) {
         GL11.glVertex2d(
            amountD + Math.sin(idx * (3.141526) / (180.0)) * amountF,
            amountD2 + Math.cos(idx * (3.141526) / (180.0)) * amountF
         );
      }

      GL11.glEnd();
      GL11.glDisable(2848);
   }

   public static final void renderIndex2(int value) {
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GL11.glColor4f(amountF2, amountF3, amountF4, amountF);
   }

   public static final void renderEntity2(Entity entity3, int value) {
      
      
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      int value2 = value;
      float amountF = (value2 >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value2 & 0xFF) / 255.0F;
      GL11.glColor4d(amountF2, amountF3, amountF4, amountF);
      double amountD = entity3.lastTickPosX + (entity3.posX - entity3.lastTickPosX) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD2 = entity3.lastTickPosY + (entity3.posY - entity3.lastTickPosY) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD3 = entity3.lastTickPosZ + (entity3.posZ - entity3.lastTickPosZ) * Minecraft.getMinecraft().timer.renderPartialTicks;
      float amountF5 = entity3.prevRotationYaw + (entity3.rotationYaw - entity3.prevRotationYaw) * Minecraft.getMinecraft().timer.renderPartialTicks;
      Minecraft.getMinecraft().getRenderManager();
      double amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      double amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(-amountF5, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      renderOverlay3();
      double amountD6 = amountD - entity3.width / 2.0F - (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD6 += amountD - RenderManager.renderPosX;
      double amountD7 = amountD2 - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD7 += amountD2 - RenderManager.renderPosY;
      double amountD8 = amountD3 - entity3.width / 2.0F - (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      amountD8 += amountD3 - RenderManager.renderPosZ;
      double amountD9 = amountD + entity3.width / 2.0F + (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD9 += amountD - RenderManager.renderPosX;
      double amountD10 = amountD2 + entity3.height + (0.1) - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD10 += amountD2 - RenderManager.renderPosY;
      double amountD11 = amountD3 + entity3.width / 2.0F + (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      RenderGlobal.drawSelectionBoundingBox(
         new AxisAlignedBB(amountD6, amountD7, amountD8, amountD9, amountD10, amountD11 + (amountD3 - RenderManager.renderPosZ))
      );
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(amountF5, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GlStateManager.enableAlpha();
   }

   public static final void renderEntity3(Entity entity4, int value) {
      
      
      
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      int rgbColor = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0F).getRGB();
      float amountF = (rgbColor >> 16 & 0xFF) / 255.0F;
      float amountF2 = (rgbColor >> 8 & 0xFF) / 255.0F;
      float amountF3 = (rgbColor & 0xFF) / 255.0F;
      Color color6 = Color.getHSBColor(
         Math.max(0.0F, Math.min(1.0F, Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity4) / 60.0F)) / 2.8333333F, 1.0F, 1.0F
      );
      float amountF4 = (color6.getRGB() >> 16 & 0xFF) / 255.0F;
      float amountF5 = (color6.getRGB() >> 8 & 0xFF) / 255.0F;
      float amountF6 = (color6.getRGB() & 0xFF) / 255.0F;
      Color color7 = Color.getHSBColor(
         Math.max(0.0F, Math.min(1.0F, 1.0F - Minecraft.getMinecraft().thePlayer.getDistanceToEntity(entity4) / 40.0F)) / 2.8333333F, 1.0F, 1.0F
      );
      float amountF7 = (color7.getRGB() >> 16 & 0xFF) / 255.0F;
      float amountF8 = (color7.getRGB() >> 8 & 0xFF) / 255.0F;
      float amountF9 = (color7.getRGB() & 0xFF) / 255.0F;
      int value2 = ZeroDayClient.getIndex();
      float amountF10 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF11 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF12 = (value2 & 0xFF) / 255.0F;
      if (value == 0) {
         GL11.glColor4d(amountF4, amountF5, 0.0, 1.0);
      } else if (value == 1) {
         GL11.glColor4d(0.0, 0.0, 1.0, 0.5);
      } else if (value == 2) {
         GL11.glColor4d(amountF10, amountF11, amountF12, 1.0);
      } else if (value == 3) {
         GL11.glColor4d(1.0, 0.0, 0.0, 0.5);
      } else if (value == 4) {
         GL11.glColor4d(0.0, 1.0, 0.0, 0.5);
      } else if (value == 5) {
         GL11.glColor4d(amountF, amountF2, amountF3, 1.0);
      } else if (value == 6) {
         GL11.glColor4d(1.0, 0.0, 1.0, 1.0);
      } else if (value == 7) {
         GL11.glColor4d(0.0, 0.0, 0.0, 1.0);
      } else if (value == 8) {
         GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
      } else if (value == 36) {
         GL11.glColor4d(amountF10, amountF11, amountF12, 1.0);
      } else if (value == 37) {
         GL11.glColor4d(amountF7, amountF8, 0.0, 1.0);
      }

      double amountD = entity4.lastTickPosX + (entity4.posX - entity4.lastTickPosX) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD2 = entity4.lastTickPosY + (entity4.posY - entity4.lastTickPosY) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD3 = entity4.lastTickPosZ + (entity4.posZ - entity4.lastTickPosZ) * Minecraft.getMinecraft().timer.renderPartialTicks;
      float amountF13 = entity4.prevRotationYaw + (entity4.rotationYaw - entity4.prevRotationYaw) * Minecraft.getMinecraft().timer.renderPartialTicks;
      Minecraft.getMinecraft().getRenderManager();
      double amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      double amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(-amountF13, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      renderOverlay3();
      double amountD6 = amountD - entity4.width / 2.0F - (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD6 += amountD - RenderManager.renderPosX;
      double amountD7 = amountD2 - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD7 += amountD2 - RenderManager.renderPosY;
      double amountD8 = amountD3 - entity4.width / 2.0F - (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      amountD8 += amountD3 - RenderManager.renderPosZ;
      double amountD9 = amountD + entity4.width / 2.0F + (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD9 += amountD - RenderManager.renderPosX;
      double amountD10 = amountD2 + entity4.height + (0.1) - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD10 += amountD2 - RenderManager.renderPosY;
      double amountD11 = amountD3 + entity4.width / 2.0F + (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      RenderGlobal.drawSelectionBoundingBox(
         new AxisAlignedBB(amountD6, amountD7, amountD8, amountD9, amountD10, amountD11 + (amountD3 - RenderManager.renderPosZ))
      );
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(amountF13, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GlStateManager.enableAlpha();
   }

   public static final void renderOverlay2() {
      GL11.glEnable(3042);
      GL11.glDisable(2884);
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(1.0F);
   }

   public static final void renderDistance4(double amountD, double amountD2, float amountF, float amountF2, int value, int value2, float amountF3, float amountF4, float amountF5) {
      if (amountF4 > 0.0F) {
         int value3 = Render2DUtil.transformIndex3(transformIndex(value, value2, amountF4 / 360.0F), amountF5);
         renderDistance5(amountD, amountD2 - amountF, 0.5F, Render2DUtil.transformIndex3(value, amountF5), Render2DUtil.transformIndex3(value, amountF5));
         renderDistance5(
            amountD + Math.cos(Math.toRadians(amountF4 + amountF3 * 360.0F - 90.0F + 2.0F)) * amountF,
            amountD2 + Math.sin(Math.toRadians(amountF4 + amountF3 * 360.0F - 90.0F + 2.0F)) * amountF,
            0.5F,
            value3,
            value3
         );
      }

      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      Render2DUtil.a_(amountF3, (float)amountD, (float)amountD2);
      GL11.glScalef(0.1F, 0.1F, 0.1F);
      double amountD3;
      double amountD4;
      float amountF6;
      renderDistance(amountD3 = amountD * (10.0), amountD4 = amountD2 * (10.0), amountF6 = amountF * 10.0F, 0);
      GL11.glLineWidth(amountF2);
      GL11.glEnable(2848);
      GL11.glBegin(3);

      for (int idx = 0; idx <= amountF4; idx++) {
         renderIndex2(Render2DUtil.transformIndex3(transformIndex(value, value2, idx / 360.0F), amountF5));
         GL11.glVertex2d(
            amountD3 - Math.sin(idx * (3.141526) / (180.0)) * amountF6,
            amountD4 + Math.cos(idx * (3.141526) / (180.0)) * amountF6
         );
      }

      GL11.glEnd();
      GL11.glDisable(2848);
      GL11.glScalef(10.0F, 10.0F, 10.0F);
      Render2DUtil.b_(amountF3, (float)amountD3, (float)amountD4);
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(2848);
   }

   public static final void renderBlockPos(BlockPos pos) {
      
      
      
      int rgbColor = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0F).getRGB();
      float amountF = (rgbColor >> 24 & 0xFF) / 255.0F;
      float amountF2 = (rgbColor >> 16 & 0xFF) / 255.0F;
      float amountF3 = (rgbColor >> 8 & 0xFF) / 255.0F;
      float amountF4 = (rgbColor & 0xFF) / 255.0F;
      double posX = pos.getX();
      Minecraft.getMinecraft().getRenderManager();
      double amountD = posX - RenderManager.renderPosX;
      posX = pos.getY();
      Minecraft.getMinecraft().getRenderManager();
      double amountD2 = posX - RenderManager.renderPosY;
      posX = pos.getZ();
      Minecraft.getMinecraft().getRenderManager();
      double amountD3 = posX - RenderManager.renderPosZ;
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glColor4d(0.0, 1.0, 0.0, 0.15000000596046448);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      if (((ChestESP)ZeroDayClient.resolveModule("ChestESP")).solidSetting.getMode().equals("Rainbow")) {
         GL11.glColor4d(amountF2, amountF3, amountF4, 1.0);
      } else if (((ChestESP)ZeroDayClient.resolveModule("ChestESP")).solidSetting.getMode().equals("Solid")) {
         int value = ZeroDayClient.getIndex();
         float amountF5 = (value >> 24 & 0xFF) / 255.0F;
         float amountF6 = (value >> 16 & 0xFF) / 255.0F;
         float amountF7 = (value >> 8 & 0xFF) / 255.0F;
         float amountF8 = (value & 0xFF) / 255.0F;
         GL11.glColor4d(amountF6, amountF7, amountF8, 1.0);
      } else {
         Color color8 = Color.getHSBColor(
            Math.max(
                  0.0F,
                  Math.min(1.0F, (float)(1.0 - Minecraft.getMinecraft().thePlayer.getDistance(pos.getX(), pos.getY(), pos.getZ()) / (40.0)))
               )
               / 2.8333333F,
            1.0F,
            1.0F
         );
         float amountF9 = (color8.getRGB() >> 24 & 0xFF) / 255.0F;
         float amountF10 = (color8.getRGB() >> 16 & 0xFF) / 255.0F;
         float amountF11 = (color8.getRGB() >> 8 & 0xFF) / 255.0F;
         float amountF12 = (color8.getRGB() & 0xFF) / 255.0F;
         GL11.glColor4d(amountF10, amountF11, amountF12, 1.0);
      }

      RenderGlobal.drawSelectionBoundingBox(new AxisAlignedBB(amountD, amountD2, amountD3, amountD + (1.0), amountD2 + (1.0), amountD3 + (1.0)));
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
   }

   public static final void renderDistance5(double amountD, double amountD2, float amountF, int value, int value2) {
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      
      GL11.glScalef(0.1F, 0.1F, 0.1F);
      double amountD3;
      double amountD4;
      float amountF2;
      renderDistance(amountD3 = amountD * (10.0), amountD4 = amountD2 * (10.0), amountF2 = amountF * 10.0F, value2);
      renderDistance3(amountD3, amountD4, amountF2, 1.0F, value);
      GL11.glScalef(10.0F, 10.0F, 10.0F);
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(2848);
   }

   public static final void handleAxisAlignedBB(AxisAlignedBB box4, int value) {
      renderAxisAlignedBB4(box4, value, true);
   }

   public static final void renderDistance6(double amountD, double amountD2, float amountF, float amountF2, int value, int value2, float amountF3, float amountF4, float amountF5) {
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glPushMatrix();
      Render2DUtil.a_(amountF3, (float)amountD, (float)amountD2);
      GL11.glScalef(0.1F, 0.1F, 0.1F);
      double amountD3;
      double amountD4;
      float amountF6;
      renderDistance(amountD3 = amountD * (10.0), amountD4 = amountD2 * (10.0), amountF6 = amountF * 10.0F, 0);
      GL11.glLineWidth(amountF2);
      GL11.glEnable(2848);
      GL11.glBegin(3);

      for (int idx = 0; idx <= amountF4; idx++) {
         if (idx % 9 > 2) {
            GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            renderIndex2(Render2DUtil.transformIndex3(transformIndex(value, value2, idx / 360.0F), amountF5));
         }

         GL11.glVertex2d(
            amountD3 - Math.sin(idx * (3.141526) / (180.0)) * amountF6, amountD4 + Math.cos(idx * (3.141526) / (180.0)) * amountF6
         );
      }

      GL11.glEnd();
      GL11.glDisable(2848);
      GL11.glScalef(10.0F, 10.0F, 10.0F);
      Render2DUtil.b_(amountF3, (float)amountD3, (float)amountD4);
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(2848);
   }

   public static final void handleAxisAlignedBB2(AxisAlignedBB box5, int value) {
      renderAxisAlignedBB3(box5, value, true);
   }

   public static final void renderFlag2(boolean enabled) {
      if (enabled) {
         GL11.glDepthMask(true);
         GL11.glEnable(2929);
      }

      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glEnable(3008);
      GL11.glDisable(2848);
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static final void renderAxisAlignedBB4(AxisAlignedBB box6, int value, boolean enabled) {
      if (box6 != null) {
         renderFlag(enabled);
         renderIndex2(value);
         GL11.glEnable(2881);
         GL11.glBegin(7);
         GL11.glVertex3d(box6.minX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.minX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.minX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.minX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.minZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.maxY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.maxY, box6.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.minX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.minX, box6.minY, box6.maxZ);
         GL11.glEnd();
         GL11.glBegin(7);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.minY, box6.minZ);
         GL11.glVertex3d(box6.minX, box6.minY, box6.maxZ);
         GL11.glVertex3d(box6.maxX, box6.minY, box6.maxZ);
         GL11.glEnd();
         GL11.glDisable(2881);
         renderFlag2(enabled);
      }
   }

   public static final void renderEntity4(Entity entity5, int value) {
      
      
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      int value2 = value;
      float amountF = (value2 >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value2 >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value2 >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value2 & 0xFF) / 255.0F;
      GL11.glColor4d(amountF2, amountF3, amountF4, amountF);
      double amountD = entity5.lastTickPosX + (entity5.posX - entity5.lastTickPosX) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD2 = entity5.lastTickPosY + (entity5.posY - entity5.lastTickPosY) * Minecraft.getMinecraft().timer.renderPartialTicks;
      double amountD3 = entity5.lastTickPosZ + (entity5.posZ - entity5.lastTickPosZ) * Minecraft.getMinecraft().timer.renderPartialTicks;
      float amountF5 = entity5.prevRotationYaw + (entity5.rotationYaw - entity5.prevRotationYaw) * Minecraft.getMinecraft().timer.renderPartialTicks;
      Minecraft.getMinecraft().getRenderManager();
      double amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      double amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(-amountF5, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      renderOverlay3();
      HudRendererMinecraftUtil.renderFlag2(false);
      GlStateManager.disableAlpha();
      GL11.glColor4d(amountF2, amountF3, amountF4, amountF);
      double amountD6 = amountD - entity5.width / 2.0F - (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD6 += amountD - RenderManager.renderPosX;
      double amountD7 = amountD2 - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD7 += amountD2 - RenderManager.renderPosY;
      double amountD8 = amountD3 - entity5.width / 2.0F - (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      amountD8 += amountD3 - RenderManager.renderPosZ;
      double amountD9 = amountD + entity5.width / 2.0F + (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD9 += amountD - RenderManager.renderPosX;
      double amountD10 = amountD2 + entity5.height + (0.1) - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD10 += amountD2 - RenderManager.renderPosY;
      double amountD11 = amountD3 + entity5.width / 2.0F + (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      renderAxisAlignedBB2(
         new AxisAlignedBB(amountD6, amountD7, amountD8, amountD9, amountD10, amountD11 + (amountD3 - RenderManager.renderPosZ))
            .contract(0.0018, 0.0018, 0.0018),
         new Color(255, 255, 255, 255).getRGB(),
         false
      );
      HudRendererMinecraftUtil.renderFlag4(false);
      GL11.glColor4d(amountF2, amountF3, amountF4, amountF);
      GL11.glLineWidth(3.0F);
      amountD6 = amountD - entity5.width / 2.0F - (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD6 += amountD - RenderManager.renderPosX;
      amountD7 = amountD2 - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD7 += amountD2 - RenderManager.renderPosY;
      amountD8 = amountD3 - entity5.width / 2.0F - (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      amountD8 += amountD3 - RenderManager.renderPosZ;
      amountD9 = amountD + entity5.width / 2.0F + (0.05) - amountD;
      Minecraft.getMinecraft().getRenderManager();
      amountD9 += amountD - RenderManager.renderPosX;
      amountD10 = amountD2 + entity5.height + (0.1) - amountD2;
      Minecraft.getMinecraft().getRenderManager();
      amountD10 += amountD2 - RenderManager.renderPosY;
      amountD11 = amountD3 + entity5.width / 2.0F + (0.05) - amountD3;
      Minecraft.getMinecraft().getRenderManager();
      RenderGlobal.drawSelectionBoundingBox(
         new AxisAlignedBB(amountD6, amountD7, amountD8, amountD9, amountD10, amountD11 + (amountD3 - RenderManager.renderPosZ))
      );
      HudRendererMinecraftUtil.renderOverlay2();
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = amountD - RenderManager.renderPosX;
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = amountD2 - RenderManager.renderPosY;
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, amountD3 - RenderManager.renderPosZ);
      GlStateManager.rotate(amountF5, 0.0F, 1.0F, 0.0F);
      Minecraft.getMinecraft().getRenderManager();
      amountD4 = -(amountD - RenderManager.renderPosX);
      Minecraft.getMinecraft().getRenderManager();
      amountD5 = -(amountD2 - RenderManager.renderPosY);
      Minecraft.getMinecraft().getRenderManager();
      GlStateManager.translate(amountD4, amountD5, -(amountD3 - RenderManager.renderPosZ));
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GlStateManager.enableAlpha();
   }

   public static final void renderOverlay3() {
      GL11.glEnable(3042);
      GL11.glDisable(2896);
      GL11.glDisable(2929);
      GL11.glEnable(2848);
      GL11.glDisable(3553);
      GL11.glHint(3154, 4354);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(32925);
      GL11.glEnable(32926);
      GL11.glShadeModel(7425);
   }

   public static final void renderBlockPos2(BlockPos pos2, Xray$StateType stateType) {
      
      
      int rgbColor = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0F).getRGB();
      float amountF = (rgbColor >> 24 & 0xFF) / 255.0F;
      float amountF2 = (rgbColor >> 16 & 0xFF) / 255.0F;
      float amountF3 = (rgbColor >> 8 & 0xFF) / 255.0F;
      float amountF4 = (rgbColor & 0xFF) / 255.0F;
      double posX = pos2.getX();
      Minecraft.getMinecraft().getRenderManager();
      double amountD = posX - RenderManager.renderPosX;
      posX = pos2.getY();
      Minecraft.getMinecraft().getRenderManager();
      double amountD2 = posX - RenderManager.renderPosY;
      posX = pos2.getZ();
      Minecraft.getMinecraft().getRenderManager();
      double amountD3 = posX - RenderManager.renderPosZ;
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(3042);
      GL11.glLineWidth(2.0F);
      GL11.glColor4d(0.0, 1.0, 0.0, 0.15000000596046448);
      GL11.glDisable(3553);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      if (stateType == Xray$StateType.COAL_ORE) {
         GL11.glColor4d(0.0, 0.0, 0.0, 1.0);
      }

      if (stateType == Xray$StateType.DIAMOND_ORE) {
         GL11.glColor4d(0.0, 0.75, 1.0, 1.0);
      }

      if (stateType == Xray$StateType.EMERALD_ORE) {
         GL11.glColor4d(0.0, 1.0, 0.25, 1.0);
      }

      if (stateType == Xray$StateType.GOLD_ORE) {
         GL11.glColor4d(1.0, 0.75, 0.0, 1.0);
      }

      if (stateType == Xray$StateType.IRON_ORE) {
         GL11.glColor4d(0.75, 0.75, 0.75, 1.0);
      }

      if (stateType == Xray$StateType.LAPIS_ORE) {
         GL11.glColor4d(0.0, 0.0, 1.0, 1.0);
      }

      if (stateType == Xray$StateType.REDSTONE_ORE) {
         GL11.glColor4d(1.0, 0.0, 0.0, 1.0);
      }

      if (stateType == Xray$StateType.BED) {
         GL11.glColor4d(0.9686, 0.239, 0.239, 1.0);
      }

      if (stateType == Xray$StateType.BEACON) {
         GL11.glColor4d(0.282, 0.847, 0.94, 1.0);
      }

      if (stateType == Xray$StateType.EGG) {
         GL11.glColor4d(0.67, 0.0, 0.86, 1.0);
      }

      if (stateType == Xray$StateType.CAKE) {
         GL11.glColor4d(1.0, 0.41, 0.53, 1.0);
      }

      if (stateType == Xray$StateType.HEAD) {
         GL11.glColor4d(0.9, 0.4, 0.0, 1.0);
      }

      RenderGlobal.drawSelectionBoundingBox(new AxisAlignedBB(amountD, amountD2, amountD3, amountD + (1.0), amountD2 + (1.0), amountD3 + (1.0)));
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
   }
}
