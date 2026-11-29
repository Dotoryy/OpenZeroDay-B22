package intent.zeroday.module.impl.player;

import intent.zeroday.event.impl.EventNetworkPacket;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class AutoTool extends Module {
   public transient BooleanSetting autoSwordSetting;
   public static boolean activeState = false;

   public AutoTool() {
      super("AutoTool", "Automatically switch to the appropriate tool for the job.", 0, -13638656, Category.PLAYER);
      
      
      
      this.autoSwordSetting = new BooleanSetting("AutoSword", true, this);
      this.updateState13();
   }

   public void updateState2() {
      
      
      
      
      if (this.autoSwordSetting.isActive()
         && mc.objectMouseOver != null
         && mc.objectMouseOver.typeOfHit == MovingObjectType.ENTITY
         && mc.gameSettings.keyBindAttack.isKeyDown()) {
         float amountF = -1.0F;
         int value = -1;

         for (int idx = 0; idx < 9; idx++) {
            ItemStack stack = mc.thePlayer.inventory.mainInventory[idx];
            if (stack != null && stack.getItem() instanceof ItemSword) {
               float amountF2 = BestSword.resolveAngle(stack) + ((ItemSword)stack.getItem()).getDamageVsEntity();
               if (amountF2 > amountF) {
                  amountF = amountF2;
                  value = idx;
               }
            }
         }

         if (value != -1) {
            mc.thePlayer.inventory.currentItem = value;
            this.resetState2();
         }
      } else {
         if (mc.gameSettings.keyBindAttack.isKeyDown() && mc.objectMouseOver != null) {
            BlockPos pos = mc.objectMouseOver.getBlockPos();
            if (mc.objectMouseOver.entityHit != null) {
               for (int idx2 = 0; idx2 < 9; idx2++) {
                  ItemStack stack2 = mc.thePlayer.inventory.mainInventory[idx2];
                  if (stack2 != null && stack2.getItem() instanceof ItemSword) {
                     mc.thePlayer.inventory.currentItem = idx2;
                     this.resetState2();
                  }
               }

               return;
            }

            if (pos != null) {
               updateBlockPos(pos);
               this.resetState2();
            }
         }
      }
   }

   public static final void updateBlockPos(BlockPos pos2) {
      
      
      Block block2 = mc.theWorld.getBlockState(pos2).getBlock();
      float amountF = 1.0F;
      int value = -1;

      for (int idx = 0; idx < 9; idx++) {
         ItemStack stack3 = mc.thePlayer.inventory.mainInventory[idx];
         if (stack3 != null && stack3.getStrVsBlock(block2) > amountF) {
            amountF = stack3.getStrVsBlock(block2);
            value = idx;
         }
      }

      if (value != -1) {
         mc.thePlayer.inventory.currentItem = value;
      }
   }

   public void onNetworkPacket(EventNetworkPacket eventNetworkPacket) {
      
      if (this.autoSwordSetting.isActive()
         && (!AutoEat.activeState || !AutoEat.hasKeyBindUseItem)
         && eventNetworkPacket.getPacket() instanceof C02PacketUseEntity
         && ((C02PacketUseEntity)eventNetworkPacket.getPacket()).getAction() == Action.ATTACK
         && ((C02PacketUseEntity)eventNetworkPacket.getPacket()).getEntityFromWorld(mc.theWorld) instanceof EntityLivingBase) {
         float amountF = -1.0F;
         int value = -1;

         for (int idx = 0; idx < 9; idx++) {
            ItemStack stack4 = mc.thePlayer.inventory.mainInventory[idx];
            if (stack4 != null && stack4.getItem() instanceof ItemSword) {
               float amountF2 = BestSword.resolveAngle(stack4) + ((ItemSword)stack4.getItem()).getDamageVsEntity();
               if (amountF2 > amountF) {
                  amountF = amountF2;
                  value = idx;
               }
            }
         }

         if (value != -1) {
            mc.thePlayer.inventory.currentItem = value;
            this.resetState2();
         }
      }
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (this.autoSwordSetting.isActive()) {
            this.setDisplayName(this.getName() + " \u00a77Sword");
         } else {
            this.setDisplayName(this.getName());
         }

         this.updateState2();
         super.updateState();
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
}
