package intent.zeroday.module.impl.player;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.NumberSetting;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class Nuker extends Module {
   private transient int targetZ;
   private transient int targetY;
   public static boolean activeState = false;
   public transient NumberSetting speedSetting;
   private transient int targetX;

   @Override
   public void onDisable() {
      activeState = false;
   }

   public Nuker() {
      super("Nuker", "Destroy stuff around you (Creative Only)", 0, -13638656, Category.PLAYER);
      
      
      
      this.speedSetting = new NumberSetting("Speed", 4.0, 1.0, 8.0, 1.0, this);
      this.updateModuleStateTypeArray(Module$StateType.NONE);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      if (mc.playerController.isNotCreative()) {
         ZeroDayClient.updateString2(
            "Nuker is a creative mode only hack, so it has been disabled for survival due to the fact it will get you kicked on servers instantly."
         );
      }
   }

   @Override
   public void updateState() {
      
      
      
      
      if (this.isEnabled()) {
         this.setDisplayName("Nuker \u00a77" + this.speedSetting.getValue());
         if (mc.thePlayer.capabilities.allowFlying) {
            for (int idx = (int)(-this.speedSetting.getValue()); idx < this.speedSetting.getValue(); idx++) {
               for (int idx2 = (int)this.speedSetting.getValue(); idx2 > -this.speedSetting.getValue(); idx2--) {
                  for (int idx3 = (int)(-this.speedSetting.getValue()); idx3 < this.speedSetting.getValue(); idx3++) {
                     this.targetX = (int)mc.thePlayer.posX + idx;
                     this.targetY = (int)mc.thePlayer.posY + idx2;
                     this.targetZ = (int)mc.thePlayer.posZ + idx3;
                     BlockPos pos = new BlockPos(this.targetX, this.targetY, this.targetZ);
                     Block block2 = mc.theWorld.getBlockState(pos).getBlock();
                     if (block2.getMaterial() != Material.air) {
                        mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, pos, EnumFacing.NORTH));
                        mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, pos, EnumFacing.NORTH));
                        this.resetState2();
                     }
                  }
               }
            }

            super.updateState();
         }
      }
   }
}
