package baritone.api.pathing.goals;

import net.minecraft.util.BlockPos;

public interface IGoal {
   default boolean canAcceptBlockPos(BlockPos pos) {
      return this.canAcceptIndex(pos.getX(), pos.getY(), pos.getZ());
   }

   boolean canAcceptIndex(int posX, int posY, int posZ);

   default double resolveDistance3(BlockPos pos2) {
      return this.resolveDistance(pos2.getX(), pos2.getY(), pos2.getZ());
   }

   double resolveDistance(int posX, int posY, int posZ);
}
