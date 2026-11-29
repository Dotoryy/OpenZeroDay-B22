package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.MathHelper;

public final class GuiUserGuiButton extends GuiButton {
   private transient int offsetPx;
   private transient float viewWidth;
   private transient boolean expanded;
   private transient String labelText;

   public int getIndex() {
      return (int)(this.viewWidth * this.offsetPx);
   }

   public GuiUserGuiButton(int value, int value2, int value3, int value4, int value5, String labelText, int value6, int offsetPx) {
      super(value, value2, value3, value4, value5, labelText);
      
      
      this.labelText = labelText;
      this.offsetPx = offsetPx;
      this.updateIndex(value6);
   }

   @Override
   protected int getHoverState(boolean enabled) {
      return 0;
   }

   @Override
   public void mouseDragged(Minecraft mcClient, int value, int value2) {
      
      
      
      
      if (this.visible) {
         if (this.expanded) {
            this.viewWidth = (float)(value - (this.xPosition + 4)) / (this.width - 8);
            this.viewWidth = MathHelper.clamp_float(this.viewWidth, 0.0F, 1.0F);
            this.expanded = true;
            this.displayString = I18n.format(this.labelText, this.getIndex());
         }

         mcClient.getTextureManager().bindTexture(buttonTextures);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (this.enabled) {
            this.drawTexturedModalRect(this.xPosition + (int)(this.viewWidth * (this.width - 8)), this.yPosition, 0, 66, 4, 20);
            this.drawTexturedModalRect(this.xPosition + (int)(this.viewWidth * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
         } else {
            this.drawTexturedModalRect(this.xPosition + (int)(this.viewWidth * (this.width - 8)), this.yPosition, 0, 46, 4, 20);
            this.drawTexturedModalRect(this.xPosition + (int)(this.viewWidth * (this.width - 8)) + 4, this.yPosition, 196, 46, 4, 20);
         }
      }
   }

   @Override
   public boolean mousePressed(Minecraft mcClient2, int value, int value2) {
      
      
      if (super.mousePressed(mcClient2, value, value2)) {
         this.viewWidth = (float)(value - (this.xPosition + 4)) / (this.width - 8);
         this.viewWidth = MathHelper.clamp_float(this.viewWidth, 0.0F, 1.0F);
         this.displayString = I18n.format(this.labelText, this.getIndex());
         this.expanded = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void mouseReleased(int value, int value2) {
      this.expanded = false;
   }

   public void updateIndex(int value) {
      
      
      this.viewWidth = (float)value / this.offsetPx;
      this.displayString = I18n.format(this.labelText, this.getIndex());
   }
}
