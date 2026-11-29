package intent.zeroday.ui.component;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public final class GuiCustomFramebufferHelper {
   public transient Framebuffer framebuffer;

   public void updateState() {
      label17: {
         
         
         
         ScaledResolution scaledRes = new ScaledResolution(Minecraft.getMinecraft());
         
         int value = scaledRes.getScaledWidth() * scaledRes.getScaleFactor();
         int value2 = scaledRes.getScaledHeight() * scaledRes.getScaleFactor();
         Framebuffer framebuffer2 = this.framebuffer;
         if (this.framebuffer != null && value == this.framebuffer.framebufferWidth && value2 == this.framebuffer.framebufferHeight) {
               break label17;
            }

            this.framebuffer = new Framebuffer(value, value2, true);
            framebuffer2 = this.framebuffer;

         framebuffer2.setFramebufferColor(0.0F, 0.0F, 0.0F, 0.0F);
      }

      this.framebuffer.framebufferClear();
      this.framebuffer.bindFramebuffer(true);
   }

   public void updateState2() {
      this.framebuffer.unbindFramebuffer();
      Minecraft.getMinecraft().getFramebuffer().bindFramebuffer(true);
   }

   public void renderOverlay() {
      
      
      ScaledResolution scaledRes2 = new ScaledResolution(Minecraft.getMinecraft());
      GL11.glEnable(3008);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      this.framebuffer.framebufferRenderExtAlpha(scaledRes2.getScaledWidth() * scaledRes2.getScaleFactor(), scaledRes2.getScaledHeight() * scaledRes2.getScaleFactor(), false);
      Minecraft.getMinecraft().entityRenderer.setupOverlayRendering();
      GL11.glDisable(3042);
   }
}
