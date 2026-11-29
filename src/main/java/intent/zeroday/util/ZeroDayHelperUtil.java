package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;

public final class ZeroDayHelperUtil {
   // $VF: Irreducible bytecode was duplicated to produce valid code
   public boolean isActive() {
      
      int value = 9;
      
      if ((value >= 45)) {
         return true;
      }

      do {
         ItemStack stack = Minecraft.getMinecraft().thePlayer.inventoryContainer.getSlot(value).getStack();
         if (stack == null) {
            return false;
         }
      } while (++value < 45);

      return true;
   }
}
