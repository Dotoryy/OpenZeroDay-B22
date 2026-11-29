package intent.zeroday.module.impl.movement;

import intent.zeroday.event.impl.EventMinecraft;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.BooleanSetting;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public final class Jesus extends Module {
   public transient boolean walkonwaterField;
   public transient BooleanSetting bhopSetting;
   public static boolean activeState = false;

   public static final boolean isActive() {
      
      
      if (mc.thePlayer == null) {
         return false;
      }

      boolean enabled = false;
      int minY = (int)mc.thePlayer.boundingBox.offset(0.0, (-0.01), 0.0).minY;

      for (int idx = MathHelper.floor_double(mc.thePlayer.boundingBox.minX); idx < MathHelper.floor_double(mc.thePlayer.boundingBox.maxX) + 1; idx++) {
         for (int idx2 = MathHelper.floor_double(mc.thePlayer.boundingBox.minZ); idx2 < MathHelper.floor_double(mc.thePlayer.boundingBox.maxZ) + 1; idx2++) {
            Block block2 = mc.theWorld.getBlockState(new BlockPos(idx, minY, idx2)).getBlock();
            if (block2 != null && !(block2 instanceof BlockAir)) {
               if (!(block2 instanceof BlockLiquid)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled;
   }

   public Jesus() {
      super("Jesus", "Walk on water.", 0, -16731141, Category.MOVEMENT);
      
      
      
      this.walkonwaterField = false;
      this.bhopSetting = new BooleanSetting("Bhop", false, this);
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void onMinecraft2(EventMinecraft eventMinecraft) {
      
      
      
      
      
      if (mc.thePlayer != null) {
         if (this.bhopSetting.isEnabled()) {
            this.setDisplayName("Jesus \u00a77Bhop");
         } else {
            this.setDisplayName("Jesus");
         }

         if (this.bhopSetting.isEnabled()) {
            double amountD = Math.abs(mc.thePlayer.moveForward) + Math.abs(mc.thePlayer.moveStrafing);
            BlockPos pos = new BlockPos(mc.thePlayer.posX, mc.thePlayer.posY - (2.0), mc.thePlayer.posZ);
            if (amountD != 0.0
               && !mc.thePlayer.isSneaking()
               && !mc.thePlayer.onGround
               && mc.theWorld.getBlockState(pos).getBlock() == Blocks.water
               && !mc.thePlayer.isInWater()) {
               mc.gameSettings.keyBindJump.pressed = true;
               mc.thePlayer.setSpeed(0.2F);
               this.resetState2();
            }
         }

         if (isActive2()) {
            this.walkonwaterField = !this.walkonwaterField;
            double amountD2 = mc.thePlayer.isSneaking()
               ? (-0.12)
               : (mc.gameSettings.keyBindJump.pressed ? 0.43 : (mc.thePlayer.motionY = this.walkonwaterField ? 0.05 : 0.12));
            if (isActive() && !mc.thePlayer.isInWater()) {
               mc.thePlayer.motionY = amountD2;
               this.resetState2();
            }

            if (!mc.thePlayer.isMoving()) {
               mc.thePlayer.motionX = 0.0;
               mc.thePlayer.motionZ = 0.0;
               this.resetState2();
            }
         }
      }
   }

   public static final boolean isActive2() {
      
      
      if (mc.thePlayer == null) {
         return false;
      }

      boolean enabled = false;
      int minY = (int)mc.thePlayer.boundingBox.minY;

      for (int idx = MathHelper.floor_double(mc.thePlayer.boundingBox.minX); idx < MathHelper.floor_double(mc.thePlayer.boundingBox.maxX) + 1; idx++) {
         for (int idx2 = MathHelper.floor_double(mc.thePlayer.boundingBox.minZ); idx2 < MathHelper.floor_double(mc.thePlayer.boundingBox.maxZ) + 1; idx2++) {
            Block block3 = mc.theWorld.getBlockState(new BlockPos(idx, minY, idx2)).getBlock();
            if (block3 != null && !(block3 instanceof BlockAir)) {
               if (!(block3 instanceof BlockLiquid)) {
                  return false;
               }

               enabled = true;
            }
         }
      }

      return enabled;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }
}
