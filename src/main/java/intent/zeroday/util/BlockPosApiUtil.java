package intent.zeroday.util;
import baritone.api.utils.WaypointTag;


import java.util.Set;

public interface BlockPosApiUtil {
   Set<BlockPosApi> getSet();

   BlockPosApi resolveBlockPosApi(WaypointTag waypointTag);

   void updateBlockPosApi(BlockPosApi blockPosApi);

   Set<BlockPosApi> resolveSet(WaypointTag waypointTag);

   void updateBlockPosApi2(BlockPosApi blockPosApi2);
}
