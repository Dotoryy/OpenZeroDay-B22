package intent.zeroday.ui.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

// $VF: synthetic class
public final class GuiLinkedWorlds$GuiButtonImpl extends GuiButton {
   transient GuiLinkedWorlds guiLinkedWorlds;

   public GuiLinkedWorlds$Entry getGuiLinkedWorldsEntry() {
      int value = GuiLinkedWorlds.resolveIndex(this.guiLinkedWorlds) + this.id;
      if (value < 0) {
         return null;
      } else {
         return value >= GuiLinkedWorlds.resolveList(this.guiLinkedWorlds).size()
            ? null
            : (GuiLinkedWorlds$Entry)GuiLinkedWorlds.resolveList(this.guiLinkedWorlds).get(value);
      }
   }

   @Override
   public void drawButton(Minecraft mcClient, int value, int value2) {
      
      
      
      GuiLinkedWorlds$Entry guiLinkedWorldsEntry = this.getGuiLinkedWorldsEntry();
      if (guiLinkedWorldsEntry == null) {
            this.displayString = "";
            this.enabled = false;
         } else {
            this.displayString = guiLinkedWorldsEntry.labelText2;
            this.enabled = true;
         }

         if (guiLinkedWorldsEntry != null && guiLinkedWorldsEntry == GuiLinkedWorlds.resolveGuiLinkedWorldsEntry(this.guiLinkedWorlds)) {
            processInt14(this.xPosition - 2, this.yPosition - 2, this.xPosition + this.width + 2, this.yPosition + this.height + 2, -16744704);
         }

         super.drawButton(mcClient, value, value2);
   }

   public GuiLinkedWorlds$GuiButtonImpl(GuiLinkedWorlds guiLinkedWorlds2, int posX, int posY, int posZ, String str, String str2) {
      super(posX, posY, posZ, "");
      this.guiLinkedWorlds = guiLinkedWorlds2;
      
   }

   public GuiLinkedWorlds$GuiButtonImpl(GuiLinkedWorlds guiLinkedWorlds3, int value, int value2, int value3, int value4, int value5) {
      super(value, value2, value3, value4, value5, "");
      this.guiLinkedWorlds = guiLinkedWorlds3;
      
   }
}
