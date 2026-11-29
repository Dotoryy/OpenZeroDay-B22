package intent.zeroday.ui.screen;
import intent.zeroday.ui.screen.GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;


import intent.zeroday.util.GuiUpdateReleaseHelper;
import intent.zeroday.util.GuiUpdateUpdateAllow;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended;

// $VF: synthetic class
public final class GuiUpdateMinecraftVersion$GuiListExtendedImpl extends GuiListExtended {
   private transient List<GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl> entries;
   
   transient GuiUpdateMinecraftVersion guiUpdateMinecraftVersion;
   private transient GuiUpdateReleaseHelper guiUpdateReleaseHelper;

   @Override
   public int getListWidth() {
      return this.width - 30;
   }

   static final GuiUpdateMinecraftVersion resolveGuiUpdateMinecraftVersion(GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl) {
      return guiListExtendedImpl.guiUpdateMinecraftVersion;
   }

   static final Minecraft resolveMinecraft(GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl2) {
      return guiListExtendedImpl2.mc;
   }

   static final int resolveIndex(GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl3) {
      return guiListExtendedImpl3.slotHeight;
   }

   static final GuiUpdateReleaseHelper resolveGuiUpdateReleaseHelper2(GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl4) {
      return guiListExtendedImpl4.guiUpdateReleaseHelper;
   }

   public GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl resolveGuiUpdateMinecraftVersionGuiListExtendedImplGuiListExtendedIGuiListEntryImpl(int value) {
      return this.entries.get(value);
   }

   

   static final void updateGuiUpdateMinecraftVersionGuiListExtendedImpl(GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl5) {
      
      
      guiListExtendedImpl5.updateState();
   }

   @Override
   protected int getSize() {
      return this.entries.size();
   }

   @Override
   protected boolean isSelected(int value) {
      GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl iGuiListEntryImpl = this.resolveGuiUpdateMinecraftVersionGuiListExtendedImplGuiListExtendedIGuiListEntryImpl(value);
      return "1.8.9a-beta2".equals(GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl.resolveGuiUpdateReleaseHelper(iGuiListEntryImpl).tagNameText);
   }

   @Override
   public int getScrollBarX() {
      return this.width - 10;
   }

   

   private void updateState() {
      
      
      
      
      
      this.entries = new ArrayList<>();
      if (GuiUpdateUpdateAllow.isActive()) {
         this.guiUpdateReleaseHelper = GuiUpdateUpdateAllow.getGuiUpdateReleaseHelper2();
      } else {
         this.guiUpdateReleaseHelper = null;
      }

      List list = GuiUpdateUpdateAllow.getEntries();
      if (list != null) {
         for (GuiUpdateReleaseHelper guiUpdateReleaseHelper2 : (java.lang.Iterable<intent.zeroday.util.GuiUpdateReleaseHelper>) (java.lang.Iterable<?>) (list)) {
            this.entries.add(new GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(this, guiUpdateReleaseHelper2));
         }
      }
   }

   public GuiUpdateMinecraftVersion$GuiListExtendedImpl(GuiUpdateMinecraftVersion guiUpdateMinecraftVersio) {
      super(
         GuiUpdateMinecraftVersion.resolveMinecraft2(guiUpdateMinecraftVersio),
         guiUpdateMinecraftVersio.width,
         guiUpdateMinecraftVersio.height,
         39,
         guiUpdateMinecraftVersio.height - 32,
         (GuiUpdateMinecraftVersion.resolveFontRenderer(guiUpdateMinecraftVersio).FONT_HEIGHT + 1) * 6 + 2
      );
      this.guiUpdateMinecraftVersion = guiUpdateMinecraftVersio;
      
      this.showSelectionBox = true;
   }

   public IGuiListEntry getListEntry(int value) {
      return this.resolveGuiUpdateMinecraftVersionGuiListExtendedImplGuiListExtendedIGuiListEntryImpl(value);
   }
}
