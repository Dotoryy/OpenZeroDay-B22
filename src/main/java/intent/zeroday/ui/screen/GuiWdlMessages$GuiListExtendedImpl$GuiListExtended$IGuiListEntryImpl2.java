package intent.zeroday.ui.screen;

import intent.zeroday.wdl.handler.WdlEntityTypeAnd;
import intent.zeroday.wdl.handler.WdlCategoryHelper;
import intent.zeroday.wdl.handler.WDLManagerEnumChat;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;
import net.minecraft.client.resources.I18n;

// $VF: synthetic class
public final class GuiWdlMessages$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2 implements IGuiListEntry {
   transient GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl;
   private transient GuiButton guiButton;
   private transient WdlCategoryHelper wdlCategoryHelper;
   
   private transient WDLManagerEnumChat wdlManagerEnumChat;

   

   public GuiWdlMessages$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2(GuiWdlMessages$GuiListExtendedImpl guiListExtendedImpl2, WDLManagerEnumChat wdlManagerEnumChat2, WdlCategoryHelper wdlCategoryHelper2) {
      this.guiListExtendedImpl = guiListExtendedImpl2;
      
      this.wdlManagerEnumChat = wdlManagerEnumChat2;
      this.guiButton = new GuiButton(0, 0, 0, wdlManagerEnumChat2.toString());
      this.wdlCategoryHelper = wdlCategoryHelper2;
   }

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      net.minecraft.client.gui.GuiButton guiButton2;
      
      
      
      
      
      
      
      this.guiButton.xPosition = GuiWdlMessages$GuiListExtendedImpl.resolveGuiWdlMessages(this.guiListExtendedImpl).width / 2 - 100;
      boolean enabled2;
         label19: {
            this.guiButton.yPosition = right;
            this.guiButton.displayString = I18n.format("wdl.gui.messages.message." + WdlEntityTypeAnd.canAcceptWDLManagerEnumChat(this.wdlManagerEnumChat), this.wdlManagerEnumChat.getString());
            boolean hasProperty = WdlEntityTypeAnd.hasProperty;
            GuiButton guiButton3 = this.guiButton;
            guiButton2 = guiButton3;
            if (hasProperty) {
               boolean enabled3 = WdlEntityTypeAnd.canAcceptWdlCategoryHelper(this.wdlCategoryHelper);
               GuiButton guiButton4 = guiButton3;
               guiButton2 = guiButton4;
               if (enabled3) {
                  enabled2 = true;
                  break label19;
               }
            }

            enabled2 = false;
         }

         guiButton2.enabled = enabled2;
         this.guiButton.drawButton(GuiWdlMessages$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), value2, value3);
         GuiWdlMessages$GuiListExtendedImpl$GuiListExtended$IGuiListEntryImpl2 iGuiListEntryImpl2 = this;
         if (iGuiListEntryImpl2.guiButton.isMouseOver()) {
            GuiWdlMessages.handleGuiWdlMessages(GuiWdlMessages$GuiListExtendedImpl.resolveGuiWdlMessages(this.guiListExtendedImpl), this.wdlManagerEnumChat.getString2());
         }
   }

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      
      
      if (this.guiButton.mousePressed(GuiWdlMessages$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl), srcY, srcZ)) {
         WdlEntityTypeAnd.updateWDLManagerEnumChat(this.wdlManagerEnumChat);
         this.guiButton.playPressSound(GuiWdlMessages$GuiListExtendedImpl.resolveMinecraft(this.guiListExtendedImpl).getSoundHandler());
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }

   
}
