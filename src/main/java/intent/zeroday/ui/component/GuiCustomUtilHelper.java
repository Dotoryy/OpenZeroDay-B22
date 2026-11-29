package intent.zeroday.ui.component;

import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import net.minecraft.client.Minecraft;
import org.apache.commons.lang3.StringUtils;
import org.lwjgl.input.Keyboard;

public final class GuiCustomUtilHelper {
   public static final boolean canAcceptIndex(int value) {
      return value == 30 && isActive2() && !isActive() && !isActive3();
   }

   public static final boolean isActive() {
      return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
   }

   public static final void updateString(String str) {
      if (!StringUtils.isEmpty(str)) {
         try {
            StringSelection stringSelection = new StringSelection(str);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
         } catch (Exception ex) {
         }
      }
   }

   public static final boolean isActive2() {
      

      boolean isRunningOnMac = Minecraft.isRunningOnMac;
      boolean condition;
      if (isRunningOnMac) {
         condition = Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220);
      } else {
         boolean keyDown = Keyboard.isKeyDown(29);
         if (!keyDown) {
            boolean keyDown2 = Keyboard.isKeyDown(157);
            if (!keyDown2) {
               return false;
            }
         }

         condition = true;
      }

      return condition;
   }

   public static final boolean canAcceptIndex2(int value) {
      return value == 45 && isActive2() && !isActive() && !isActive3();
   }

   public static final boolean canAcceptIndex3(int value) {
      return value == 47 && isActive2() && !isActive() && !isActive3();
   }

   public static final boolean canAcceptIndex4(int value) {
      return value == 46 && isActive2() && !isActive() && !isActive3();
   }

   public static final String getString() {
      try {
         Transferable transferable = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);

         try {
            if (transferable == null || !transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
               return "";
            }
         } catch (Exception ex2) {
            throw ex2;
         }

         return (String)transferable.getTransferData(DataFlavor.stringFlavor);
      } catch (Exception ex3) {
         return "";
      }
   }

   public static final boolean isActive3() {
      return Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184);
   }
}
