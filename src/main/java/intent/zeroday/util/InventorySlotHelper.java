package intent.zeroday.util;
import intent.zeroday.util.module.AutoEatBlockHelper;


import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.player.AutoArmor;
import intent.zeroday.module.impl.player.BestSword;
import intent.zeroday.module.impl.player.ChestSteal;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiChest;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public final class InventorySlotHelper {
   public transient ArrayList<Integer> entries = new ArrayList<>();

   public void updateGuiChest(GuiChest guiChest) {
      
      

      for (int idx = 0; idx < guiChest.lowerChestInventory.getSizeInventory(); idx++) {
         ItemStack stack = guiChest.lowerChestInventory.getStackInSlot(idx);
         if (stack != null && this.canAcceptItemStack(stack)) {
            this.entries.add(idx);
         }
      }
   }

   public boolean canAcceptGuiChest(GuiChest guiChest2) {
      
      
      if (ZeroDayClient.minecraft.thePlayer == null) {
         return false;
      }

      for (int idx = 0; idx < guiChest2.lowerChestInventory.getSizeInventory(); idx++) {
         ItemStack stack2 = guiChest2.lowerChestInventory.getStackInSlot(idx);
         if (stack2 != null && (!((ChestSteal)ZeroDayClient.resolveModule("ChestSteal")).prioritySetting.isEnabled() || this.canAcceptItemStack(stack2))) {
            return false;
         }
      }

      return true;
   }

   public boolean canAcceptItemStack(ItemStack stack3) {
      
      
      
      
      
      
      boolean enabled = false;
      boolean enabled2 = ((ChestSteal)ZeroDayClient.resolveModule("ChestSteal")).prioritySetting.isEnabled();
         if (!enabled2) {
            enabled = true;
         }

         boolean matchesType = stack3.getItem() instanceof ItemMonsterPlacer;
         if (matchesType) {
            enabled = true;
         }

         boolean matchesType2 = stack3.getItem() instanceof ItemArmor;
         if (matchesType2) {
            enabled = ZeroDayClient.computeObjectFromClass(AutoArmor.class).canAcceptItemStack(stack3)
               || ZeroDayClient.computeObjectFromClass(AutoArmor.class).canAcceptItemStack2(stack3);
         }

         boolean matchesType3 = stack3.getItem() instanceof ItemPotion;
         if (matchesType3) {
            enabled = true;
         }

         boolean matchesType4 = stack3.getItem() instanceof ItemFood;
         if (matchesType4) {
            enabled = true;
         }

         boolean matchesType5 = stack3.getItem() instanceof ItemBow;
         if (matchesType5) {
            enabled = true;
         }

         boolean matchesType6 = stack3.getItem() instanceof ItemFlintAndSteel;
         if (matchesType6) {
            enabled = true;
         }

         boolean matchesType7 = stack3.getItem() instanceof ItemBlock;
         if (matchesType7) {
            enabled = true;
         }

         int idFromItem = Item.getIdFromItem(stack3.getItem());
         short shortData = 346;
         int value = idFromItem;
         if (value == shortData) {
            enabled = true;
         }

         int idFromItem2 = Item.getIdFromItem(stack3.getItem());
         short shortData2 = 327;
         int value2 = idFromItem2;
         if (value2 == shortData2) {
            enabled = true;
         }

         int idFromItem3 = Item.getIdFromItem(stack3.getItem());
         short shortData3 = 326;
         int value3 = idFromItem3;
         if (value3 == shortData3) {
            enabled = true;
         }

         if (Item.getIdFromItem(stack3.getItem()) == 262) {
            enabled = true;
         }

         boolean matchesType8 = stack3.getItem() instanceof ItemSword;
         if (matchesType8) {
            float amountF = BestSword.resolveAngle(stack3) + ((ItemSword)stack3.getItem()).getDamageVsEntity();
            ItemStack stack4 = AutoEatBlockHelper.getIndex7() != -1 ? Minecraft.getMinecraft().thePlayer.inventory.getStackInSlot(AutoEatBlockHelper.getIndex7()) : null;
            float amountF2 = stack4 == null ? 0.0F : BestSword.resolveAngle(stack4) + ((ItemSword)stack4.getItem()).getDamageVsEntity();
            enabled = amountF > amountF2;
         }

         boolean matchesType9 = stack3.getItem() instanceof ItemPickaxe;
         if (matchesType9) {
            enabled = true;
         }

         boolean matchesType10 = stack3.getItem() instanceof ItemAxe;
         if (matchesType10) {
            enabled = true;
         }

         boolean matchesType11 = stack3.getItem() instanceof ItemEnderPearl;
         if (matchesType11) {
            enabled = true;
         }

         return enabled;
   }
}
