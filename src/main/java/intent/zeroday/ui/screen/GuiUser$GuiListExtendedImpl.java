package intent.zeroday.ui.screen;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

// $VF: synthetic class
public final class GuiUser$GuiListExtendedImpl extends GuiListExtended {
   private transient int offsetPx;
   private transient int offsetPx2;
   transient GuiUser guiUser;
   private transient List<IGuiListEntry> entries;

   public GuiUser$GuiListExtendedImpl(GuiUser guiUser2) {
      super(GuiUser.resolveMinecraft2(guiUser2), guiUser2.width, guiUser2.height, 39, guiUser2.height - 32, 20);
      
      
      this.guiUser = guiUser2;
      this.entries = new GuiUser$GuiListExtendedImpl$1(this);
   }

   static final GuiUser resolveGuiUser(GuiUser$GuiListExtendedImpl guiListExtendedImpl) {
      return guiListExtendedImpl.guiUser;
   }

   static final int resolveIndex(GuiUser$GuiListExtendedImpl guiListExtendedImpl2) {
      return guiListExtendedImpl2.offsetPx;
   }

   @Override
   protected int getSize() {
      return this.entries.size();
   }

   static final void handleGuiUserGuiListExtendedImpl(GuiUser$GuiListExtendedImpl guiListExtendedImpl3, int value) {
      guiListExtendedImpl3.offsetPx2 = value;
   }

   @Override
   public IGuiListEntry getListEntry(int value) {
      return this.entries.get(value);
   }

   static final int resolveIndex2(GuiUser$GuiListExtendedImpl guiListExtendedImpl4) {
      return guiListExtendedImpl4.offsetPx2;
   }

   @Override
   public int getScrollBarX() {
      return this.guiUser.width / 2 + this.offsetPx2 / 2 + 10;
   }

   static final Minecraft resolveMinecraft(GuiUser$GuiListExtendedImpl guiListExtendedImpl5) {
      return guiListExtendedImpl5.mc;
   }

   static final void handleGuiUserGuiListExtendedImpl2(GuiUser$GuiListExtendedImpl guiListExtendedImpl6, int value) {
      guiListExtendedImpl6.offsetPx = value;
   }
}
