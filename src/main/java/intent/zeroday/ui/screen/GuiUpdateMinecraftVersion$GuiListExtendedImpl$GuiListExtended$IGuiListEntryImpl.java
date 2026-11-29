package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiUpdateReleaseHelper;
import intent.zeroday.util.GuiSpawnDesktopUtil;
import java.util.List;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

// $VF: synthetic class
public final class GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl implements IGuiListEntry {
   private transient String labelText;
   private transient String labelText2;
   private transient String labelText3;
   private transient String releaseDateText;
   private transient String listWidth;
   transient GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl;
   private transient int offsetPx;
   private transient String labelText4;
   private transient GuiUpdateReleaseHelper guiUpdateReleaseHelper;

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
   }

   static final GuiUpdateReleaseHelper resolveGuiUpdateReleaseHelper(GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl iGuiListEntryImpl) {
      return iGuiListEntryImpl.guiUpdateReleaseHelper;
   }

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      
      
      
      
      String format;
      if (this.guiListExtendedImpl.isSelected(left)) {
         format = I18n.format("wdl.gui.updates.currentVersion", this.labelText3);
      } else if (this.guiUpdateReleaseHelper == GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateReleaseHelper2(this.guiListExtendedImpl)) {
         format = I18n.format("wdl.gui.updates.recomendedVersion", this.labelText3);
      } else {
         format = this.labelText3;
      }

      GuiUpdateMinecraftVersion.resolveFontRenderer(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl))
         .computeIntFromString(format, top, right + this.offsetPx * 0, 16777215);
      GuiUpdateMinecraftVersion.resolveFontRenderer(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl))
         .computeIntFromString(this.labelText4, top, right + this.offsetPx * 1, 8421504);
      GuiUpdateMinecraftVersion.resolveFontRenderer(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl))
         .computeIntFromString(this.listWidth, top, right + this.offsetPx * 2, 16777215);
      GuiUpdateMinecraftVersion.resolveFontRenderer(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl))
         .computeIntFromString(this.labelText2, top, right + this.offsetPx * 3, 16777215);
      GuiUpdateMinecraftVersion.resolveFontRenderer(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl))
         .computeIntFromString(this.labelText, top, right + this.offsetPx * 4, 16777215);
      GuiUpdateMinecraftVersion.resolveFontRenderer(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl))
         .computeIntFromString(this.releaseDateText, top, right + this.offsetPx * 5, 8421504);
      if (value2 > top && value2 < top + bottom && value3 > right && value3 < right + value) {
         GuiUpdateMinecraftVersion.processInt14(top - 2, right - 2, top + bottom - 3, right + value + 2, 536870911);
      }
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      if (destZ > 0 && destZ < GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveIndex(this.guiListExtendedImpl)) {
         GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl)
            .displayGuiScreen(
               new GuiUpdateMinecraftVersion$GuiScreenImpl(
                  GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl),
                  GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(this.guiListExtendedImpl),
                  this.guiUpdateReleaseHelper
               )
            );
         GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl)
            .getSoundHandler()
            .playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
         return true;
      } else {
         return false;
      }
   }

   public GuiUpdateMinecraftVersion$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(GuiUpdateMinecraftVersion$GuiListExtendedImpl guiListExtendedImpl2, GuiUpdateReleaseHelper guiUpdateReleaseHelper2) {
      
      
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      this.guiUpdateReleaseHelper = guiUpdateReleaseHelper2;
      this.offsetPx = GuiUpdateMinecraftVersion.resolveFontRenderer(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(guiListExtendedImpl2)).FONT_HEIGHT + 1;
      this.labelText3 = GuiUpdateMinecraftVersion.resolveString3(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(guiListExtendedImpl2), guiUpdateReleaseHelper2);
      this.labelText4 = GuiUpdateMinecraftVersion.resolveString4(GuiUpdateMinecraftVersion$GuiListExtendedImpl.resolveGuiUpdateMinecraftVersion(guiListExtendedImpl2), guiUpdateReleaseHelper2);
      List list = GuiSpawnDesktopUtil.resolveList(guiUpdateReleaseHelper2.bodyTextField, guiListExtendedImpl2.getListWidth());
      this.listWidth = list.size() >= 1 ? (String)list.get(0) : "";
      this.labelText2 = list.size() >= 2 ? (String)list.get(1) : "";
      this.labelText = list.size() >= 3 ? (String)list.get(2) : "";
      this.releaseDateText = I18n.format("wdl.gui.updates.update.releaseDate", guiUpdateReleaseHelper2.publishedText);
   }

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }
}
