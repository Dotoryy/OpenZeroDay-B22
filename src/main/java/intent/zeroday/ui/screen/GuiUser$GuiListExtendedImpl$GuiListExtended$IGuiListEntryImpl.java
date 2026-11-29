package intent.zeroday.ui.screen;

import intent.zeroday.wdl.WDLManager;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.resources.I18n;

// $VF: synthetic class
public final class GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl implements IGuiListEntry {
   private transient int textWidth;
   private transient String labelText;
   transient GuiUser$GuiListExtendedImpl guiListExtendedImpl;
   private transient GuiButton guiButton;
   private transient boolean hasGuiListExtendedImpl;

   boolean isHasGuiListExtendedImpl() {
      return this.hasGuiListExtendedImpl;
   }

   private String getString() {
      
      
      return this.hasGuiListExtendedImpl ? I18n.format("wdl.gui.entities.group.enabled") : I18n.format("wdl.gui.entities.group.disabled");
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      boolean enabled = this.guiButton.mousePressed(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ);
      if (enabled) {
            this.hasGuiListExtendedImpl ^= true;
            this.guiButton.playPressSound(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).getSoundHandler());
            this.guiButton.displayString = this.getString();
            WDLManager.properties.setProperty("EntityGroup." + this.labelText + ".Enabled", Boolean.toString(this.hasGuiListExtendedImpl));
            return true;
         }

         enabled = false;

      return enabled;
   }

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
   }

   public GuiUser$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(GuiUser$GuiListExtendedImpl guiListExtendedImpl2, String labelText) {
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      this.labelText = labelText;
      this.textWidth = GuiUser$GuiListExtendedImpl.resolveMinecraft(guiListExtendedImpl2).fontRendererObj.getStringWidth(labelText);
      this.hasGuiListExtendedImpl = WDLManager.properties.getProperty("EntityGroup." + labelText + ".Enabled", "true").equals("true");
      this.guiButton = new GuiButton(0, 0, 0, 90, 18, this.getString());
   }

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      
      
      GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl)
         .fontRendererObj
         .computeIntFromString(
            this.labelText,
            top + 55 - this.textWidth / 2,
            right + value - GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).fontRendererObj.FONT_HEIGHT - 1,
            16777215
         );
      this.guiButton.xPosition = top + 110;
      this.guiButton.yPosition = right;
      this.guiButton.displayString = this.getString();
      this.guiButton.drawButton(GuiUser$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
   }
}
