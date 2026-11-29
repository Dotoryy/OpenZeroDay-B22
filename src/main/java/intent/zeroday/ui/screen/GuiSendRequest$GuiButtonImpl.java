package intent.zeroday.ui.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;

// $VF: synthetic class
public class GuiSendRequest$GuiButtonImpl extends GuiButton {
   transient GuiSendRequest guiSendRequest2;
   public transient GuiSendRequest$StateType stateType;

   @Override
   public void drawButton(Minecraft mcClient, int value, int value2) {
      
      
      
      
      
      GuiSendRequest$GuiButtonImpl guiButtonImpl = this;
      if (GuiSendRequest.resolveGuiSendRequestStateType(this.guiSendRequest2) == this.stateType) {
            processInt14(this.xPosition - 2, this.yPosition - 2, this.xPosition + this.width + 2, this.yPosition + this.height + 2, -16744704);
         }

         super.drawButton(mcClient, value, value2);
         GlStateManager.color(1.0F, 1.0F, 1.0F);
         mcClient.getTextureManager().bindTexture(GuiSendRequest.getResourceLocation());
         guiButtonImpl = this;

      guiButtonImpl.drawTexturedModalRect(this.xPosition + 2, this.yPosition + 2, this.stateType.offsetPx, this.stateType.offsetPx2, 16, 16);
   }

   public GuiSendRequest$GuiButtonImpl(GuiSendRequest guiSendRequest, int posX, int posY, int posZ, GuiSendRequest$StateType stateType2) {
      super(posX, posY, posZ, 20, 20, "");
      this.guiSendRequest2 = guiSendRequest;
      
      this.stateType = stateType2;
   }
}
