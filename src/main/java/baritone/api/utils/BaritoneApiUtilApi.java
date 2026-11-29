package baritone.api.utils;

import java.util.List;
import net.minecraft.world.ChunkCoordIntPair;

public interface BaritoneApiUtilApi {
   List resolveList(IPlayerContext playerContext, List list, ChunkCoordIntPair chunkCoordIntPair, int value, int value2);

   List resolveList2(IPlayerContext playerContext, List list2, int posX, int posY, int posZ);
}
