package baritone.api.movement;

import baritone.api.utils.BetterBlockPos;
import net.minecraft.util.BlockPos;

public interface BaritoneApiHelper {
   BlockPos getBlockPos();

   double getDistance();

   BetterBlockPos getBetterBlockPos();

   MovementStatus getMovementStatus();

   void resetState();

   BetterBlockPos getBetterBlockPos3();

   boolean isActive2();

   boolean isActive();

   void updateState();
}
