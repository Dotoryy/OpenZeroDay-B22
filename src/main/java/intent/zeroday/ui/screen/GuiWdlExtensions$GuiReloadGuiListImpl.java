package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiReloadGuiList;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;

// $VF: synthetic class
public final class GuiWdlExtensions$GuiReloadGuiListImpl extends GuiReloadGuiList {
   transient GuiWdlExtensions guiWdlExtensions;
   

   public GuiWdlExtensions$GuiReloadGuiListImpl(GuiWdlExtensions guiWdlExtensions2) {
      super(GuiWdlExtensions.resolveMinecraft2(guiWdlExtensions2), guiWdlExtensions2.width, guiWdlExtensions2.height - GuiWdlExtensions.resolveIndex2(guiWdlExtensions2), 19, 32);
      this.guiWdlExtensions = guiWdlExtensions2;
      
   }

   

   @Override
   public void handleMouseInput() {
      
      
      this.mouseY = this.mouseY - GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions);
      
      GuiWdlExtensions$GuiReloadGuiListImpl guiReloadGuiListImpl = this;
      if (this.mouseY > 0) {
            super.handleMouseInput();
         }

         guiReloadGuiListImpl = this;

      guiReloadGuiListImpl.mouseY = guiReloadGuiListImpl.mouseY + GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions);
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      
      
      GlStateManager.translate(0.0F, GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions), 0.0F);
      this.height = this.guiWdlExtensions.height - GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions);
      this.bottom = this.height - 32;
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.guiWdlExtensions
         .processFontRenderer2(GuiWdlExtensions.resolveFontRenderer(this.guiWdlExtensions), I18n.format("wdl.gui.extensions.detailsCaption"), this.guiWdlExtensions.width / 2, 5.0F, 16777215);
      GlStateManager.translate(0.0F, -GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions), 0.0F);
   }

   

   @Override
   public void overlayBackground(int value, int value2, int value3, int value4) {
      
      if (value == 0) {
         super.overlayBackground(value, value2, value3, value4);
      } else {
         GlStateManager.translate(0.0F, -GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions), 0.0F);
         super.overlayBackground(
            value + GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions), value2 + GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions), value3, value4
         );
         GlStateManager.translate(0.0F, GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions), 0.0F);
      }
   }
}
