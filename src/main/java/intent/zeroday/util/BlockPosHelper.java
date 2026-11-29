package intent.zeroday.util;
import baritone.api.event.BlockClickAction;


import net.minecraft.util.BlockPos;

public final class BlockPosHelper {
   private transient BlockPos blockPos;
   private transient BlockClickAction blockClickAction;

   public final BlockPos getBlockPos() {
      return this.blockPos;
   }

   public BlockPosHelper(BlockPos pos, BlockClickAction blockClickAction) {
      this.blockPos = pos;
      this.blockClickAction = blockClickAction;
   }

   public final BlockClickAction getBlockClickAction() {
      return this.blockClickAction;
   }
}
