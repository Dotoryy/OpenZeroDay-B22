package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public final class GuiListExtendedHelper extends GuiListExtendedI {
   private transient int textWidth;
   private transient int textWidth2;
   private transient String labelText;

   @Override
   public void drawEntry(int left, int top, int right, int bottom, int value, int value2, int value3, boolean enabled) {
      
      
      
      int value4 = right;
         if (value4 >= 0) {
            super.drawEntry(left, top, right, bottom, value, value2, value3, enabled);
            int value5 = value2 - top;
            int value6 = value3 - right;
            int value7 = value5;
            if (value7 >= 0) {
               int value8 = value5;
               if (value8 <= this.textWidth2) {
                  int value9 = value6;
                  if (value9 >= 0) {
                     int value10 = value;
                     int value11 = value6;
                     if (value11 <= value10) {
                        int value12 = value2 - 2;
                        int value13 = value12 + this.textWidth + 4;
                        int value14 = bottom + top;
                        int value15 = value13;
                        if (value15 > value14) {
                           value12 = bottom + top - (4 + this.textWidth);
                        }

                        Gui.processInt14(
                           value12,
                           value3 - 2,
                           value12 + this.textWidth + 4,
                           value3 + this.minecraft.fontRendererObj.FONT_HEIGHT + 2,
                           Integer.MIN_VALUE
                        );
                        GuiSpawnDesktopUtil.renderString2(this.labelText, value12 + 2, value3, 16777215);
                     }
                  }
               }
            }
         }
   }

   @Override
   public boolean mousePressed(int srcX, int srcY, int srcZ, int destX, int destY, int destZ) {
      
      if (destY >= 0 && destY <= this.textWidth2) {
         GuiSpawnDesktopUtil.updateString(this.labelText);
         return true;
      } else {
         return false;
      }
   }

   public GuiListExtendedHelper(Minecraft mcClient, String str, String labelText) {
      super(mcClient, str, 5592575);
      
      
      this.labelText = labelText;
      this.textWidth2 = mcClient.fontRendererObj.getStringWidth(str);
      this.textWidth = mcClient.fontRendererObj.getStringWidth(labelText);
   }
}
