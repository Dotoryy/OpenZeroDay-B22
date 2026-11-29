package intent.zeroday.util.module;
import intent.zeroday.ui.component.GuiBackCreatingUtil;
import intent.zeroday.ui.component.GuiModernRainbowUtil;
import intent.zeroday.ui.component.GuiZeroGuiZero;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.render.ChestESP;
import intent.zeroday.module.impl.render.ESP;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.BlockPos;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;

public final class ChestESPUtil {
   public static ESP esP;

   public static final void renderEntityLivingBase(EntityLivingBase living) {
      
      
      
      
      int value = ZeroDayClient.getIndex();
      float amountF = (value >> 16 & 0xFF) / 255.0F;
      float amountF2 = (value >> 8 & 0xFF) / 255.0F;
      float amountF3 = (value & 0xFF) / 255.0F;
      int rgbColor = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0F).getRGB();
      float amountF4 = (rgbColor >> 24 & 0xFF) / 255.0F;
      float amountF5 = (rgbColor >> 16 & 0xFF) / 255.0F;
      float amountF6 = (rgbColor >> 8 & 0xFF) / 255.0F;
      float amountF7 = (rgbColor & 0xFF) / 255.0F;
      Color color = Color.getHSBColor(
         Math.max(0.0F, Math.min(1.0F, Minecraft.getMinecraft().thePlayer.getDistanceToEntity(living) / 60.0F)) / 2.8333333F, 1.0F, 1.0F
      );
      float amountF8 = (color.getRGB() >> 16 & 0xFF) / 255.0F;
      float amountF9 = (color.getRGB() >> 8 & 0xFF) / 255.0F;
      float amountF10 = (color.getRGB() & 0xFF) / 255.0F;
      
      
      
