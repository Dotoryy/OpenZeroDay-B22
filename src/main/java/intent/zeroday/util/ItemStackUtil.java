package intent.zeroday.util;

import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class ItemStackUtil {
   public static ItemStack itemStack = new ItemStack((Item)null);

   public static final boolean canAcceptItemStack(ItemStack stack) {
      

      ItemStack stack2 = stack;
      if (stack2 == null) {
         return true;
      }

      ItemStack stack3 = stack;
      if (stack3 == itemStack) {
         return true;
      }

      Item item2 = stack.item;
      if (item2 != null && stack.item != Item.getItemFromBlock(Blocks.air)) {
         int stackSize = stack.stackSize;
         if (stackSize <= 0) {
            return true;
         }

         int itemDamage = stack.itemDamage;
         return itemDamage < -32768 || stack.itemDamage > 65535;
      } else {
         return true;
      }
   }

   public static final int resolveIndex(ItemStack stack4) {
      return canAcceptItemStack(stack4) ? 0 : stack4.stackSize;
   }
}
