package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.GuiWdlGuiWdl;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import intent.zeroday.wdl.WDLModInfo;

// $VF: synthetic class
public final class GuiWdlExtensions$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl implements IGuiListEntry {
   public transient WDLModInfo<?> log;
   transient GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl;
   private transient String modVersionText2;
   private transient String modVersionText;
   private transient GuiButton defaultSettingsButtonTextGuiButton;
   private transient GuiButton disabledGuiButton;

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      
      if (this.defaultSettingsButtonTextGuiButton != null) {
         this.defaultSettingsButtonTextGuiButton.xPosition = GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl).width - 180;
         this.defaultSettingsButtonTextGuiButton.yPosition = right - 1;
         this.defaultSettingsButtonTextGuiButton.drawButton(GuiWdlExtensions$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
      }

      this.disabledGuiButton.xPosition = GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl).width - 92;
      this.disabledGuiButton.yPosition = right - 1;
      this.disabledGuiButton.drawButton(GuiWdlExtensions$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
      int value4 = right + value / 2 - GuiWdlExtensions.resolveFontRenderer(GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl)).FONT_HEIGHT / 2;
      GuiWdlExtensions.resolveFontRenderer(GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl))
         .computeIntFromString(this.modVersionText2, top, value4, 16777215);
   }

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      if (this.defaultSettingsButtonTextGuiButton != null) {
         this.defaultSettingsButtonTextGuiButton.mouseReleased(srcY, srcZ);
      }
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      
      
      
      
      
      
      if (this.defaultSettingsButtonTextGuiButton != null && this.defaultSettingsButtonTextGuiButton.mousePressed(GuiWdlExtensions$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ)) {
         if (this.log.guiWdlApi instanceof GuiWdlGuiWdl) {
            ((GuiWdlGuiWdl)this.log.guiWdlApi).updateGuiScreen(GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl));
         }

         this.defaultSettingsButtonTextGuiButton.playPressSound(GuiWdlExtensions$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).getSoundHandler());
         return true;
      } else if (this.disabledGuiButton.mousePressed(GuiWdlExtensions$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ)) {
         this.log.updateState();
         this.disabledGuiButton.playPressSound(GuiWdlExtensions$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).getSoundHandler());
         this.disabledGuiButton.displayString = I18n.format("wdl.gui.extensions." + (this.log.isActive() ? "enabled" : "disabled"));
         if (!this.log.isActive()) {
            this.modVersionText2 = "" + EnumChatFormatting.GRAY + EnumChatFormatting.ITALIC + this.modVersionText;
         } else {
            this.modVersionText2 = this.modVersionText;
         }

         return true;
      } else if (GuiWdlExtensions.resolveIndex(GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl)) != srcX) {
         GuiWdlExtensions.handleGuiWdlExtensions2(GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl), srcX);
         GuiWdlExtensions$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl)
            .getSoundHandler()
            .playSound(PositionedSoundRecord.create(new ResourceLocation("gui.button.press"), 1.0F));
         GuiWdlExtensions.handleGuiWdlExtensions(GuiWdlExtensions$GuiListExtendedImpl.resolveGuiWdlExtensions(this.guiListExtendedImpl), this.log);
         return true;
      } else {
         return false;
      }
   }

   public GuiWdlExtensions$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl(GuiWdlExtensions$GuiListExtendedImpl guiListExtendedImpl2, WDLModInfo wdlModInfo) {
      
      
      
      
      this.guiListExtendedImpl = guiListExtendedImpl2;
      this.log = wdlModInfo;
      String str = wdlModInfo.getString2();
      this.modVersionText = I18n.format("wdl.gui.extensions.modVersion", str, wdlModInfo.nameText2);
      if (!wdlModInfo.isActive()) {
         this.modVersionText2 = "" + EnumChatFormatting.GRAY + EnumChatFormatting.ITALIC + this.modVersionText;
      } else {
         this.modVersionText2 = this.modVersionText;
      }

      if (wdlModInfo.guiWdlApi instanceof GuiWdlGuiWdl) {
         GuiWdlGuiWdl guiWdlGuiWdl = (GuiWdlGuiWdl)wdlModInfo.guiWdlApi;
         String str2 = guiWdlGuiWdl.getString();
         if (str2 == null || str2.isEmpty()) {
            str2 = I18n.format("wdl.gui.extensions.defaultSettingsButtonText");
         }

         this.defaultSettingsButtonTextGuiButton = new GuiButton(0, 0, 0, 80, 20, guiWdlGuiWdl.getString());
      }

      this.disabledGuiButton = new GuiButton(0, 0, 0, 80, 20, I18n.format("wdl.gui.extensions." + (wdlModInfo.isActive() ? "enabled" : "disabled")));
   }

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }
}
