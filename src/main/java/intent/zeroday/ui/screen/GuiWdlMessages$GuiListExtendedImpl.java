package intent.zeroday.ui.screen;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

// $VF: synthetic class
public final class GuiWdlMessages$GuiListExtendedImpl extends GuiListExtended {
   private transient List<IGuiListEntry> entries;
   transient GuiWdlMessages guiWdlMessages;

   public GuiWdlMessages$GuiListExtendedImpl(GuiWdlMessages guiWdlMessages2) {
      super(GuiWdlMessages.resolveMinecraft2(guiWdlMessages2), guiWdlMessages2.width, guiWdlMessages2.height, 39, guiWdlMessages2.height - 32, 20);
      this.guiWdlMessages = guiWdlMessages2;
      
      this.entries = new GuiWdlMessages$GuiListExtendedImpl$1(this);
   }

   static final Minecraft resolveMinecraft(GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl) {
      return guiListExtendedImpl.mc;
   }

   @Override
   public IGuiListEntry getListEntry(int value) {
      return this.entries.get(value);
   }

   @Override
   protected int getSize() {
      return this.entries.size();
   }

   static final GuiWdlMessages resolveGuiWdlMessages(GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl2) {
      return guiListExtendedImpl2.guiWdlMessages;
   }
}
