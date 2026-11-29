package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;

public final class GuiButtonDownloadShaders extends GuiButton {
   

   

   public GuiButtonDownloadShaders(int posX, int posY, int posZ) {
      super(posX, posY, posZ, 22, 20, "");
   }

   @Override
   public void drawButton(Minecraft mcClient, int value, int value2) {
      
      
      
      
      
      GuiButtonDownloadShaders guiButtonDownloadShaders = this;
      if (!this.visible) {
            return;
         }

         guiButtonDownloadShaders = this;

      guiButtonDownloadShaders.drawButton(mcClient, value, value2);
      ResourceLocation resourceLocation = new ResourceLocation("optifine/textures/icons.png");
      mcClient.getTextureManager().bindTexture(resourceLocation);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.drawTexturedModalRect(this.xPosition + 3, this.yPosition + 2, 0, 0, 16, 16);
   }

   
}
