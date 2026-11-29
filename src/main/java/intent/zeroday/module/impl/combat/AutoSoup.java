package intent.zeroday.module.impl.combat;

import intent.zeroday.event.impl.EventWalkingPlayer;
import intent.zeroday.event.impl.EventWalkingPlayerEvent;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.TimerUtil;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import net.minecraft.network.play.client.C0DPacketCloseWindow;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.network.play.client.C16PacketClientStatus.EnumState;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class AutoSoup extends Module {
   public transient BooleanSetting spoofSetting;
   public static boolean hasAutomaticallysoupwhenlowonhealthTimerUtil;
   public transient BooleanSetting onlyHotbarSetting;
   public transient NumberSetting healthCutoffSetting;
   private transient TimerUtil automaticallysoupwhenlowonhealthTimerUtil;
   public transient NumberSetting tickDelayNumberSetting;
   public static boolean activeState = false;

   public void onWalkingPlayer(EventWalkingPlayerEvent eventWalkingPlayerEvent) {
      
      
      
      
      int value = this.getIndex();
      boolean enabled = hasAutomaticallysoupwhenlowonhealthTimerUtil;
         if (enabled) {
            int value2 = value;
            if (value2 != -1) {
               hasAutomaticallysoupwhenlowonhealthTimerUtil = false;
               this.sendIndex(value, 5);
               mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(5));
               mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(mc.thePlayer.inventory.getCurrentItem()));
               mc.getNetHandler().addToSendQueue(new C07PacketPlayerDigging(Action.DROP_ALL_ITEMS, BlockPos.ORIGIN, EnumFacing.DOWN));
               mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(mc.thePlayer.inventory.currentItem));
               this.resetState2();
            }
         }
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   private int getIndex() {
      int value = -1;

      for (int idx = this.onlyHotbarSetting.isActive() ? 36 : 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()
            && mc.thePlayer.inventoryContainer.getSlot(idx).getStack().getItem() instanceof ItemSoup) {
            value = idx;
         }
      }

      return value;
   }

   public int getIndex2() {
      byte byteData = 5;
      ItemStack[] stackArr = mc.thePlayer.getInventory();
      ItemStack stack = stackArr[0];
      ItemStack stack2 = stackArr[1];
      ItemStack stack3 = stackArr[2];
      ItemStack stack4 = stackArr[3];
      if (stack4 == null) {
         byteData += 2;
      }

      if (stack == null) {
         byteData += 2;
      }

      if (stack3 == null) {
         byteData += 2;
      }

      if (stack2 == null) {
         byteData += 2;
      }

      return byteData;
   }

   public void onWalkingPlayer2(EventWalkingPlayer eventWalkingPlayer) {
      
      int value = this.getIndex();
      this.setDisplayName("AutoSoup \u00a77Soups: " + this.getIndex3() + " | " + this.tickDelayNumberSetting.getValue());
      if (this.automaticallysoupwhenlowonhealthTimerUtil.hasTimeElapsed((long)(this.tickDelayNumberSetting.getValue() * (50.0)), false)
         && mc.thePlayer.getHealth() <= this.healthCutoffSetting.getValue()
         && value != -1) {
         this.automaticallysoupwhenlowonhealthTimerUtil.reset();
         hasAutomaticallysoupwhenlowonhealthTimerUtil = true;
      }
   }

   public AutoSoup() {
      super("AutoSoup", "Automatically soup when low on health.", 0, -16640, Category.COMBAT);
      
      
      
      this.automaticallysoupwhenlowonhealthTimerUtil = new TimerUtil();
      this.healthCutoffSetting = new NumberSetting("Health Cutoff", 10.0, 1.0, 20.0, 1.0, this);
      this.tickDelayNumberSetting = new NumberSetting("Tick Delay", 5.0, 1.0, 40.0, 1.0, this);
      this.onlyHotbarSetting = new BooleanSetting("Only Hotbar", false, this);
      this.spoofSetting = new BooleanSetting("Spoof", true, this);
      this.updateModuleStateTypeArray(Module$StateType.GWEN, Module$StateType.NCP);
      this.updateState13();
   }

   public int getIndex3() {
      int value = 0;

      for (int idx = this.onlyHotbarSetting.isActive() ? 36 : 9; idx < 45; idx++) {
         if (mc.thePlayer.inventoryContainer.getSlot(idx).getHasStack()
            && mc.thePlayer.inventoryContainer.getSlot(idx).getStack().getItem() instanceof ItemSoup) {
            value++;
         }
      }

      return value;
   }

   private void sendIndex(int value, int value2) {
      
      
      
      boolean matchesType = mc.currentScreen instanceof GuiInventory;
         if (!matchesType && this.spoofSetting.isActive()) {
            mc.getNetHandler().addToSendQueue(new C16PacketClientStatus(EnumState.OPEN_INVENTORY_ACHIEVEMENT));
         }

         mc.playerController.windowClick(mc.thePlayer.inventoryContainer.windowId, value, value2, 2, mc.thePlayer);
         boolean matchesType2 = mc.currentScreen instanceof GuiInventory;
         if (!matchesType2 && this.spoofSetting.isActive()) {
            mc.thePlayer.sendQueue.addToSendQueue(new C0DPacketCloseWindow(mc.thePlayer.openContainer.windowId));
         }
   }
}
