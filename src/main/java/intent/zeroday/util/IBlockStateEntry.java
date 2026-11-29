package intent.zeroday.util;

import java.util.ArrayList;
import net.minecraft.util.BlockPos;
import net.minecraft.world.chunk.Chunk;

public interface IBlockStateEntry {
   boolean canAcceptIndex2(int value, int value2);

   IBlockStateHelper resolveBlockStateHelper(int value, int value2);

   void updateChunk(Chunk chunk2);

   void syncStorage2();

   void syncStorage();

   ArrayList<BlockPos> resolveArrayList(String str, int value, int value2, int value3, int value4);
}
