package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;

public final class MinecraftUtilHandler {
   private static Minecraft minecraft = Minecraft.getMinecraft();

   public static final boolean canAcceptItemStack(ItemStack stack) {
      return stack == null;
   }

   public static final boolean canAcceptIndex(int value) {
      return minecraft.thePlayer.inventory.getStackInSlot(value) == null;
   }

   public static final boolean canAcceptItemStack2(ItemStack stack2) {
      
      
      
      

      for (int idx = 0; idx < 9; idx++) {
         if (canAcceptIndex(idx)) {
            minecraft.thePlayer.sendQueue.addToSendQueue(new C10PacketCreativeInventoryAction(36 + idx, stack2));
            return true;
         }
      }

      return false;
   }
}
