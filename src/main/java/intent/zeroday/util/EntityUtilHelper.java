package intent.zeroday.util;

import net.minecraft.block.BlockFire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public final class EntityUtilHelper {
   private EntityUtilHelper() {
   }

   public static final double resolveDistance(Entity entity2, BlockPos pos) {
      return resolveDistance2(pos, entity2.posX, entity2.posY, entity2.posZ);
   }

   public static final Vec3 resolveVec3(World world2, BlockPos pos2) {
      
      
      IBlockState state2 = world2.getBlockState(pos2);
      AxisAlignedBB box = BlockUtilHelper.resolveAxisAlignedBB(state2);
      double amountD = (box.minX + box.maxX) / (2.0);
      double amountD2 = (box.minY + box.maxY) / (2.0);
      double amountD3 = (box.minZ + box.maxZ) / (2.0);
      if (state2.getBlock() instanceof BlockFire) {
         amountD2 = 0.0;
      }

      return new Vec3(pos2.getX() + amountD, pos2.getY() + amountD2, pos2.getZ() + amountD3);
   }

   public static final double resolveDistance2(BlockPos pos3, double posX, double posY, double posZ) {
      double deltaX = pos3.getX() + (0.5) - posX;
      double deltaY = pos3.getY() + (0.5) - posY;
      double deltaZ = pos3.getZ() + (0.5) - posZ;
      return Math.sqrt(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ);
   }

   public static final double resolveDistance3(Entity entity3, BlockPos pos4) {
      return resolveDistance2(pos4, entity3.posX, pos4.getY() + (0.5), entity3.posZ);
   }

   public static final Vec3 resolveVec32(BlockPos pos5) {
      return new Vec3(pos5.getX() + (0.5), pos5.getY() + (0.5), pos5.getZ() + (0.5));
   }
}
