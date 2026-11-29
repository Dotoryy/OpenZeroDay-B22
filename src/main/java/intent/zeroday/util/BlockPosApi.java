package intent.zeroday.util;
import baritone.api.utils.WaypointTag;


import net.minecraft.util.BlockPos;

public interface BlockPosApi {
   String getNameText();

   WaypointTag getWaypointTag();

   long getLastTimeMs();

   BlockPos getBlockPos();
}
