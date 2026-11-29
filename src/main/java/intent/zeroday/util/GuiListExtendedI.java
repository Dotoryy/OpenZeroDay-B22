package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiListExtended.IGuiListEntry;

public class GuiListExtendedI implements IGuiListEntry {
   private transient int offsetPx;
   public transient Minecraft minecraft;
   private transient String labelText2;

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      if (right >= 0) {
         GuiSpawnDesktopUtil.renderString2(this.labelText2, top, right + 1, this.offsetPx);
      }
   }

   public GuiListExtendedI(Minecraft mcClient, String labelText2, int offsetPx) {
      this.minecraft = mcClient;
      this.labelText2 = labelText2;
      this.offsetPx = offsetPx;
   }

   @Override
   public void mouseReleased(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      return false;
   }

   public GuiListExtendedI(Minecraft mcClient2, String str) {
      this(mcClient2, str, 1048575);
   }

   @Override
   public void setSelected(int posX, int posY, int posZ) {
   }
}
