package intent.zeroday.ui.screen;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

// $VF: synthetic class
public final class GuiWdlExtensions$GuiListExtendedImpl extends GuiListExtended {
   transient GuiWdlExtensions guiWdlExtensions;
   private transient List<IGuiListEntry> entries;

   @Override
   public int getListWidth() {
      return this.guiWdlExtensions.width - 20;
   }

   static final GuiWdlExtensions resolveGuiWdlExtensions(GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl) {
      return guiListExtendedImpl.guiWdlExtensions;
   }

   @Override
   protected int getSize() {
      return this.entries.size();
   }

   @Override
   public void handleMouseInput() {
      
      
      GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl2 = this;
      if (this.mouseY >= GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions)) {
            return;
         }

         guiListExtendedImpl2 = this;

      guiListExtendedImpl2.handleMouseInput();
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      
      this.height = this.bottom = GuiWdlExtensions.resolveIndex2(this.guiWdlExtensions);
      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   public GuiWdlExtensions$GuiListExtendedImpl(GuiWdlExtensions guiWdlExtensions2) {
      super(GuiWdlExtensions.resolveMinecraft2(guiWdlExtensions2), guiWdlExtensions2.width, GuiWdlExtensions.resolveIndex2(guiWdlExtensions2), 23, GuiWdlExtensions.resolveIndex2(guiWdlExtensions2), 22);
      
      
      this.guiWdlExtensions = guiWdlExtensions2;
      this.entries = new GuiWdlExtensions$GuiListExtendedImpl$1(this);
      this.showSelectionBox = true;
   }

   static final Minecraft resolveMinecraft(GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl3) {
      return guiListExtendedImpl3.mc;
   }

   @Override
   public IGuiListEntry getListEntry(int value) {
      return this.entries.get(value);
   }

   @Override
   public int getScrollBarX() {
      return this.guiWdlExtensions.width - 10;
   }

   @Override
   protected boolean isSelected(int value) {
      
      int value2 = value;
      if (value == GuiWdlExtensions.resolveIndex(this.guiWdlExtensions)) {
            return true;
         }

         value2 = 0;

      return (((value2) & 1) != 0);
   }
}
