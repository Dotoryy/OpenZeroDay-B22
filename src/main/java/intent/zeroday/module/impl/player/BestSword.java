package intent.zeroday.module.impl.player;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;

public final class BestSword extends Module {
   public static boolean activeState = false;

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         this.updateState2();
         super.updateState();
      }
   }

   public void updateState2() {
      
      
      
      ItemStack stack = mc.thePlayer.getCurrentEquippedItem();
         if (stack != null) {
            Item item2 = mc.thePlayer.getCurrentEquippedItem().getItem();
            if (item2 instanceof ItemSword) {
               ItemSword itemSword = (ItemSword)mc.thePlayer.getCurrentEquippedItem().getItem();

               for (int idx = 0; idx < 45; idx++) {
                  Slot slot = mc.thePlayer.inventoryContainer.getSlot(idx);
                  if (slot.getHasStack()) {
                     Item item3 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack().getItem();
                     if (item3 instanceof ItemSword) {
                        float amountF = resolveAngle(mc.thePlayer.inventoryContainer.getSlot(idx).getStack()) + ((ItemSword)item3).getDamageVsEntity();
                        float amountF2 = resolveAngle(mc.thePlayer.getCurrentEquippedItem()) + itemSword.getDamageVsEntity();
                        if (amountF > amountF2) {
                           this.handleIndex(idx, mc.thePlayer.inventory.currentItem);
                           this.resetState2();
                           break;
                        }
                     }
                  }
               }
            }
         }
   }

   protected void handleIndex(int value, int value2) {
      
      
      mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, value2, 2, mc.thePlayer);
   }

   public BestSword() {
      super("BestSword", "Automatically switch to whatever sword in hotbar is most powerful.", 0, -13638656, Category.PLAYER);
      
      
      
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public static final float resolveAngle(ItemStack stack2) {
      
      
      return (
            !(stack2.getItem() instanceof ItemSword)
               ? 0.0F
               : EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, stack2) * 1.25F
         )
         + (!(stack2.getItem() instanceof ItemSword) ? 0.0F : EnchantmentHelper.getEnchantmentLevel(Enchantment.fireAspect.effectId, stack2) * 1.0F);
   }
}
