package intent.zeroday.ui.component;

import intent.zeroday.ui.font.CustomFontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public final class HudRendererMinecraftUtil {
   public static int offsetPx;
   public static Minecraft minecraft = Minecraft.getMinecraft();

   public static final void handleFramebuffer(Framebuffer framebuffer, int value) {
      EXTFramebufferObject.glDeleteRenderbuffersEXT(framebuffer.depthBuffer + value);
      int value2 = EXTFramebufferObject.glGenRenderbuffersEXT();
      EXTFramebufferObject.glBindRenderbufferEXT(36161, value2);
      EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, Minecraft.getMinecraft().displayWidth, Minecraft.getMinecraft().displayHeight);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, value2);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, value2);
   }

   public static final void renderFlag(boolean enabled, int value) {
      
      renderOverlay();
      GL11.glClearStencil(0);
      GL11.glClear(1024);
      GL11.glEnable(2960);
      
      GL11.glStencilFunc(519, value, 65535);
      GL11.glStencilOp(7680, 7680, 7681);
      boolean enabled2 = enabled;
      if (enabled) {
            return;
         }

         enabled2 = false;

      GlStateManager.colorMask(enabled2, false, false, false);
   }

   public static final void renderOverlay() {
      Framebuffer framebuffer2 = minecraft.getFramebuffer();
      if (framebuffer2 != null && framebuffer2.depthBuffer > -1) {
         updateFramebuffer(framebuffer2);
         framebuffer2.depthBuffer = -1;
      }
   }

   public static final void renderIndex(int value) {
      GL11.glStencilFunc(519, value, 65535);
      GL11.glDisable(2960);
   }

   public static final void updateFramebuffer(Framebuffer framebuffer3) {
      EXTFramebufferObject.glDeleteRenderbuffersEXT(framebuffer3.depthBuffer);
      int value = EXTFramebufferObject.glGenRenderbuffersEXT();
      EXTFramebufferObject.glBindRenderbufferEXT(36161, value);
      EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, Minecraft.getMinecraft().displayWidth, Minecraft.getMinecraft().displayHeight);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, value);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, value);
   }

   public static final void renderFlag2(boolean enabled) {
      renderOverlay();
      GL11.glClearStencil(0);
      GL11.glClear(1024);
      GL11.glEnable(2960);
      
      GL11.glStencilFunc(519, 1, 65535);
      GL11.glStencilOp(7680, 7680, 7681);
      
      boolean enabled2 = enabled;
      if (enabled) {
            return;
         }

         enabled2 = false;

      GlStateManager.colorMask(enabled2, false, false, false);
   }

   public static final void renderIndex2(int value) {
      Framebuffer framebuffer4 = minecraft.getFramebuffer();
      if (framebuffer4 != null && framebuffer4.depthBuffer > -1) {
         handleFramebuffer(framebuffer4, value);
         framebuffer4.depthBuffer = -1;
      }
   }

   public static final void renderFlag3(boolean enabled, int value) {
      
      byte byteData = ((byte) ((enabled) ? 1 : 0));
      byteData = (byte)(((enabled) ? 1 : 0) != 0 ? 514 : 517);

      GL11.glStencilFunc(byteData, value, 65535);
      GL11.glStencilOp(7680, 7680, 7681);
      GlStateManager.colorMask(true, true, true, true);
   }

   public static final void renderCustomFontRenderer(
      CustomFontRenderer font2, String str, float amountF, float amountF2, int value, String str2, float left, float top, float right, float bottom
   ) {
      
      
      
      
      
      
      font2.resolveIndex9(str, amountF, amountF2 - 2.5F, value);
      renderFlag2(false);
      GL11.glEnable(3008);
      GL11.glAlphaFunc(516, 0.0F);
      font2.resolveIndex10(str, amountF, amountF2, -1);
      GL11.glAlphaFunc(516, 0.0F);
      renderFlag4(true);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 0.1F);
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation(str2));
      Gui.processDouble10(amountF - left, amountF2 - top, 0.0, 0.0, right, bottom, right, bottom);
      renderOverlay2();
      renderFlag2(false);
      GL11.glEnable(3008);
      GL11.glAlphaFunc(516, 0.15F);
      font2.resolveIndex10(str, amountF, amountF2, -1);
      GL11.glAlphaFunc(516, 0.0F);
      renderFlag4(true);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 0.2F);
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation(str2));
      Gui.processDouble10(amountF - left, amountF2 - top, 0.0, 0.0, right, bottom, right, bottom);
      renderOverlay2();
      renderFlag2(false);
      GL11.glEnable(3008);
      GL11.glAlphaFunc(516, 0.2F);
      font2.resolveIndex10(str, amountF, amountF2, -1);
      GL11.glAlphaFunc(516, 0.0F);
      renderFlag4(true);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 0.3F);
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation(str2));
      Gui.processDouble10(amountF - left, amountF2 - top, 0.0, 0.0, right, bottom, right, bottom);
      renderOverlay2();
      renderFlag2(false);
      GL11.glEnable(3008);
      GL11.glAlphaFunc(516, 0.3F);
      font2.resolveIndex10(str, amountF, amountF2, -1);
      GL11.glAlphaFunc(516, 0.0F);
      renderFlag4(true);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 0.4F);
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation(str2));
      Gui.processDouble10(amountF - left, amountF2 - top, 0.0, 0.0, right, bottom, right, bottom);
      renderOverlay2();
      renderFlag2(false);
      GL11.glEnable(3008);
      GL11.glAlphaFunc(516, 0.7F);
      font2.resolveIndex10(str, amountF, amountF2, -1);
      GL11.glAlphaFunc(516, 0.0F);
      renderFlag4(true);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 0.7F);
      Minecraft.getMinecraft().getTextureManager().bindTexture(new ResourceLocation(str2));
      Gui.processDouble10(amountF - left, amountF2 - top, 0.0, 0.0, right, bottom, right, bottom);
      renderOverlay2();
   }

   public static final void renderOverlay2() {
      GL11.glDisable(2960);
   }

   public static final void renderFlag4(boolean enabled) {
      GL11.glStencilFunc(enabled ? 514 : 517, 1, 65535);
      GL11.glStencilOp(7680, 7680, 7681);
      GlStateManager.colorMask(true, true, true, true);
   }
}
