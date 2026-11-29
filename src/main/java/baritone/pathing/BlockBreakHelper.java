package baritone.pathing;

import baritone.pathing.BaritoneHelperCore;
import baritone.api.utils.IPlayerContext;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;

public final class BlockBreakHelper
implements BaritoneHelperCore {
    private transient boolean hasSideHit;
    private transient IPlayerContext playerContext;

    public void updateFlag(boolean enabled) {
        boolean condition;
        MovingObjectPosition movingObjectPosition = this.playerContext.objectMouseOver();
        boolean enabled2 = condition = movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK;
        if (enabled && condition) {
            this.handleBlockPos(movingObjectPosition.getBlockPos(), movingObjectPosition.sideHit);
            this.hasSideHit = true;
        } else if (this.hasSideHit) {
            this.updateState();
            this.hasSideHit = false;
        }
    }

    public BlockBreakHelper(IPlayerContext playerContext) {
        this.playerContext = playerContext;
    }

    public void updateState() {
        if (this.playerContext.player() != null) {
            this.playerContext.playerController().updateState();
        }
    }

    private void handleBlockPos(BlockPos blockPos, EnumFacing enumFacing) {
        if (this.playerContext.playerController().canAcceptBlockPos(blockPos, enumFacing)) {
            this.playerContext.player().swingItem();
        }
    }
}

