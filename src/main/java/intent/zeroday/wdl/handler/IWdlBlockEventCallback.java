package intent.zeroday.wdl.handler;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.inventory.Container;
import net.minecraft.util.BlockPos;

public interface IWdlBlockEventCallback extends GuiWdlApi {
   boolean canAcceptWorldClient(WorldClient world, Entity entity2, Container container);

   boolean canAcceptWorldClient2(WorldClient world2, BlockPos pos, Container container2);
}
