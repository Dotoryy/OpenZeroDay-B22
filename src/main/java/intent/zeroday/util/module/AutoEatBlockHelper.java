package intent.zeroday.util.module;

import intent.zeroday.ZeroDayClient;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public final class AutoEatBlockHelper {
   public int getIndex() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack != null && stack.getItem() instanceof ItemSoup) {
            return idx;
         }
      }

      return -999;
   }

   public int getIndex2() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack2 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack2 != null && stack2.getItem() == Items.skull) {
            return idx;
         }
      }

      return -999;
   }

   public static final int getIndex3() {
      
      
      
      float amountF = -1.0F;
      int value = -1;

         for (int idx = 0; idx < 45; idx++) {
            ItemStack stack3 = Minecraft.getMinecraft().thePlayer.inventory.getStackInSlot(idx);
            ItemStack stack4 = stack3;
            if (stack4 != null) {
               Item item2 = stack3.getItem();
               if (item2 instanceof ItemSword) {
                  ItemSword itemSword = (ItemSword)stack3.getItem();
                  float amountF2 = itemSword.getMaxDamage() + EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, stack3) * 1.25F;
                  float amountF3;
                  int value2 = (amountF3 = amountF2 - amountF) == 0.0F ? 0 : (amountF3 < 0.0F ? -1 : 1);
                  if (value2 > 0) {
                     amountF = amountF2;
                     value = idx;
                  }
               }
            }
         }

         return value;
   }

   public void updateIndex(int value) {
      ZeroDayClient.minecraft.thePlayer.inventory.currentItem = value;
   }

   public static final int resolveIndex(Block block2) {
      float amountF = -1.0F;
      int value = -1;

      for (int idx = 0; idx < 9; idx++) {
         ItemStack stack5 = Minecraft.getMinecraft().thePlayer.inventory.getStackInSlot(idx);
         if (stack5 != null) {
            float strVsBlock = stack5.getItem().getStrVsBlock(stack5, block2);
            if (strVsBlock > amountF) {
               amountF = strVsBlock;
               value = idx;
            }
         }
      }

      return value;
   }

   public boolean isActive() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack6 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack6 != null && stack6.getItem() instanceof ItemSpade) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive2() {
      for (int idx = 36; idx <= 44; idx++) {
         ItemStack stack7 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack7 != null && stack7.getItem() instanceof ItemAxe) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive3() {
      for (int idx = 36; idx <= 44; idx++) {
         ItemStack stack8 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack8 != null && stack8.getItem() instanceof ItemSpade) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive4() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack9 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack9 != null && stack9.getItem() instanceof ItemSoup) {
            return true;
         }
      }

      return false;
   }

   public int getIndex4() {
      for (int idx = 36; idx <= 44; idx++) {
         ItemStack stack10 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack10 != null) {
            if (Item.getIdFromItem(stack10.getItem()) == 17) {
               return idx;
            }

            if (Item.getIdFromItem(stack10.getItem()) == 162) {
               return idx;
            }
         }
      }

      return -999;
   }

   public boolean isActive5() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack11 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack11 != null && stack11.getItem() instanceof ItemPickaxe) {
            return true;
         }
      }

      return false;
   }

   public int getIndex5() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack12 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack12 != null && stack12.getItem() == Items.golden_apple) {
            return idx;
         }
      }

      return -999;
   }

   public boolean isActive6() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack13 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack13 != null && stack13.getItem() == Items.golden_apple) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive7() {
      for (int idx = 36; idx <= 44; idx++) {
         ItemStack stack14 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack14 != null && stack14.getItem() instanceof ItemPickaxe) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive8() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack15 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack15 != null && stack15.getItem() instanceof ItemPotion) {
            return true;
         }
      }

      return false;
   }

   public int getIndex6() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack16 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack16 != null && stack16.getItem() instanceof ItemEnderPearl) {
            return idx;
         }
      }

      return -999;
   }

   public static final int getIndex7() {
      
      
      float amountF = -1.0F;
      int value = -1;

      for (int idx = 0; idx < 9; idx++) {
         ItemStack stack17 = Minecraft.getMinecraft().thePlayer.inventory.getStackInSlot(idx);
         if (stack17 != null && stack17.getItem() instanceof ItemSword) {
            ItemSword itemSword2 = (ItemSword)stack17.getItem();
            float amountF2 = itemSword2.getMaxDamage() + EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, stack17) * 1.25F;
            if (amountF2 > amountF) {
               amountF = amountF2;
               value = idx;
            }
         }
      }

      return value;
   }

   public int getIndex8() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack18 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack18 != null && stack18.getItem() instanceof ItemPotion) {
            return idx;
         }
      }

      return -999;
   }

   public boolean isActive9() {
      for (int idx = 0; idx < 9; idx++) {
         if (ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx) == null) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive10() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack19 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack19 != null && stack19.getItem() instanceof ItemFishingRod) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive11() {
      for (int idx = 9; idx <= 35; idx++) {
         ItemStack stack20 = ZeroDayClient.minecraft.thePlayer.inventoryContainer.getSlot(idx).getStack();
         if (stack20 != null && stack20.getItem() instanceof ItemAxe) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive12() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack21 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack21 != null && stack21.getItem() instanceof ItemFood && ((ItemFood)stack21.getItem()).potionId != 17 && ((ItemFood)stack21.getItem()).potionId != 19) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive13() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack22 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack22 != null && stack22.getItem() == Items.water_bucket) {
            return true;
         }
      }

      return false;
   }

   public boolean isActive14() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack23 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack23 != null && stack23.getItem() == Items.skull) {
            return true;
         }
      }

      return false;
   }

   public int getIndex9() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack24 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack24 != null && stack24.getItem() instanceof ItemBucket) {
            return idx;
         }
      }

      return -999;
   }

   public int getIndex10() {
      for (int idx = 0; idx <= 9; idx++) {
         ItemStack stack25 = ZeroDayClient.minecraft.thePlayer.inventory.getStackInSlot(idx);
         if (stack25 != null && stack25.getItem() instanceof ItemFood && ((ItemFood)stack25.getItem()).potionId != 17 && ((ItemFood)stack25.getItem()).potionId != 19) {
            return idx;
         }
      }

      return -999;
   }
}
