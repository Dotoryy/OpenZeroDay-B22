package baritone.api.process;

import net.minecraft.util.BlockPos;

public interface IFishProcess extends IBaritoneProcess {
   void handleBlockPos(BlockPos pos, BlockPos pos2);
}
