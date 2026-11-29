package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.util.TimerUtil;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;

public final class AutoArmor extends Module {
   public static boolean activeState = false;
   public static boolean hasStatus;
   public transient BooleanSetting whileStillSetting;
   public transient TimerUtil automaticallyequiparmorasneededTimerUtil;
   public transient BooleanSetting gommeSetting;
   public transient BooleanSetting spoofSetting;

   public void onWalkingPlayer(EventWalkingPlayer eventWalkingPlayer) {
      if (this.gommeSetting.isEnabled()) {
         if (this.getDisplayName() != "AutoArmor \u00a77Gomme") {
            this.setDisplayName("AutoArmor \u00a77Gomme");
         }
      } else if (this.getDisplayName() != "AutoArmor") {
         this.setDisplayName("AutoArmor");
      }
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      if (!eventNetworkPacket.isPost()) {
         if (eventNetworkPacket.getPacket() instanceof C16PacketClientStatus) {
            C16PacketClientStatus c16PacketClientStatus = (C16PacketClientStatus)eventNetworkPacket.getPacket();
            boolean condition = c16PacketClientStatus.getStatus() == EnumState.OPEN_INVENTORY_ACHIEVEMENT;
            if (condition) {
               hasStatus = true;
            }
         }

         if (eventNetworkPacket.getPacket() instanceof C0DPacketCloseWindow) {
            C0DPacketCloseWindow c0DPacketCloseWindow = (C0DPacketCloseWindow)eventNetworkPacket.getPacket();
            if (c0DPacketCloseWindow.windowId == mc.thePlayer.inventoryContainer.windowId) {
               hasStatus = false;
            }
         }
      }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      
      
      
      
      
      
      
      if (mc.thePlayer != null) {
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
         if (mc.thePlayer != null && condition2 && condition) {
            int value = -1;
            double amountD = (-1.0);
            int value2 = -1;

            for (int idx = 9; idx < 45; idx++) {
               ItemStack stack = mc.thePlayer.inventoryContainer.getSlot(idx).getStack();
               if (stack != null && (this.canAcceptItemStack(stack) || this.canAcceptItemStack2(stack) && !this.canAcceptItemStack(stack))) {
                  if (this.canAcceptItemStack2(stack) && value2 == -1) {
                     value2 = this.resolveIndex(stack);
                  }

                  double amountD2 = this.resolveDistance(stack);
                  if (amountD2 >= amountD) {
                     value = idx;
                     amountD = amountD2;
                  }
               }
            }

            if (value != -1 && this.automaticallyequiparmorasneededTimerUtil.hasReached((float)this.getTime())) {
               if (!(mc.currentScreen instanceof GuiInventory) && !hasStatus && this.spoofSetting.isActive()) {
                  mc.getNetHandler().addToSendQueue(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
                  this.resetState2();
                  return;
               }

               if (value2 != -1) {
                  mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, 4 + value2, 0, 4, mc.thePlayer);
                  this.resetState2();
               }

               mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, 0, 1, mc.thePlayer);
               this.resetState2();
               if (!(mc.currentScreen instanceof GuiInventory) && hasStatus && this.spoofSetting.isActive()) {
                  mc.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(mc.thePlayer.inventoryContainer.windowId));
                  this.resetState2();
                  return;
               }

               this.automaticallyequiparmorasneededTimerUtil.reset();
            }
         }
      }
   }

   private double resolveDistance(ItemStack stack2) {
      
      
      return !(stack2.getItem() instanceof ItemArmor)
         ? 0.0
         : ((ItemArmor)stack2.getItem()).damageReduceAmount
            + (100 - ((ItemArmor)stack2.getItem()).damageReduceAmount * 4)
                  * EnchantmentHelper.getEnchantmentLevel(Enchantment.protection.effectId, stack2)
                  * 4
               * (0.0075);
   }

   public static final int transformIndex(int value, int value2) {
      return Math.round(value2 + (float)Math.random() * (value - value2));
   }

   public AutoArmor() {
      super("AutoArmor", "Automatically equip armor as needed.", 0, -13638656, Category.PLAYER);
      
      
      
      this.automaticallyequiparmorasneededTimerUtil = new TimerUtil();
      this.gommeSetting = new BooleanSetting("Gomme", false, this);
      this.spoofSetting = new BooleanSetting("Spoof", false, this);
      this.whileStillSetting = new BooleanSetting("While Still", false, this);
      this.updateState13();
   }

   private int resolveIndex(ItemStack stack3) {
      
      
      
      if (stack3.getItem() instanceof ItemArmor) {
         if (mc.thePlayer.getEquipmentInSlot(1) != null
            && stack3.getUnlocalizedName().contains("boots")
            && this.resolveDistance(stack3) + ((ItemArmor)stack3.getItem()).damageReduceAmount
               > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(1))
                  + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(1).getItem()).damageReduceAmount) {
            return 4;
         }

         if (mc.thePlayer.getEquipmentInSlot(2) != null
            && stack3.getUnlocalizedName().contains("leggings")
            && this.resolveDistance(stack3) + ((ItemArmor)stack3.getItem()).damageReduceAmount
               > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(2))
                  + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(2).getItem()).damageReduceAmount) {
            return 3;
         }

         if (mc.thePlayer.getEquipmentInSlot(3) != null
            && stack3.getUnlocalizedName().contains("chestplate")
            && this.resolveDistance(stack3) + ((ItemArmor)stack3.getItem()).damageReduceAmount
               > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(3))
                  + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(3).getItem()).damageReduceAmount) {
            return 2;
         }

         if (mc.thePlayer.getEquipmentInSlot(4) != null
            && stack3.getUnlocalizedName().contains("helmet")
            && this.resolveDistance(stack3) + ((ItemArmor)stack3.getItem()).damageReduceAmount
               > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(4))
                  + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(4).getItem()).damageReduceAmount) {
            return 1;
         }
      }

      return -1;
   }

   public boolean canAcceptItemStack(ItemStack stack4) {
      
      
      return mc.thePlayer.getEquipmentInSlot(1) == null && stack4.getUnlocalizedName().contains("boots")
         || mc.thePlayer.getEquipmentInSlot(2) == null && stack4.getUnlocalizedName().contains("leggings")
         || mc.thePlayer.getEquipmentInSlot(3) == null && stack4.getUnlocalizedName().contains("chestplate")
         || mc.thePlayer.getEquipmentInSlot(4) == null && stack4.getUnlocalizedName().contains("helmet");
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public boolean canAcceptItemStack2(ItemStack stack5) {
      
      
      
      if (stack5.getItem() instanceof ItemArmor) {
         if (mc.thePlayer.getEquipmentInSlot(1) != null
            && (
               !(mc.thePlayer.getEquipmentInSlot(1).getItem() instanceof ItemArmor)
                  || stack5.getUnlocalizedName().contains("boots")
                     && this.resolveDistance(stack5) + ((ItemArmor)stack5.getItem()).damageReduceAmount
                        > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(1))
                           + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(1).getItem()).damageReduceAmount
            )) {
            return true;
         }

         if (mc.thePlayer.getEquipmentInSlot(2) != null
            && (
               !(mc.thePlayer.getEquipmentInSlot(2).getItem() instanceof ItemArmor)
                  || stack5.getUnlocalizedName().contains("leggings")
                     && this.resolveDistance(stack5) + ((ItemArmor)stack5.getItem()).damageReduceAmount
                        > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(2))
                           + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(2).getItem()).damageReduceAmount
            )) {
            return true;
         }

         if (mc.thePlayer.getEquipmentInSlot(3) != null
            && (
               !(mc.thePlayer.getEquipmentInSlot(3).getItem() instanceof ItemArmor)
                  || stack5.getUnlocalizedName().contains("chestplate")
                     && this.resolveDistance(stack5) + ((ItemArmor)stack5.getItem()).damageReduceAmount
                        > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(3))
                           + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(3).getItem()).damageReduceAmount
            )) {
            return true;
         }

         if (mc.thePlayer.getEquipmentInSlot(4) != null
            && (
               !(mc.thePlayer.getEquipmentInSlot(4).getItem() instanceof ItemArmor)
                  || stack5.getUnlocalizedName().contains("helmet")
                     && this.resolveDistance(stack5) + ((ItemArmor)stack5.getItem()).damageReduceAmount
                        > this.resolveDistance(mc.thePlayer.getEquipmentInSlot(4))
                           + ((ItemArmor)mc.thePlayer.getEquipmentInSlot(4).getItem()).damageReduceAmount
            )) {
            return true;
         }
      }

      return false;
   }

   public long getTime() {
      return 100 + transformIndex(-15, 15);
   }
}
