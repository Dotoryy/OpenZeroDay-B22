package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlPermissionsUtil;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.resources.I18n;

// $VF: synthetic class
public final class GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl implements IGuiListEntry {
   private transient GuiScreen guiScreen;
   transient GuiServerName$GuiListExtendedImpl guiListExtendedImpl;
   private transient GuiButton nameGuiButton;
   private transient String descriptionText;

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      boolean enabled = this.nameGuiButton.mousePressed(GuiServerName$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ);
      if (enabled) {
            GuiServerName$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).displayGuiScreen(this.guiScreen);
            this.nameGuiButton.playPressSound(GuiServerName$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).getSoundHandler());
            return true;
         }

         enabled = false;

      return enabled;
   }

   public GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(GuiServerName$GuiListExtendedImpl guiListExtendedImpl2, String str, GuiScreen guiScreen2, boolean enabled) {
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      
      this.nameGuiButton = new GuiButton(0, 0, 0, I18n.format("wdl.gui.wdl." + str + ".name"));
      this.guiScreen = guiScreen2;
      if (enabled) {
            this.nameGuiButton.enabled = WdlPermissionsUtil.isActive2();
         }

         this.descriptionText = I18n.format("wdl.gui.wdl." + str + ".description");
   }

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
   }

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      this.nameGuiButton.xPosition = GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(this.guiListExtendedImpl).width / 2 - 100;
      
      this.nameGuiButton.yPosition = right;
      
      this.nameGuiButton.drawButton(GuiServerName$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
      GuiServerName$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl iGuiListEntryImpl = this;
      if (!this.nameGuiButton.isMouseOver()) {
            return;
         }

         iGuiListEntryImpl = this;

      GuiServerName.handleGuiServerName(GuiServerName$GuiListExtendedImpl.resolveGuiServerName2(iGuiListEntryImpl.guiListExtendedImpl), this.descriptionText);
   }

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }
}
