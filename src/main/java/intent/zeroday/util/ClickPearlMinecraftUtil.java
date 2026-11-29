package intent.zeroday.util;

import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public final class ClickPearlMinecraftUtil {
   public static Minecraft minecraft = Minecraft.getMinecraft();

   public static final int transformIndex(int value) {
      
      

      for (int idx = 9; idx <= 35; idx++) {
         if (Minecraft.getMinecraft().thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack = Minecraft.getMinecraft().thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack != null && Item.getIdFromItem(stack.getItem()) == value && canAcceptItemStack(stack)) {
               return idx;
            }
         }
      }

      return -1;
   }

   public static final void handleIndex(int value, int value2, boolean enabled) {
      
      
      Minecraft.getMinecraft()
         .playerController
         .windowClick(Minecraft.getMinecraft().thePlayer.inventoryContainer.windowId, value, value2, enabled ? 1 : 0, Minecraft.getMinecraft().thePlayer);
   }

   public static final boolean canAcceptItemStack(ItemStack stack2) {
      
      
      if (stack2 != null && stack2.getItem() instanceof ItemPotion) {
         ItemPotion itemPotion = (ItemPotion)stack2.getItem();
         if (ItemPotion.isSplash(stack2.getItemDamage())) {
            for (Object target : itemPotion.getEffects(stack2)) {
               PotionEffect potionEffect = (PotionEffect)target;
               if (potionEffect.getPotionID() == Potion.heal.getId()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static final int transformIndex2(int value) {
      for (int idx = 9; idx <= 35; idx++) {
         if (Minecraft.getMinecraft().thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack3 = Minecraft.getMinecraft().thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack3 != null && Item.getIdFromItem(stack3.getItem()) == value) {
               return idx;
            }
         }
      }

      return -1;
   }

   public static final int transformIndex3(int value, int value2) {
      if (value2 == 0) {
         for (int idx = 36; idx <= 44; idx++) {
            ItemStack stack4 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack4 != null && Item.getIdFromItem(stack4.getItem()) == value) {
               return idx;
            }
         }
      } else if (value2 == 1) {
         for (int idx2 = 36; idx2 <= 44; idx2++) {
            ItemStack stack5 = minecraft.thePlayer.inventoryContainer.getSlot(idx2).getStack();
            if (stack5 != null && Item.getIdFromItem(stack5.getItem()) == value) {
               return idx2 - 36;
            }
         }
      }

      return -1;
   }

   public static final void sendPacketUpdate() {
      
      
      

      for (int idx = 0; idx < 44; idx++) {
         try {
            byte byteData;
            label25: {
               try {
                  if (idx < 9) {
                     byteData = 36;
                     break label25;
                  }
               } catch (Exception ex) {
                  throw ex;
               }

               byteData = 0;
            }

            byte byteData2 = byteData;
            Minecraft.getMinecraft()
               .thePlayer
               .sendQueue
               .addToSendQueue(new C10PacketCreativeInventoryAction(idx + byteData2, Minecraft.getMinecraft().thePlayer.inventory.mainInventory[idx]));
         } catch (Exception ex2) {
         }
      }
   }

   public static final int transformIndex4(int value, int value2) {
      
      
      if (value2 == 0) {
         for (int idx = 36; idx <= 44; idx++) {
            ItemStack stack6 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack6 != null && Item.getIdFromItem(stack6.getItem()) == value && canAcceptItemStack(stack6)) {
               return idx;
            }
         }
      } else if (value2 == 1) {
         for (int idx2 = 36; idx2 <= 44; idx2++) {
            ItemStack stack7 = minecraft.thePlayer.inventoryContainer.getSlot(idx2).getStack();
            if (stack7 != null && Item.getIdFromItem(stack7.getItem()) == value && canAcceptItemStack(stack7)) {
               return idx2 - 36;
            }
         }
      }

      return -1;
   }

   public static final int transformIndex5(int value) {
      if (value == 0) {
         for (int idx = 36; idx <= 44; idx++) {
            ItemStack stack8 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack8 == null) {
               return idx;
            }
         }
      } else if (value == 1) {
         for (int idx2 = 36; idx2 <= 44; idx2++) {
            ItemStack stack9 = minecraft.thePlayer.inventoryContainer.getSlot(idx2).getStack();
            if (stack9 == null) {
               return idx2;
            }
         }
      }

      return -1;
   }

   public static final int transformIndex6(int value, int... intValArr) {
      
      if (value == 0) {
         for (int idx = 9; idx <= 35; idx++) {
            ItemStack stack10 = minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack10 == null) {
               return idx;
            }

            int[] intValArr2 = intValArr;
            int length = intValArr.length;

            for (int idx2 = 0; idx2 < length; idx2++) {
               int value2 = intValArr2[idx2];
               if (Item.getIdFromItem(stack10.getItem()) == value2) {
                  return idx;
               }
            }
         }
      } else if (value == 1) {
         for (int idx3 = 36; idx3 <= 44; idx3++) {
            ItemStack stack11 = minecraft.thePlayer.inventoryContainer.getSlot(idx3).getStack();
            if (stack11 == null) {
               return idx3;
            }
         }
      }

      return -1;
   }
}
