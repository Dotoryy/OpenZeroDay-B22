package intent.zeroday.util;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;

public final class BlockUtilHelper {
   private static Map<String, Block> blockFromName = new HashMap<>();

   public static final Block resolveBlock(String str) {
      
      
      
      Block block2 = blockFromName.get(str);
      
      Block block3 = block2;
      if (block2 == null) {
            if (blockFromName.containsKey(str)) {
               return null;
            }

            block2 = Block.getBlockFromName(str.contains(":") ? str : "minecraft:" + str);
            HashMap map = new HashMap<>(blockFromName);
            map.put(str, block2);
            blockFromName = map;
            return block2;
         }

         block3 = block2;

      return block3;
   }

   private BlockUtilHelper() {
   }

   public static final Block resolveBlock2(String str) {
      
      Block block4 = resolveBlock(str);
      Objects.requireNonNull(block4);
      return block4;
   }

   public static final AxisAlignedBB resolveAxisAlignedBB(IBlockState state2) {
      Block block5 = state2.getBlock();
      return new AxisAlignedBB(
         block5.getBlockBoundsMinX(),
         block5.getBlockBoundsMinY(),
         block5.getBlockBoundsMinZ(),
         block5.getBlockBoundsMaxX(),
         block5.getBlockBoundsMaxY(),
         block5.getBlockBoundsMaxZ()
      );
   }

   public static final String resolveString(Block block6) {
      ResourceLocation resourceLocation = Block.blockRegistry.getNameForObject(block6);
      String resourcePath = resourceLocation.getResourcePath();
      if (!resourceLocation.getResourceDomain().equals("minecraft")) {
         resourcePath = resourceLocation.toString();
      }

      return resourcePath;
   }
}
