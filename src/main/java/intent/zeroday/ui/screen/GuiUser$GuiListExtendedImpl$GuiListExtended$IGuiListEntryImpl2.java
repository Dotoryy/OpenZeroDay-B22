package intent.zeroday.ui.screen;

import intent.zeroday.util.GuiUserGuiButton;
import intent.zeroday.util.GuiUserReturnedUtil;
import intent.zeroday.wdl.WDLManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;

// $VF: synthetic class
public final class GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2 implements IGuiListEntry {
   private transient GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl iGuiListEntryImpl;
   private transient int trackDistanceGuiUserGuiButton2;
   private transient GuiUserGuiButton trackDistanceGuiUserGuiButton;
   private transient String guiListExtendedImpl2;
   transient GuiUser$GuiListExtendedImpl guiListExtendedImpl;
   private transient String labelText2;
   private transient GuiButton guiButton;
   private transient boolean hasGuiListExtendedImpl2;

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }

   private String getString2() {
      
      
      return this.iGuiListEntryImpl.isHasGuiListExtendedImpl() && this.hasGuiListExtendedImpl2
         ? I18n.format("wdl.gui.entities.entity.included")
         : I18n.format("wdl.gui.entities.entity.ignored");
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      boolean enabled = this.guiButton.mousePressed(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ);
         if (enabled) {
            this.hasGuiListExtendedImpl2 ^= true;
            this.guiButton.playPressSound(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).getSoundHandler());
            this.guiButton.displayString = this.getString2();
            WDLManager.properties.setProperty("Entity." + this.labelText2 + ".Enabled", Boolean.toString(this.hasGuiListExtendedImpl2));
            return true;
         } else {
            boolean enabled2 = this.trackDistanceGuiUserGuiButton.mousePressed(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ);
            if (enabled2) {
               this.trackDistanceGuiUserGuiButton2 = this.trackDistanceGuiUserGuiButton.getIndex();
               WDLManager.properties.setProperty("Entity." + this.labelText2 + ".TrackDistance", Integer.toString(this.trackDistanceGuiUserGuiButton2));
               return true;
            } else {
               return false;
            }
         }
   }

   public GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2(GuiUser$GuiListExtendedImpl guiListExtendedImpl2, GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl iGuiListEntryImpl2, String labelText2) {
      
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      this.iGuiListEntryImpl = iGuiListEntryImpl2;
      this.labelText2 = labelText2;
      this.hasGuiListExtendedImpl2 = WDLManager.properties.getProperty("Entity." + labelText2 + ".Enabled", "true").equals("true");
      this.trackDistanceGuiUserGuiButton2 = GuiUserReturnedUtil.resolveIndex3(labelText2);
      this.guiButton = new GuiButton(0, 0, 0, 75, 18, this.getString2());
      this.guiButton.enabled = iGuiListEntryImpl2.isHasGuiListExtendedImpl();
      this.trackDistanceGuiUserGuiButton = new GuiUserGuiButton(1, 0, 0, 150, 18, "wdl.gui.entities.trackDistance", this.trackDistanceGuiUserGuiButton2, 256);
      this.guiListExtendedImpl2 = GuiUser.resolveString(GuiUser$GuiListExtendedImpl.resolveGuiUser(guiListExtendedImpl2));
      this.trackDistanceGuiUserGuiButton.enabled = this.guiListExtendedImpl2.equals("user");
   }

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      
      
      
      
      int value4 = GuiUser$GuiListExtendedImpl.resolveGuiUser(this.guiListExtendedImpl).width / 2
         - GuiUser$GuiListExtendedImpl.resolveIndex2(this.guiListExtendedImpl) / 2
         + GuiUser$GuiListExtendedImpl.resolveIndex(this.guiListExtendedImpl)
         + 10;
      GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl)
         .fontRendererObj
         .computeIntFromString(
            this.labelText2,
            value4 - GuiUser$GuiListExtendedImpl.resolveIndex(this.guiListExtendedImpl) - 10,
            right + value / 2 - GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).fontRendererObj.FONT_HEIGHT / 2,
            16777215
         );
      this.guiButton.xPosition = value4;
      
      this.guiButton.yPosition = right;
      this.guiButton.enabled = this.iGuiListEntryImpl.isHasGuiListExtendedImpl();
      this.guiButton.displayString = this.getString2();
      this.trackDistanceGuiUserGuiButton.xPosition = value4 + 85;
      
      this.trackDistanceGuiUserGuiButton.yPosition = right;
      GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2 iGuiListEntryImpl3 = this;
      if (!this.guiListExtendedImpl2.equals(GuiUser.resolveString(GuiUser$GuiListExtendedImpl.resolveGuiUser(this.guiListExtendedImpl)))) {
            this.guiListExtendedImpl2 = GuiUser.resolveString(GuiUser$GuiListExtendedImpl.resolveGuiUser(this.guiListExtendedImpl));
            this.trackDistanceGuiUserGuiButton.enabled = this.guiListExtendedImpl2.equals("user");
            this.trackDistanceGuiUserGuiButton.updateIndex(GuiUserReturnedUtil.resolveIndex3(this.labelText2));
         }

         this.guiButton.drawButton(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
         iGuiListEntryImpl3 = this;

      iGuiListEntryImpl3.trackDistanceGuiUserGuiButton.drawButton(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
   }

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      this.trackDistanceGuiUserGuiButton.mouseReleased(srcY, srcZ);
      if (this.guiListExtendedImpl2.equals("user")) {
         this.trackDistanceGuiUserGuiButton2 = this.trackDistanceGuiUserGuiButton.getIndex();
         WDLManager.properties.setProperty("Entity." + this.labelText2 + ".TrackDistance", Integer.toString(this.trackDistanceGuiUserGuiButton2));
      }
   }
}
