package intent.zeroday.wdl.handler;

import net.minecraft.block.Block;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.BlockPos;

public interface IWdlTileEntityCallback extends GuiWdlApi {
   void handleWorldClient(WorldClient world, BlockPos pos, Block block2, int value, int value2);
}
