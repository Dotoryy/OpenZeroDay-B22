package intent.zeroday.ui.component;

import java.util.Arrays;
import java.util.Collections;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.MathHelper;
import viamcp.ProtocolCollection;

public final class GuiBackGuiButton extends GuiButton {
   public transient boolean hasVersion;
   private transient float renderPos = (float)(ProtocolCollection.values().length - Arrays.asList(ProtocolCollection.values()).indexOf(ProtocolCollection.resolveProtocolCollection(47)))
      / ProtocolCollection.values().length;
   private transient ProtocolCollection[] protocolCollectionArray = ProtocolCollection.values();
   private transient float protocolCollectionArray2;

   public void updateIndex(int value) {
      this.renderPos = (float)(ProtocolCollection.values().length - Arrays.asList(ProtocolCollection.values()).indexOf(ProtocolCollection.resolveProtocolCollection(value)))
         / ProtocolCollection.values().length;
      this.protocolCollectionArray2 = this.renderPos;
      this.displayString = this.protocolCollectionArray[(int)(this.protocolCollectionArray2 * (this.protocolCollectionArray.length - 1))].getProtocolVersion().getName();
   }

   public GuiBackGuiButton(int value, int value2, int value3, int value4, int value5) {
      super(value, value2, value3, Math.max(value4, 110), value5, "");
      Collections.reverse(Arrays.asList(this.protocolCollectionArray));
      this.protocolCollectionArray2 = this.renderPos;
      this.displayString = this.protocolCollectionArray[(int)(this.protocolCollectionArray2 * (this.protocolCollectionArray.length - 1))].getProtocolVersion().getName();
   }

   @Override
   public void drawButton(Minecraft mcClient, int value, int value2) {
      
      super.drawButton(mcClient, value, value2);
   }

   @Override
   protected int getHoverState(boolean enabled) {
      return 0;
   }

   @Override
   public boolean mousePressed(Minecraft mcClient2, int value, int value2) {
      
      
      boolean enabled = super.mousePressed(mcClient2, value, value2);
      if (enabled) {
            this.protocolCollectionArray2 = (float)(value - (this.xPosition + 4)) / (this.width - 8);
            this.protocolCollectionArray2 = MathHelper.clamp_float(this.protocolCollectionArray2, 0.0F, 1.0F);
            this.renderPos = this.protocolCollectionArray2;
            this.displayString = this.protocolCollectionArray[(int)(this.protocolCollectionArray2 * (this.protocolCollectionArray.length - 1))].getProtocolVersion().getName();
            GuiBackViaMCP.getGuiBackViaMCP()
               .setOffsetPx(this.protocolCollectionArray[(int)(this.protocolCollectionArray2 * (this.protocolCollectionArray.length - 1))].getProtocolVersion().getVersion());
            this.hasVersion = true;
            return true;
         }

         enabled = false;

      return enabled;
   }

   @Override
   public void mouseDragged(Minecraft mcClient3, int value, int value2) {
      
      
      
      boolean visible = this.visible;
      if (!this.visible) {
            return;
         }

         visible = this.hasVersion;

      if (visible) {
         this.protocolCollectionArray2 = (float)(value - (this.xPosition + 4)) / (this.width - 8);
         this.protocolCollectionArray2 = MathHelper.clamp_float(this.protocolCollectionArray2, 0.0F, 1.0F);
         this.renderPos = this.protocolCollectionArray2;
         this.displayString = this.protocolCollectionArray[(int)(this.protocolCollectionArray2 * (this.protocolCollectionArray.length - 1))].getProtocolVersion().getName();
         GuiBackViaMCP.getGuiBackViaMCP()
            .setOffsetPx(this.protocolCollectionArray[(int)(this.protocolCollectionArray2 * (this.protocolCollectionArray.length - 1))].getProtocolVersion().getVersion());
      }

      mcClient3.getTextureManager().bindTexture(buttonTextures);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.drawTexturedModalRect(this.xPosition + (int)(this.protocolCollectionArray2 * (this.width - 8)), this.yPosition, 0, 66, 4, 20);
      this.drawTexturedModalRect(this.xPosition + (int)(this.protocolCollectionArray2 * (this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
   }

   @Override
   public void mouseReleased(int value, int value2) {
      this.hasVersion = false;
   }
}
