package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderGlobal;

public final class RearViewRenderGlobal {
   public transient RenderGlobal renderGlobal;
   public transient RenderGlobal renderGlobal2;
   public transient boolean hasFancyGraphics;
   public transient int ambientOcclusion;
   public transient Minecraft minecraft;

   public void resetState() {
      if (this.renderGlobal2 != null) {
         this.minecraft.renderGlobal = this.renderGlobal2;
      }

      this.renderGlobal2 = null;
   }

   public void renderOverlay() {
      
      
      
      
      if (this.renderGlobal2 == null) {
         this.renderGlobal2 = this.minecraft.renderGlobal;
      }

      if (this.renderGlobal2.theWorld != this.renderGlobal.theWorld) {
         this.renderGlobal.setWorldAndLoadRenderers(this.renderGlobal2.theWorld);
         this.resetState2();
      } else if (this.isActive()) {
         this.renderGlobal.loadRenderers();
         this.resetState2();
      }

      this.minecraft.renderGlobal = this.renderGlobal;
   }

   public RearViewRenderGlobal() {
      
      
      this.minecraft = Minecraft.getMinecraft();
      this.renderGlobal = new RenderGlobal(this.minecraft);
      this.renderGlobal2 = null;
   }

   public boolean isActive() {
      return this.hasFancyGraphics != this.minecraft.gameSettings.fancyGraphics || this.ambientOcclusion != this.minecraft.gameSettings.ambientOcclusion;
   }

   public void resetState2() {
      this.hasFancyGraphics = this.minecraft.gameSettings.fancyGraphics;
      this.ambientOcclusion = this.minecraft.gameSettings.ambientOcclusion;
   }
}