      float amountF11 = 0.0F;
      float amountF12 = 1.0F;
      float amountF13 = 1.0F;
      float amountF14 = 1.0F;
      float amountF15 = 0.5F;
      float amountF16 = 0.0F;
      if (living.isInvisible() && GuiZeroGuiZero.canAcceptString(living.getName())) {
         GL11.glColor3f(amountF14, amountF15, amountF16);
      } else if (GuiZeroGuiZero.canAcceptString(living.getName())) {
         GL11.glColor3f(amountF11, amountF13, amountF12);
      } else {
         if (esP == null) {
            esP = ZeroDayClient.computeObjectFromClass(ESP.class);
         }

         GuiBackCreatingUtil.renderIndex(esP.resolveIndex(living, 0));
      }
   }

   public static final void updateState() {
      Framebuffer framebuffer = Minecraft.getMinecraft().getFramebuffer();
      if (framebuffer != null && framebuffer.depthBuffer > -1) {
         updateFramebuffer(framebuffer);
         framebuffer.depthBuffer = -1;
      }
   }

   public static final void renderEntityLivingBase2(EntityLivingBase living2) {
      
      
      int rgbColor = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0F).getRGB();
      float amountF = (rgbColor >> 24 & 0xFF) / 255.0F;
      float amountF2 = (rgbColor >> 16 & 0xFF) / 255.0F;
      float amountF3 = (rgbColor >> 8 & 0xFF) / 255.0F;
      float amountF4 = (rgbColor & 0xFF) / 255.0F;
      if (living2 == null) {
         GL11.glColor3f(1.0F, 0.5F, 0.0F);
      } else {
         renderEntityLivingBase(living2);
      }

      GL11.glDepthMask(false);
      GL11.glDisable(2929);
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
   }

   public static final void renderOverlay() {
      GL11.glStencilFunc(514, 1, 15);
      GL11.glStencilOp(7680, 7680, 7680);
      GL11.glPolygonMode(1032, 6913);
   }

   public static final void renderBoolean(Boolean booleanVal, BlockPos pos) {
      
      
      int rgbColor = GuiModernRainbowUtil.resolveColor5(40000000L, 1.0F).getRGB();
      float amountF = (rgbColor >> 24 & 0xFF) / 255.0F;
      
      float amountF2 = (rgbColor >> 16 & 0xFF) / 255.0F;
      float amountF3 = (rgbColor >> 8 & 0xFF) / 255.0F;
      float amountF4 = (rgbColor & 0xFF) / 255.0F;
      if (((ChestESP)ZeroDayClient.resolveModule("ChestESP")).solidSetting.getMode().equals("Rainbow")) {
         GL11.glColor3f(amountF2, amountF3, amountF4);
      } else if (((ChestESP)ZeroDayClient.resolveModule("ChestESP")).solidSetting.getMode().equals("Solid")) {
         int value = ZeroDayClient.getIndex();
         float amountF5 = (value >> 24 & 0xFF) / 255.0F;
         float amountF6 = (value >> 16 & 0xFF) / 255.0F;
         float amountF7 = (value >> 8 & 0xFF) / 255.0F;
         float amountF8 = (value & 0xFF) / 255.0F;
         GL11.glColor3f(amountF6, amountF7, amountF8);
      } else if (((ChestESP)ZeroDayClient.resolveModule("ChestESP")).solidSetting.getMode().equals("Distance")) {
         Color color2 = Color.getHSBColor(
            Math.max(
                  0.0F,
                  Math.min(1.0F, (float)(1.0 - Minecraft.getMinecraft().thePlayer.getDistance(pos.getX(), pos.getY(), pos.getZ()) / (40.0)))
               )
               / 2.8333333F,
            1.0F,
            1.0F
         );
         float amountF9 = (color2.getRGB() >> 24 & 0xFF) / 255.0F;
         float amountF10 = (color2.getRGB() >> 16 & 0xFF) / 255.0F;
         float amountF11 = (color2.getRGB() >> 8 & 0xFF) / 255.0F;
         float amountF12 = (color2.getRGB() & 0xFF) / 255.0F;
         GL11.glColor3f(amountF10, amountF11, amountF12);
      }

      GL11.glDepthMask(false);
      GL11.glDisable(2929);
      GL11.glEnable(10754);
      GL11.glPolygonOffset(1.0F, -2000000.0F);
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
   }

   public static final void renderOverlay2() {
      GL11.glStencilFunc(512, 0, 15);
      GL11.glStencilOp(7681, 7681, 7681);
      GL11.glPolygonMode(1032, 6914);
   }

   public static final void renderOverlay3() {
      updateState();
      GL11.glPushAttrib(1048575);
      GL11.glDisable(3008);
      GL11.glDisable(3553);
      GL11.glDisable(2896);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(3.0F);
      GL11.glEnable(2848);
      GL11.glEnable(2960);
      GL11.glClear(1024);
      GL11.glClearStencil(15);
      GL11.glStencilFunc(512, 1, 15);
      GL11.glStencilOp(7681, 7681, 7681);
      GL11.glPolygonMode(1032, 6913);
   }

   public static final void renderOverlay4() {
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

   public static final void updateFramebuffer(Framebuffer framebuffer2) {
      EXTFramebufferObject.glDeleteRenderbuffersEXT(framebuffer2.depthBuffer);
      int value = EXTFramebufferObject.glGenRenderbuffersEXT();
      EXTFramebufferObject.glBindRenderbufferEXT(36161, value);
      EXTFramebufferObject.glRenderbufferStorageEXT(36161, 34041, Minecraft.getMinecraft().displayWidth, Minecraft.getMinecraft().displayHeight);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36128, 36161, value);
      EXTFramebufferObject.glFramebufferRenderbufferEXT(36160, 36096, 36161, value);
   }

   public static final void renderColor(Color color3) {
      GL11.glColor4d(color3.getRed() / 255.0F, color3.getGreen() / 255.0F, color3.getBlue() / 255.0F, color3.getAlpha() / 255.0F);
   }

   public static final void renderOverlay5() {
      
      
      int value = ZeroDayClient.getIndex();
      float amountF = (value >> 24 & 0xFF) / 255.0F;
      float amountF2 = (value >> 16 & 0xFF) / 255.0F;
      float amountF3 = (value >> 8 & 0xFF) / 255.0F;
      float amountF4 = (value & 0xFF) / 255.0F;
      GL11.glColor3f(amountF2, amountF3, amountF4);
      GL11.glDepthMask(false);
      GL11.glDisable(2929);
      OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0F, 240.0F);
   }
}
