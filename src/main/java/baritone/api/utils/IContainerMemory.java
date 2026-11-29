package baritone.api.utils;

import java.util.Map;
import net.minecraft.util.BlockPos;

public interface IContainerMemory {
   ITrackedInventory resolveTrackedInventory3(BlockPos pos);

   Map<BlockPos, ITrackedInventory> getMap();
}
