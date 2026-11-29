package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.wdl.handler.WdlCategoryHelper;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.resources.I18n;

// $VF: synthetic class
public final class GuiWdlMessages$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl implements IGuiListEntry {
   private transient WdlCategoryHelper wdlCategoryHelper;
   
   transient GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl;
   private transient GuiButton guiButton;

   

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      
      
      
      
      GuiWdlMessages$GuiListExtendedImpl.resolveGuiWdlMessages(this.guiListExtendedImpl)
         .processFontRenderer2(
            GuiWdlMessages.resolveFontRenderer(GuiWdlMessages$GuiListExtendedImpl.resolveGuiWdlMessages(this.guiListExtendedImpl)),
            this.wdlCategoryHelper.getString(),
            GuiWdlMessages$GuiListExtendedImpl.resolveGuiWdlMessages(this.guiListExtendedImpl).width / 2 - 40,
            right + value - GuiWdlMessages$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).fontRendererObj.FONT_HEIGHT - 1,
            16777215
         );
      this.guiButton.xPosition = GuiWdlMessages$GuiListExtendedImpl.resolveGuiWdlMessages(this.guiListExtendedImpl).width / 2 + 20;
      this.guiButton.yPosition = right;
      this.guiButton.displayString = I18n.format("wdl.gui.messages.group." + WdlEntityTypeAnd.canAcceptWdlCategoryHelper(this.wdlCategoryHelper));
      this.guiButton.enabled = WdlEntityTypeAnd.hasProperty;
      this.guiButton.drawButton(GuiWdlMessages$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
   }

   public GuiWdlMessages$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl2, WdlCategoryHelper wdlCategoryHelper2) {
      this.guiListExtendedImpl = guiListExtendedImpl2;
      
      this.wdlCategoryHelper = wdlCategoryHelper2;
      this.guiButton = new GuiButton(0, 0, 0, 80, 20, "");
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      boolean enabled = this.guiButton.mousePressed(GuiWdlMessages$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ);
      if (enabled) {
            WdlEntityTypeAnd.updateWdlCategoryHelper(this.wdlCategoryHelper);
            this.guiButton.playPressSound(GuiWdlMessages$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).getSoundHandler());
            return true;
         }

         enabled = false;

      return enabled;
   }

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }

   

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
   }
}
