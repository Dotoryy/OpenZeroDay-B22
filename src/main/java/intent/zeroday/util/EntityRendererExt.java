package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class EntityRendererExt {
   private static int count;
   private static ResourceLocation resourceLocation;
   
   private static int count2;
   private static int shaderGroup2;
   private static ShaderGroup shaderGroup;
   
   private static Minecraft minecraft;
   
   private static Framebuffer framebuffer;

   public static final void renderAngle(float left, float top, float right, float bottom, float amountF, float amountF2, float amountF3, float amountF4) {
      
      
      
      
      ScaledResolution scaledRes = new ScaledResolution(minecraft);
      int scaleFactor = scaledRes.getScaleFactor();
      int scaledWidth = scaledRes.getScaledWidth();
      int scaledHeight = scaledRes.getScaledHeight();
      if (shaderGroup2 != scaleFactor || count2 != scaledWidth || count != scaledHeight || framebuffer == null || shaderGroup == null) {
         updateState();
      }

      shaderGroup2 = scaleFactor;
      count2 = scaledWidth;
      count = scaledHeight;
      if (OpenGlHelper.isFramebufferEnabled()) {
         handleAngle(amountF, 1.0F, 0.0F, amountF4);
         shaderGroup.processFloat(minecraft.timer.renderPartialTicks);
      }
   }

   public static final void renderIndex(int left, int top, int right, int bottom, float amountF) {
      
      
      
      
      
      
      ScaledResolution scaledRes2 = new ScaledResolution(minecraft);
      int scaleFactor = scaledRes2.getScaleFactor();
      int scaledWidth = scaledRes2.getScaledWidth();
      int scaledHeight;
         label34: {
            scaledHeight = scaledRes2.getScaledHeight();
            int value = scaleFactor;
            int value2 = shaderGroup2;
            if (value2 == value) {
               int value3 = scaledWidth;
               int value4 = count2;
               if (value4 == value3 && count == scaledHeight && framebuffer != null && shaderGroup != null) {
                  break label34;
               }
            }

            updateState();
         }

         shaderGroup2 = scaleFactor;
         count2 = scaledWidth;
         count = scaledHeight;
         boolean framebufferEnabled = OpenGlHelper.isFramebufferEnabled();
         if (framebufferEnabled) {
            framebuffer.framebufferClear();
            GL11.glScissor(left * scaleFactor, minecraft.displayHeight - top * scaleFactor - bottom * scaleFactor, right * scaleFactor, bottom * scaleFactor);
            GL11.glEnable(3089);
            handleAngle2(amountF, 1.0F, 0.0F);
            framebuffer.bindFramebuffer(true);
            shaderGroup.loadShaderGroup(minecraft.timer.renderPartialTicks);
            minecraft.getFramebuffer().bindFramebuffer(true);
            GL11.glDisable(3089);
            GlStateManager.enableBlend();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            GlStateManager.disableBlend();
            GL11.glScalef(scaleFactor, scaleFactor, 0.0F);
            RenderHelper.enableGUIStandardItemLighting();
         }
   }

   public static final void renderAngle2(float left, float top, float right, float bottom, float amountF, float amountF2, float amountF3) {
      
      
      
      
      ScaledResolution scaledRes3 = new ScaledResolution(minecraft);
      int scaleFactor = scaledRes3.getScaleFactor();
      int scaledWidth = scaledRes3.getScaledWidth();
      int scaledHeight = scaledRes3.getScaledHeight();
      if (shaderGroup2 != scaleFactor || count2 != scaledWidth || count != scaledHeight || framebuffer == null || shaderGroup == null) {
         updateState();
      }

      shaderGroup2 = scaleFactor;
      count2 = scaledWidth;
      count = scaledHeight;
      if (OpenGlHelper.isFramebufferEnabled()) {
         handleAngle2(amountF, 1.0F, 0.0F);
         shaderGroup.loadShaderGroupNoClear(minecraft.timer.renderPartialTicks);
      }
   }

   public static final void renderIndex2(int left, int top, int right, int bottom, float amountF, float amountF2, float amountF3) {
      
      
      
      
      ScaledResolution scaledRes4 = new ScaledResolution(minecraft);
      int scaleFactor = scaledRes4.getScaleFactor();
      int scaledWidth = scaledRes4.getScaledWidth();
      int scaledHeight = scaledRes4.getScaledHeight();
      if (shaderGroup2 != scaleFactor || count2 != scaledWidth || count != scaledHeight || framebuffer == null || shaderGroup == null) {
         updateState();
      }

      shaderGroup2 = scaleFactor;
      count2 = scaledWidth;
      count = scaledHeight;
      if (OpenGlHelper.isFramebufferEnabled()) {
         GL11.glScissor(left * scaleFactor, minecraft.displayHeight - top * scaleFactor - bottom * scaleFactor, right * scaleFactor, bottom * scaleFactor);
         GL11.glEnable(3089);
         handleAngle2(amountF, amountF2, amountF3);
         framebuffer.bindFramebuffer(true);
         shaderGroup.loadShaderGroup(minecraft.timer.renderPartialTicks);
         minecraft.getFramebuffer().bindFramebuffer(true);
         GL11.glDisable(3089);
      }
   }

   

   static {
      minecraft = Minecraft.getMinecraft();
      resourceLocation = new ResourceLocation("shaders/post/blur.json");
   }




   private static final void handleAngle(float amountF, float amountF2, float amountF3, float amountF4) {
      
      shaderGroup.getListShaders().get(0).getShaderManager().getShaderUniform("Radius").set(amountF);
      shaderGroup.getListShaders().get(1).getShaderManager().getShaderUniform("Radius").set(amountF);
      shaderGroup.getListShaders().get(0).getShaderManager().getShaderUniform("Opacity").set(amountF4);
      shaderGroup.getListShaders().get(1).getShaderManager().getShaderUniform("Opacity").set(amountF4);
      shaderGroup.getListShaders().get(0).getShaderManager().getShaderUniform("BlurDir").set(amountF2, amountF3);
      shaderGroup.getListShaders().get(1).getShaderManager().getShaderUniform("BlurDir").set(amountF3, amountF2);
   }

   public static final void renderIndex3(int left, int top, int right, int bottom, float amountF, float amountF2, float amountF3) {
      
      
      
      
      
      ScaledResolution scaledRes5 = new ScaledResolution(minecraft);
      int scaleFactor = scaledRes5.getScaleFactor();
      int scaledWidth = scaledRes5.getScaledWidth();
      int scaledHeight = scaledRes5.getScaledHeight();
      if (shaderGroup2 != scaleFactor || count2 != scaledWidth || count != scaledHeight || framebuffer == null || shaderGroup == null) {
         updateState();
      }

      shaderGroup2 = scaleFactor;
      count2 = scaledWidth;
      count = scaledHeight;
      if (OpenGlHelper.isFramebufferEnabled()) {
         framebuffer.framebufferClear();
         GL11.glScissor(left * scaleFactor, minecraft.displayHeight - top * scaleFactor - bottom * scaleFactor, right * scaleFactor, bottom * scaleFactor);
         GL11.glEnable(3089);
         handleAngle2(amountF, amountF2, amountF3);
         framebuffer.bindFramebuffer(true);
         shaderGroup.loadShaderGroup(minecraft.timer.renderPartialTicks);
         minecraft.getFramebuffer().bindFramebuffer(true);
         GL11.glDisable(3089);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
         GlStateManager.disableBlend();
         GL11.glScalef(scaleFactor, scaleFactor, 0.0F);
      }
   }

   public static final void updateState() {
      
      
      
      

      try {
         shaderGroup = new ShaderGroup(
            minecraft.getTextureManager(), minecraft.getResourceManager(), minecraft.getFramebuffer(), resourceLocation
         );
         shaderGroup.createBindFramebuffers(minecraft.displayWidth, minecraft.displayHeight);
         framebuffer = new Framebuffer(minecraft.displayWidth, minecraft.displayHeight, true);
         framebuffer.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
      } catch (Exception ex) {
         ex.printStackTrace();
      }
   }

   

   private static final void handleAngle2(float amountF, float amountF2, float amountF3) {
      
      shaderGroup.getListShaders().get(0).getShaderManager().getShaderUniform("Radius").set(amountF);
      shaderGroup.getListShaders().get(1).getShaderManager().getShaderUniform("Radius").set(amountF);
      shaderGroup.getListShaders().get(0).getShaderManager().getShaderUniform("BlurDir").set(amountF2, amountF3);
      shaderGroup.getListShaders().get(1).getShaderManager().getShaderUniform("BlurDir").set(amountF3, amountF2);
   }

   public static final void renderIndex4(int left, int top, int right, int bottom, float amountF) {
      
      
      
      
      ScaledResolution scaledRes6 = new ScaledResolution(minecraft);
      int scaleFactor = scaledRes6.getScaleFactor();
      int scaledWidth = scaledRes6.getScaledWidth();
      int scaledHeight = scaledRes6.getScaledHeight();
      if (shaderGroup2 != scaleFactor || count2 != scaledWidth || count != scaledHeight || framebuffer == null || shaderGroup == null) {
         updateState();
      }

      shaderGroup2 = scaleFactor;
      count2 = scaledWidth;
      count = scaledHeight;
      if (OpenGlHelper.isFramebufferEnabled()) {
         GL11.glScissor(left * scaleFactor, minecraft.displayHeight - top * scaleFactor - bottom * scaleFactor, right * scaleFactor, bottom * scaleFactor);
         GL11.glEnable(3089);
         handleAngle2(amountF, 1.0F, 0.0F);
         framebuffer.bindFramebuffer(true);
         shaderGroup.loadShaderGroup(minecraft.timer.renderPartialTicks);
         minecraft.getFramebuffer().bindFramebuffer(true);
         GL11.glDisable(3089);
      }
   }

   public static final void renderAngle3(float amountF) {
      
      
      
      
      ScaledResolution scaledRes7 = new ScaledResolution(minecraft);
      int scaleFactor = scaledRes7.getScaleFactor();
      int scaledWidth = scaledRes7.getScaledWidth();
      int scaledHeight = scaledRes7.getScaledHeight();
      if (shaderGroup2 != scaleFactor || count2 != scaledWidth || count != scaledHeight || framebuffer == null || shaderGroup == null) {
         updateState();
      }

      shaderGroup2 = scaleFactor;
      count2 = scaledWidth;
      count = scaledHeight;
      if (OpenGlHelper.isFramebufferEnabled()) {
         handleAngle2(amountF, 0.0F, 1.0F);
         framebuffer.bindFramebuffer(true);
         shaderGroup.loadShaderGroup(minecraft.timer.renderPartialTicks);
         minecraft.getFramebuffer().bindFramebuffer(true);
      }
   }
}
