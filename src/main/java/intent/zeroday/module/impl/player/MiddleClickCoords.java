package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventMouseClick;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class MiddleClickCoords extends Module {
   public static boolean activeState = false;

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void onMouseClick(EventMouseClick eventMouseClick) {
      
      MovingObjectPosition movingObjectPosition = mc.objectMouseOver;
         if (movingObjectPosition != null) {
            MovingObjectPosition movingObjectPosition2 = mc.objectMouseOver;
            if (movingObjectPosition2.typeOfHit == MovingObjectType.BLOCK) {
               BlockPos pos = mc.objectMouseOver.getBlockPos();
               StringSelection stringSelection = new StringSelection(pos.getX() + " " + pos.getY() + " " + pos.getZ());
               Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
               clipboard.setContents(stringSelection, null);
               ZeroDayClient.updateString2(
                  "You're looking at \u00a7b" + pos.getX() + " " + pos.getY() + " " + pos.getZ() + "\u00a7r and it has been copied to clipboard!"
               );
            }
         }
   }

   public MiddleClickCoords() {
      super("MiddleClickCoords", "Copy the coordinates of a block you're facing to clipboard.", 0, -13638656, Category.PLAYER);
      
      
      
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
