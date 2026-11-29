package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import intent.zeroday.util.module.KillAuraCubecraftUtil;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemGlassBottle;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public final class InvManager extends Module {
   public transient NumberSetting leaveBlocksSetting;
   public transient BooleanSetting manageFoodSetting;
   public static int count = 41;
   public static int count2 = 42;
   public transient NumberSetting msSetting;
   public static int count3 = 38;
   public static int count4 = 36;
   public static boolean activeState = false;
   public transient BooleanSetting cleanInventorySetting;
   public static int count5 = 40;
   public transient BooleanSetting autoDisableSetting;
   public static int count6 = 37;
   public transient BooleanSetting throwBowsSetting;
   public transient BooleanSetting keepBestWeaponSetting;
   transient TimerUtil timerUtil;
   public transient ModeSetting alwaysSetting;
   public static int count7 = 39;
   public transient BooleanSetting whileStillSetting;

   private float resolveAngle(ItemStack stack) {
      
      
      
      Item item2 = stack.getItem();
      if (!(item2 instanceof ItemTool)) {
         return 0.0F;
      }

      String unlocalizedName = item2.getUnlocalizedName();
      ItemTool itemTool = (ItemTool)item2;
      float amountF = 1.0F;
      if (item2 instanceof ItemPickaxe) {
         amountF = itemTool.getStrVsBlock(stack, Blocks.stone);
         if (unlocalizedName.toLowerCase().contains("gold")) {
            amountF -= 5.0F;
         }
      } else if (item2 instanceof ItemSpade) {
         amountF = itemTool.getStrVsBlock(stack, Blocks.dirt);
         if (unlocalizedName.toLowerCase().contains("gold")) {
            amountF -= 5.0F;
         }
      } else {
         if (!(item2 instanceof ItemAxe)) {
            return 1.0F;
         }

         amountF = itemTool.getStrVsBlock(stack, Blocks.log);
         if (unlocalizedName.toLowerCase().contains("gold")) {
            amountF -= 5.0F;
         }
      }

      amountF = (float)(amountF + EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, stack) * (0.0075));
      return (float)(amountF + EnchantmentHelper.getEnchantmentLevel(Enchantment.unbreaking.effectId, stack) / (100.0));
   }

   private void updateIndex(int value) {
      
      

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack2 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack2 != null
               && stack2.getItem() != null
               && stack2.getItem() instanceof ItemBlock
               && ((ItemBlock)stack2.getItem()).getBlock().isBlockNormalCube()
               && count2 != idx) {
               if (!mc.thePlayer.inventoryContainer.getSlot(count2).getHasStack()) {
                  this.sendIndex(idx, count2 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               } else if (mc.thePlayer.inventoryContainer.getSlot(count2).getStack() == null
                  || !(mc.thePlayer.inventoryContainer.getSlot(count2).getStack().getItem() instanceof ItemBlock)
                  || !((ItemBlock)mc.thePlayer.inventoryContainer.getSlot(count2).getStack().getItem()).getBlock().isBlockNormalCube()) {
                  this.sendIndex(idx, count2 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               }
            }
         }
      }
   }

   private int getIndex() {
      int value = 0;

      for (int idx = 0; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack3 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            Item item3 = stack3.getItem();
            if (stack3.getItem() instanceof ItemBlock && !Scaffold.oakFence.contains(((ItemBlock)item3).getBlock())) {
               value += stack3.stackSize;
            }
         }
      }

      return value;
   }

   boolean canAcceptIndex(int value) {
      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack4 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            Item item4 = stack4.getItem();
            if (item4 instanceof ItemArmor) {
               ItemArmor itemArmor = (ItemArmor)item4;
               if (value == itemArmor.armorType) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   @Override
   public void updateState() {
      
      
      
      
      
      
      
      
      
      
      
      
      if (this.isEnabled()) {
         long timestampMs = (long)this.msSetting.getValue() + AutoArmor.transformIndex(50, 0);
         this.setDisplayName(this.name + " \u00a77" + this.alwaysSetting.getMode());
         AutoArmor autoArmor = ZeroDayClient.computeObjectFromClass(AutoArmor.class);
         long time = autoArmor.getTime();
         boolean condition = !this.whileStillSetting.isActive()
            || !mc.thePlayer.isMoving()
               && !mc.gameSettings.keyBindJump.isKeyDown()
               && !mc.gameSettings.keyBindSneak.isKeyDown()
               && !mc.gameSettings.keyBindUseItem.isKeyDown()
               && !mc.thePlayer.isSwingInProgress();
         boolean condition2 = mc.currentScreen == null
            || mc.currentScreen instanceof GuiInventory
            || mc.currentScreen instanceof GuiChat
            || !ZeroDayClient.entries2.isEmpty() && ZeroDayClient.entries2.contains(mc.currentScreen.getClass());
         if (this.timerUtil.hasTimeElapsed(time, false)
            && autoArmor.isEnabled()
            && condition
            && (this.alwaysSetting.is("When Open") ? mc.currentScreen != null && mc.currentScreen instanceof GuiInventory : condition2)) {
            this.updateState2();
         }

         if (autoArmor.isEnabled()) {
            for (int idx = 1; idx < 5; idx++) {
               if (mc.thePlayer.inventoryContainer.getSlot(4 + idx).getHasStack()) {
                  ItemStack stack5 = mc.thePlayer.inventoryContainer.getSlot(4 + idx).getStack();
                  if (!canAcceptItemStack7(stack5, idx)) {
                     return;
                  }
               } else if (this.canAcceptIndex(idx - 1)) {
                  return;
               }
            }
         }

         if ((!this.alwaysSetting.is("When Open") || mc.currentScreen instanceof GuiInventory) && condition) {
            if (mc.currentScreen == null || mc.currentScreen instanceof GuiInventory || mc.currentScreen instanceof GuiChat) {
               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && count4 >= 36) {
                  if (!mc.thePlayer.inventoryContainer.getSlot(count4).getHasStack()) {
                     this.updateIndex6(count4);
                  } else if (!this.canAcceptItemStack6(mc.thePlayer.inventoryContainer.getSlot(count4).getStack())) {
                     this.updateIndex6(count4);
                  }
               }

               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && count7 >= 36) {
                  this.updateIndex3(count7);
               }

               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && count >= 36) {
                  this.updateIndex4(count);
               }

               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && count6 >= 36) {
                  this.updateIndex7(count6);
               }

               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && count3 >= 36) {
                  this.updateIndex2(count3);
               }

               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && count2 >= 36) {
                  this.updateIndex(count2);
               }

               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && count5 >= 36) {
                  this.updateIndex5(count5);
               }

               if (this.timerUtil.hasTimeElapsed(timestampMs, false) && this.cleanInventorySetting.isEnabled()) {
                  for (int idx2 = 9; idx2 < 45; idx2++) {
                     if (mc.thePlayer.inventoryContainer.getSlot(idx2).getHasStack()) {
                        ItemStack stack6 = mc.thePlayer.inventoryContainer.getSlot(idx2).getStack();
                        if (this.canAcceptItemStack2(stack6, idx2)) {
                           this.sendIndex2(idx2);
                           this.timerUtil.reset();
                           this.resetState2();
                           if (timestampMs > 0L) {
                              break;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void updateIndex2(int value) {
      
      

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack7 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack7 != null && stack7.getItem() != null && stack7.getItem() == Items.ender_pearl && count3 != idx) {
               if (!mc.thePlayer.inventoryContainer.getSlot(count3).getHasStack()) {
                  this.sendIndex(idx, count3 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               } else if (mc.thePlayer.inventoryContainer.getSlot(count3).getStack() == null
                  || mc.thePlayer.inventoryContainer.getSlot(count3).getStack().getItem() != Items.ender_pearl) {
                  this.sendIndex(idx, count3 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               }
            }
         }
      }
   }

   private boolean canAcceptItemStack(ItemStack stack8) {
      
      
      
      Item item5 = stack8.getItem();
      if (!(item5 instanceof ItemAxe)) {
         return false;
      }

      float amountF = this.resolveAngle(stack8);

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack9 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.resolveAngle(stack9) > amountF && stack9.getItem() instanceof ItemAxe && !this.canAcceptItemStack6(stack8)) {
               return false;
            }
         }
      }

      return true;
   }

   private void updateIndex3(int value) {
      
      
      
      

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack10 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.canAcceptItemStack4(stack10) && count7 != idx && !this.canAcceptItemStack6(stack10)) {
               if (!mc.thePlayer.inventoryContainer.getSlot(count7).getHasStack()) {
                  this.sendIndex(idx, count7 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               } else if (!this.canAcceptItemStack4(mc.thePlayer.inventoryContainer.getSlot(count7).getStack())) {
                  this.sendIndex(idx, count7 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               }
            }
         }
      }
   }

   public void sendIndex(int value, int value2) {
      
      
      
      if (this.alwaysSetting.getMode().equals("Bypass") && !(mc.currentScreen instanceof GuiInventory) && !AutoArmor.hasStatus) {
         mc.getNetHandler().addToSendQueue(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
      } else {
         mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, value2, 2, mc.thePlayer);
         if (this.alwaysSetting.getMode().equals("Bypass") && !(mc.currentScreen instanceof GuiInventory) && AutoArmor.hasStatus) {
            mc.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(mc.thePlayer.openContainer.windowId));
         }
      }
   }

   public InvManager() {
      super("InvManager", "Cleans and organizes inventory.", 0, -13638656, Category.PLAYER);
      
      
      
      this.throwBowsSetting = new BooleanSetting("Throw Bows", true, this);
      this.manageFoodSetting = new BooleanSetting("Manage Food", true, this);
      this.keepBestWeaponSetting = new BooleanSetting("Keep Best Weapon", true, this);
      this.cleanInventorySetting = new BooleanSetting("Clean Inventory", true, this);
      this.whileStillSetting = new BooleanSetting("While Still", false, this);
      this.autoDisableSetting = new BooleanSetting("Auto Disable", false, this);
      this.alwaysSetting = new ModeSetting("Mode", this, "Bypass", "When Open", "Always");
      this.leaveBlocksSetting = new NumberSetting("Leave Blocks", 64.0, 0.0, 512.0, 8.0, this);
      this.msSetting = new NumberSetting("Throw Delay", 50.0, 50.0, 300.0, 10.0, "ms", this);
      this.timerUtil = new TimerUtil();
      this.updateState13();
   }

   private float resolveAngle2(ItemStack stack11) {
      
      
      float amountF = 0.0F;
      Item item6 = stack11.getItem();
      if (item6 instanceof ItemTool) {
         ItemTool itemTool2 = (ItemTool)item6;
         amountF += itemTool2.damageVsEntity;
      }

      if (item6 instanceof ItemSword) {
         ItemSword itemSword = (ItemSword)item6;
         amountF += itemSword.attackDamage;
      }

      return amountF
         + (
            EnchantmentHelper.getEnchantmentLevel(Enchantment.sharpness.effectId, stack11) * 1.25F
               + EnchantmentHelper.getEnchantmentLevel(Enchantment.fireAspect.effectId, stack11) * 1.0F
         );
   }

   public void sendIndex2(int value) {
      
      
      
      if (this.alwaysSetting.getMode().equals("Bypass") && !(mc.currentScreen instanceof GuiInventory) && !AutoArmor.hasStatus) {
         mc.getNetHandler().addToSendQueue(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
      } else {
         mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, 1, 4, mc.thePlayer);
         if (this.alwaysSetting.getMode().equals("Bypass") && !(mc.currentScreen instanceof GuiInventory) && AutoArmor.hasStatus) {
            mc.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(mc.thePlayer.openContainer.windowId));
         }
      }
   }

   private void updateIndex4(int value) {
      
      
      
      

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack12 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.canAcceptItemStack3(stack12) && count != idx && !this.canAcceptItemStack6(stack12)) {
               if (!mc.thePlayer.inventoryContainer.getSlot(count).getHasStack()) {
                  this.sendIndex(idx, count - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               } else if (!this.canAcceptItemStack3(mc.thePlayer.inventoryContainer.getSlot(count).getStack())) {
                  this.sendIndex(idx, count - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               }
            }
         }
      }
   }

   public boolean canAcceptItemStack2(ItemStack stack13, int value) {
      
      
      
      
      
      
      
      
      
      
      
      if (stack13.getDisplayName().toLowerCase().contains("(right click)")) {
         return false;
      }

      if ((value != count4 || !this.canAcceptItemStack6(mc.thePlayer.inventoryContainer.getSlot(count4).getStack()))
         && (
            value != count7
               || !this.canAcceptItemStack4(mc.thePlayer.inventoryContainer.getSlot(count7).getStack())
               || count7 < 0
         )
         && (value != count5 || !this.canAcceptItemStack(mc.thePlayer.inventoryContainer.getSlot(count5).getStack()) || count5 < 0)
         && (
            value != count6
               || mc.thePlayer.inventoryContainer.getSlot(count6).getStack() == null
               || mc.thePlayer.inventoryContainer.getSlot(count6).getStack().getItem() != Items.golden_apple
               || count6 < 0
         )
         && (
            value != count3
               || mc.thePlayer.inventoryContainer.getSlot(count3).getStack() == null
               || mc.thePlayer.inventoryContainer.getSlot(count3).getStack().getItem() != Items.ender_pearl
               || count3 < 0
         )
         && (
            value != count2
               || mc.thePlayer.inventoryContainer.getSlot(count2).getStack() == null
               || !(mc.thePlayer.inventoryContainer.getSlot(count2).getStack().getItem() instanceof ItemBlock)
               || !((ItemBlock)mc.thePlayer.inventoryContainer.getSlot(count2).getStack().getItem()).getBlock().isBlockNormalCube()
               || count2 < 0
         )
         && (
            value != count
               || !this.canAcceptItemStack3(mc.thePlayer.inventoryContainer.getSlot(count).getStack())
               || count < 0
         )) {
         if (stack13.getItem() instanceof ItemArmor) {
            for (int idx = 1; idx < 5; idx++) {
               if (mc.thePlayer.inventoryContainer.getSlot(4 + idx).getHasStack()) {
                  ItemStack stack14 = mc.thePlayer.inventoryContainer.getSlot(4 + idx).getStack();
                  if (canAcceptItemStack7(stack14, idx)) {
                     continue;
                  }
               }

               if (canAcceptItemStack7(stack13, idx)) {
                  return false;
               }
            }
         }

         if (!(stack13.getItem() instanceof ItemBlock)
            || !(this.getIndex() > this.leaveBlocksSetting.getValue())
               && !Scaffold.oakFence.contains(((ItemBlock)stack13.getItem()).getBlock())) {
            if (stack13.getItem() instanceof ItemPotion && this.canAcceptItemStack5(stack13)) {
               return true;
            } else if (stack13.getItem() instanceof ItemFood && this.manageFoodSetting.isEnabled() && !(stack13.getItem() instanceof ItemAppleGold)) {
               return true;
            } else if (stack13.getItem() instanceof ItemHoe
               || stack13.getItem() instanceof ItemTool
               || stack13.getItem() instanceof ItemSword
               || stack13.getItem() instanceof ItemArmor) {
               return true;
            } else {
               return (stack13.getItem() instanceof ItemBow || stack13.getItem().getUnlocalizedName().contains("arrow")) && this.throwBowsSetting.isEnabled()
                  ? true
                  : stack13.getItem().getUnlocalizedName().contains("tnt")
                     || stack13.getItem().getUnlocalizedName().contains("stick")
                     || stack13.getItem().getUnlocalizedName().contains("egg")
                     || stack13.getItem().getUnlocalizedName().contains("string")
                     || stack13.getItem().getUnlocalizedName().contains("cake")
                     || stack13.getItem().getUnlocalizedName().contains("mushroom")
                     || stack13.getItem().getUnlocalizedName().contains("flint")
                     || stack13.getItem().getUnlocalizedName().contains("compass") && !KillAuraCubecraftUtil.isActive2()
                     || stack13.getItem().getUnlocalizedName().contains("dyePowder")
                     || stack13.getItem().getUnlocalizedName().contains("feather")
                     || stack13.getItem().getUnlocalizedName().contains("bucket")
                     || stack13.getItem().getUnlocalizedName().contains("chest") && !stack13.getDisplayName().toLowerCase().contains("collect")
                     || stack13.getItem().getUnlocalizedName().contains("snow")
                     || stack13.getItem().getUnlocalizedName().contains("fish")
                     || stack13.getItem().getUnlocalizedName().contains("enchant")
                     || stack13.getItem().getUnlocalizedName().contains("exp")
                     || stack13.getItem().getUnlocalizedName().contains("shears")
                     || stack13.getItem().getUnlocalizedName().contains("anvil")
                     || stack13.getItem().getUnlocalizedName().contains("torch")
                     || stack13.getItem().getUnlocalizedName().contains("seeds")
                     || stack13.getItem().getUnlocalizedName().contains("leather")
                     || stack13.getItem().getUnlocalizedName().contains("reeds")
                     || stack13.getItem().getUnlocalizedName().contains("skull")
                     || stack13.getItem().getUnlocalizedName().contains("record")
                     || stack13.getItem().getUnlocalizedName().contains("snowball")
                     || stack13.getItem() instanceof ItemGlassBottle
                     || stack13.getItem().getUnlocalizedName().contains("piston");
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public void updateState2() {
      
      
      
      
      

      for (int idx = 1; idx < 5; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(4 + idx).getHasStack()) {
            ItemStack stack15 = mc.thePlayer.inventoryContainer.getSlot(4 + idx).getStack();
            if (canAcceptItemStack7(stack15, idx)) {
               continue;
            }

            this.sendIndex2(4 + idx);
            this.resetState2();
         }

         for (int idx2 = 9; idx2 < 45; idx2++) {
            if (mc.thePlayer.inventoryContainer.getSlot(idx2).getHasStack()) {
               ItemStack stack16 = mc.thePlayer.inventoryContainer.getSlot(idx2).getStack();
               if (canAcceptItemStack7(stack16, idx) && resolveAngle3(stack16) > 0.0F) {
                  this.sendIndex3(idx2);
                  this.resetState2();
                  this.timerUtil.reset();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               }
            }
         }
      }
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      if (!eventNetworkPacket.isPost()) {
         if (eventNetworkPacket.getPacket() instanceof C16PacketClientStatus) {
            C16PacketClientStatus c16PacketClientStatus = (C16PacketClientStatus)eventNetworkPacket.getPacket();
            boolean condition = c16PacketClientStatus.getStatus() == EnumState.OPEN_INVENTORY_ACHIEVEMENT;
            if (condition) {
               AutoArmor.hasStatus = true;
            }
         }

         if (eventNetworkPacket.getPacket() instanceof C0DPacketCloseWindow) {
            C0DPacketCloseWindow c0DPacketCloseWindow = (C0DPacketCloseWindow)eventNetworkPacket.getPacket();
            if (c0DPacketCloseWindow.windowId == mc.thePlayer.inventoryContainer.windowId) {
               AutoArmor.hasStatus = false;
            }
         }
      }
   }

   private boolean canAcceptItemStack3(ItemStack stack17) {
      
      
      Item item7 = stack17.getItem();
      if (!(item7 instanceof ItemSpade)) {
         return false;
      }

      float amountF = this.resolveAngle(stack17);

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack18 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.resolveAngle(stack18) > amountF && stack18.getItem() instanceof ItemSpade) {
               return false;
            }
         }
      }

      return true;
   }

   public static final float resolveAngle3(ItemStack stack19) {
      
      
      float amountF = 0.0F;
      if (stack19.getItem() instanceof ItemArmor) {
         ItemArmor itemArmor2 = (ItemArmor)stack19.getItem();
         amountF = (float)(
            amountF
               + (
                  itemArmor2.damageReduceAmount
                     + (100 - itemArmor2.damageReduceAmount) * EnchantmentHelper.getEnchantmentLevel(Enchantment.protection.effectId, stack19)
                        * (0.0075)
               )
         );
         amountF = (float)(amountF + EnchantmentHelper.getEnchantmentLevel(Enchantment.blastProtection.effectId, stack19) / (100.0));
         amountF = (float)(amountF + EnchantmentHelper.getEnchantmentLevel(Enchantment.fireProtection.effectId, stack19) / (100.0));
         amountF = (float)(amountF + EnchantmentHelper.getEnchantmentLevel(Enchantment.thorns.effectId, stack19) / (100.0));
         amountF = (float)(amountF + EnchantmentHelper.getEnchantmentLevel(Enchantment.unbreaking.effectId, stack19) / (50.0));
         amountF = (float)(amountF + EnchantmentHelper.getEnchantmentLevel(Enchantment.projectileProtection.effectId, stack19) / (100.0));
      }

      return amountF;
   }

   private boolean canAcceptItemStack4(ItemStack stack20) {
      
      
      Item item8 = stack20.getItem();
      if (!(item8 instanceof ItemPickaxe)) {
         return false;
      }

      float amountF = this.resolveAngle(stack20);

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack21 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.resolveAngle(stack21) > amountF && stack21.getItem() instanceof ItemPickaxe) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean canAcceptItemStack5(ItemStack stack22) {
      
      
      if (stack22 != null && stack22.getItem() instanceof ItemPotion) {
         ItemPotion itemPotion = (ItemPotion)stack22.getItem();
         if (itemPotion.getEffects(stack22) == null) {
            return true;
         }

         for (Object target : itemPotion.getEffects(stack22)) {
            PotionEffect potionEffect = (PotionEffect)target;
            if (potionEffect.getPotionID() == Potion.poison.getId()
               || potionEffect.getPotionID() == Potion.harm.getId()
               || potionEffect.getPotionID() == Potion.moveSlowdown.getId()
               || potionEffect.getPotionID() == Potion.weakness.getId()) {
               return true;
            }
         }
      }

      return false;
   }

   private void updateIndex5(int value) {
      
      
      
      

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack23 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.canAcceptItemStack(stack23) && count5 != idx && !this.canAcceptItemStack6(stack23)) {
               if (!mc.thePlayer.inventoryContainer.getSlot(count5).getHasStack()) {
                  this.sendIndex(idx, count5 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               } else if (!this.canAcceptItemStack(mc.thePlayer.inventoryContainer.getSlot(count5).getStack())) {
                  this.sendIndex(idx, count5 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               }
            }
         }
      }
   }

   public boolean canAcceptItemStack6(ItemStack stack24) {
      
      
      float amountF = this.resolveAngle2(stack24);

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack25 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.resolveAngle2(stack25) > amountF && (stack25.getItem() instanceof ItemSword || !this.keepBestWeaponSetting.isEnabled())) {
               return false;
            }
         }
      }

      return stack24.getItem() instanceof ItemSword || !this.keepBestWeaponSetting.isEnabled();
   }

   public static final boolean canAcceptItemStack7(ItemStack stack26, int value) {
      
      
      
      float amountF = resolveAngle3(stack26);
      String str = "";
      if (value == 1) {
         str = "helmet";
      } else if (value == 2) {
         str = "chestplate";
      } else if (value == 3) {
         str = "leggings";
      } else if (value == 4) {
         str = "boots";
      }

      if (!stack26.getUnlocalizedName().contains(str)) {
         return false;
      }

      for (int idx = 5; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack27 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (resolveAngle3(stack27) > amountF && stack27.getUnlocalizedName().contains(str)) {
               return false;
            }
         }
      }

      return true;
   }

   public void updateIndex6(int value) {
      
      
      
      

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack28 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (this.canAcceptItemStack6(stack28)
               && this.resolveAngle2(stack28) > 0.0F
               && (stack28.getItem() instanceof ItemSword || !this.keepBestWeaponSetting.isEnabled())) {
               this.sendIndex(idx, value - 36);
               this.timerUtil.reset();
               this.resetState2();
               break;
            }
         }
      }
   }

   public void sendIndex3(int value) {
      
      
      
      if (this.alwaysSetting.getMode().equals("Bypass") && !(mc.currentScreen instanceof GuiInventory) && !AutoArmor.hasStatus) {
         mc.getNetHandler().addToSendQueue(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
      } else {
         mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, 0, 1, mc.thePlayer);
         if (this.alwaysSetting.getMode().equals("Bypass") && !(mc.currentScreen instanceof GuiInventory) && AutoArmor.hasStatus) {
            mc.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(mc.thePlayer.openContainer.windowId));
         }
      }
   }

   private void updateIndex7(int value) {
      
      

      for (int idx = 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()) {
            ItemStack stack29 = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
            if (stack29 != null && stack29.getItem() != null && stack29.getItem() == Items.golden_apple && count6 != idx) {
               if (!mc.thePlayer.inventoryContainer.getSlot(count6).getHasStack()) {
                  this.sendIndex(idx, count6 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               } else if (mc.thePlayer.inventoryContainer.getSlot(count6).getStack() == null
                  || mc.thePlayer.inventoryContainer.getSlot(count6).getStack().getItem() != Items.golden_apple) {
                  this.sendIndex(idx, count6 - 36);
                  this.timerUtil.reset();
                  this.resetState2();
                  if (this.msSetting.getValue() > 0.0) {
                     return;
                  }
               }
            }
         }
      }
   }
}
