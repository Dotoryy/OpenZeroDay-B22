package intent.zeroday.util;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public final class BlockUtil {
   public static final boolean canAcceptBlock(Block block2, BlockPos pos, boolean enabled, EnumFacing enumFacing, Entity entity2, World world2) {
      
      
      
      
      
      
      IBlockState state2 = world2.getBlockState(pos);
      AxisAlignedBB box = enabled ? null : block2.getCollisionBoundingBox(world2, pos, block2.getDefaultState());
         if (box != null) {
            boolean enabled2 = world2.checkNoEntityCollision(box.offset(pos.getX(), pos.getY(), pos.getZ()), entity2);
            if (!enabled2) {
               return false;
            }
         }

         Material material2 = state2.getBlock().getMaterial();
         if (material2 == Material.circuits && block2 == Blocks.anvil) {
            return true;
         }

         boolean replaceable = state2.getBlock().getMaterial().isReplaceable();
         return replaceable && block2.canPlaceBlockOnSide(world2, pos, enumFacing);
   }
}
