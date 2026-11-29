package intent.zeroday.module.impl.player;

import intent.zeroday.event.impl.EventMotion;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.movement.Speed;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.util.module.BedNukerBlockPos;
import intent.zeroday.util.ChestStealEntityHelper;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C07PacketPlayerDigging.Action;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class BedNuker extends Module {
   public transient BooleanSetting throughBlocksSetting;
   public transient NumberSetting rangeSetting;
   public transient BooleanSetting eggsSetting;
   public transient BooleanSetting cakesSetting;
   public static boolean activeState = false;
   private transient int value;
   private transient int value2;
   public transient BooleanSetting beaconsSetting;
   private transient int value3;
   public transient BooleanSetting bedsSetting;
   public transient BooleanSetting legitSetting;

   public void onMotion(EventMotion eventMotion) {
      
      
      
      
      
      
      
      if (mc.theWorld != null) {
         for (this.value3 = -((int)this.rangeSetting.getValue()); this.value3 < (int)this.rangeSetting.getValue(); this.value3++) {
            for (this.value2 = -((int)this.rangeSetting.getValue());
               this.value2 < (int)this.rangeSetting.getValue();
               this.value2++
            ) {
               for (this.value = (int)this.rangeSetting.getValue(); this.value > -((int)this.rangeSetting.getValue()); this.value--) {
                  double amountD = mc.thePlayer.posX + this.value3;
                  double amountD2 = mc.thePlayer.posY + this.value;
                  double amountD3 = mc.thePlayer.posZ + this.value2;
                  BlockPos pos = new BlockPos(amountD, amountD2, amountD3);
                  int idFromBlock = Block.getIdFromBlock(mc.theWorld.getBlockState(pos).getBlock());
                  int idFromBlock2 = Block.getIdFromBlock(Blocks.bed);
                  int idFromBlock3 = Block.getIdFromBlock(Blocks.dragon_egg);
                  int idFromBlock4 = Block.getIdFromBlock(Blocks.cake);
                  if ((
                        idFromBlock == idFromBlock2 && this.bedsSetting.isEnabled()
                           || idFromBlock == 138 && this.beaconsSetting.isEnabled()
                           || idFromBlock == idFromBlock3 && this.eggsSetting.isEnabled()
                     )
                     && (this.throughBlocksSetting.isEnabled() || ChestStealEntityHelper.canAcceptIndex(pos.getX(), pos.getY(), pos.getZ()))
                     && (!this.legitSetting.isEnabled() || !KillAura.hasAnimationTimer6 && !Speed.hasMotionZ)) {
                     eventMotion.setYaw(BedNukerBlockPos.resolveAngleArray(pos)[0]);
                     eventMotion.setPitch(BedNukerBlockPos.resolveAngleArray(pos)[1]);
                     mc.thePlayer.swingItem();
                     this.sendBlockPos(pos);
                     this.resetState2();
                  }

                  if (idFromBlock == idFromBlock4
                     && this.cakesSetting.isEnabled()
                     && (this.throughBlocksSetting.isEnabled() || ChestStealEntityHelper.canAcceptIndex(pos.getX(), pos.getY(), pos.getZ()))
                     && (!this.legitSetting.isEnabled() || !KillAura.hasAnimationTimer6 && !Speed.hasMotionZ)) {
                     if (this.legitSetting.isEnabled()) {
                        eventMotion.setYaw(BedNukerBlockPos.resolveAngleArray(pos)[0]);
                        eventMotion.setPitch(BedNukerBlockPos.resolveAngleArray(pos)[1]);
                        this.resetState2();
                     }

                     mc.getNetHandler()
                        .addToSendQueue(
                           new C08PacketPlayerBlockPlacement(
                              pos, EnumFacing.NORTH.getIndex(), mc.thePlayer.inventory.getCurrentItem(), pos.getX(), pos.getY(), pos.getZ()
                           )
                        );
                     this.resetState2();
                  }
               }
            }
         }
      }
   }

   public void sendBlockPos(BlockPos pos2) {
      
      
      mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.START_DESTROY_BLOCK, pos2, EnumFacing.UP));
      mc.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(Action.STOP_DESTROY_BLOCK, pos2, EnumFacing.UP));
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   public BedNuker() {
      super("BedNuker", "Break all beds nearby. (Currently Hypixel Patched)", 0, -13638656, Category.PLAYER);
      
      
      
      this.rangeSetting = new NumberSetting("Range", 4.0, 1.0, 6.0, 1.0, this);
      this.cakesSetting = new BooleanSetting("Cakes", true, this);
      this.bedsSetting = new BooleanSetting("Beds", true, this);
      this.eggsSetting = new BooleanSetting("Eggs", true, this);
      this.beaconsSetting = new BooleanSetting("Beacons", false, this);
      this.throughBlocksSetting = new BooleanSetting("Through Blocks", false, this);
      this.legitSetting = new BooleanSetting("Legit", false, this);
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.NCP, Module$StateType.GWEN);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
