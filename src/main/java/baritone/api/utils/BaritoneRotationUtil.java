package baritone.api.utils;

import net.minecraft.util.*;

import intent.zeroday.util.EntityUtilHelper;
import baritone.api.utils.IBaritone;
import baritone.api.utils.IPlayerContext;
import intent.zeroday.util.BlockUtilHelper;
import intent.zeroday.util.MathHelperExt;
import baritone.api.utils.BaritoneBaritoneSettingsUtil;
import intent.zeroday.util.MovingObjectPositionUtil;
import baritone.api.utils.PlayerRotation;
import java.util.Optional;
import net.minecraft.block.BlockFire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;

public final class BaritoneRotationUtil {
   public static double coordVal;
   private static Vec3[] vec3Array = new Vec3[]{
      new Vec3(0.5, 0.0, 0.5),
      new Vec3(0.5, 1.0, 0.5),
      new Vec3(0.5, 0.5, 0.0),
      new Vec3(0.5, 0.5, 1.0),
      new Vec3(0.0, 0.5, 0.5),
      new Vec3(1.0, 0.5, 0.5)
   };
   public static double coordVal2;

   public static final PlayerRotation transformPlayerRotation(PlayerRotation rotation, PlayerRotation rotation2) {
      return rotation.canAcceptPlayerRotation(rotation2)
         ? new PlayerRotation(rotation.getYaw(), rotation2.getPitch())
         : rotation2.subtract(rotation).withNormalizedYaw().add(rotation);
   }

   public static final Optional resolveOptional(EntityPlayerSP player, BlockPos pos, double amountD) {
      
      
      
      
      
      
      IBaritone baritone = BaritoneBaritoneSettingsUtil.getGuiZeroEntityPlayer().resolveBaritone(player);
      
      if (baritone.getBaritoneApiUtil().canAcceptBlockPos(pos)) {
         return Optional.of(new PlayerRotation(player.rotationYaw, player.rotationPitch + 1.0E-4F));
      }

      Optional optional = resolveOptional4((Entity)player, pos, amountD);
      Optional optional2 = optional;
      if (!optional.isPresent()) {
            IBlockState state2 = player.worldObj.getBlockState(pos);
            AxisAlignedBB box = BlockUtilHelper.resolveAxisAlignedBB(state2);
            Vec3[] vecArr = vec3Array;
            int length = vec3Array.length;

            for (int idx = 0; idx < length; idx++) {
               Vec3 vec = vecArr[idx];
               double amountD2 = box.minX * vec.xCoord + box.maxX * (1.0 - vec.xCoord);
               double amountD3 = box.minY * vec.yCoord + box.maxY * (1.0 - vec.yCoord);
               double amountD4 = box.minZ * vec.zCoord + box.maxZ * (1.0 - vec.zCoord);
               optional = resolveOptional3(player, pos, new Vec3(pos.getX(), pos.getY(), pos.getZ()).addVector(amountD2, amountD3, amountD4), amountD);
               if (optional.isPresent()) {
                  return optional;
               }
            }

            return Optional.empty();
         }

         optional2 = optional;

      return optional2;
   }

   public static final Optional resolveOptional2(IPlayerContext playerContext, BlockPos pos2) {
      
      
      return resolveOptional(playerContext.player(), pos2, playerContext.playerController().getDistance());
   }

   private static final PlayerRotation resolvePlayerRotation(Vec3 vec2, Vec3 vec3) {
      double[] doubleValArr = new double[]{vec2.xCoord - vec3.xCoord, vec2.yCoord - vec3.yCoord, vec2.zCoord - vec3.zCoord};
      double amountD = MathHelperExt.transformDistance3(doubleValArr[0], -doubleValArr[2]);
      double distance = Math.sqrt(doubleValArr[0] * doubleValArr[0] + doubleValArr[2] * doubleValArr[2]);
      double amountD2 = MathHelperExt.transformDistance3(doubleValArr[1], distance);
      return new PlayerRotation((float)(amountD * (57.29577951308232)), (float)(amountD2 * (57.29577951308232)));
   }

   public static final PlayerRotation resolvePlayerRotation2(BlockPos pos3, BlockPos pos4) {
      return resolvePlayerRotation(new Vec3(pos3.getX(), pos3.getY(), pos3.getZ()), new Vec3(pos4.getX(), pos4.getY(), pos4.getZ()));
   }

   public static final Vec3 resolveVec3(PlayerRotation rotation) {
      float amountF = MathHelperExt.transformAngle(-rotation.getYaw() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float amountF2 = MathHelperExt.transformAngle6(-rotation.getYaw() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float amountF3 = -MathHelperExt.transformAngle(-rotation.getPitch() * (float) (Math.PI / 180.0));
      float amountF4 = MathHelperExt.transformAngle6(-rotation.getPitch() * (float) (Math.PI / 180.0));
      return new Vec3(amountF2 * amountF3, amountF4, amountF * amountF3);
   }

   public static final PlayerRotation resolvePlayerRotation3(Vec3 vec4, Vec3 vec5, PlayerRotation rotation) {
      return transformPlayerRotation(rotation, resolvePlayerRotation(vec4, vec5));
   }

   private BaritoneRotationUtil() {
   }

   public static final Optional resolveOptional3(Entity entity2, BlockPos pos5, Vec3 vec6, double amountD) {
      
      
      
      PlayerRotation rotation = resolvePlayerRotation3(entity2.getPositionEyes(1.0F), vec6, new PlayerRotation(entity2.rotationYaw, entity2.rotationPitch));
      MovingObjectPosition movingObjectPosition = MovingObjectPositionUtil.resolveMovingObjectPosition(entity2, rotation, amountD);
      if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectType.BLOCK) {
         if (movingObjectPosition.getBlockPos().equals(pos5)) {
            return Optional.of(rotation);
         }

         if (entity2.worldObj.getBlockState(pos5).getBlock() instanceof BlockFire && movingObjectPosition.getBlockPos().equals(pos5.down())) {
            return Optional.of(rotation);
         }
      }

      return Optional.empty();
   }

   public static final Optional resolveOptional4(Entity entity3, BlockPos pos6, double amountD) {
      
      
      
      return resolveOptional3(entity3, pos6, EntityUtilHelper.resolveVec3(entity3.worldObj, pos6), amountD);
   }
}
