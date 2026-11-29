package intent.zeroday.ui.screen;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

// $VF: synthetic class
public final class GuiServerName$GuiListExtendedImpl extends GuiListExtended {
   transient GuiServerName guiServerName;
   private transient List<IGuiListEntry> entries;

   static final GuiServerName resolveGuiServerName2(GuiServerName$GuiListExtendedImpl guiListExtendedImpl) {
      return guiListExtendedImpl.guiServerName;
   }

   public GuiServerName$GuiListExtendedImpl(GuiServerName guiServerName2) {
      super(GuiServerName.resolveMinecraft2(guiServerName2), guiServerName2.width, guiServerName2.height, 39, guiServerName2.height - 32, 20);
      
      
      this.guiServerName = guiServerName2;
      this.entries = new GuiServerName$GuiListExtendedImpl$1(this);
   }

   @Override
   protected int getSize() {
      return this.entries.size();
   }

   static final Minecraft resolveMinecraft(GuiServerName$GuiListExtendedImpl guiListExtendedImpl2) {
      return guiListExtendedImpl2.mc;
   }

   @Override
   public IGuiListEntry getListEntry(int value) {
      return this.entries.get(value);
   }
}
