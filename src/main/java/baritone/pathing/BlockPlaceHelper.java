package baritone.pathing;

import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.IPlayerContext;
import intent.zeroday.util.ItemStackUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MovingObjectPosition;

public final class BlockPlaceHelper
implements BaritoneHelperCore {
    private transient IPlayerContext playerContext;
    private transient int value;

    public BlockPlaceHelper(IPlayerContext playerContext) {
        this.playerContext = playerContext;
    }

    public void updateFlag(boolean enabled) {
        MovingObjectPosition movingObjectPosition;
        MovingObjectPosition movingObjectPosition2;
        BlockPlaceHelper blockPlaceHelper = this;
        if (blockPlaceHelper.value > 0) {
            --this.value;
            return;
        }
        MovingObjectPosition movingObjectPosition3 = this.playerContext.objectMouseOver();
        if (!enabled || (movingObjectPosition2 = movingObjectPosition3) == null || (movingObjectPosition = movingObjectPosition3).getBlockPos() == null || movingObjectPosition3.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK) {
            return;
        }
        this.value = (Integer)BaritoneCore.getBaritoneSettings().rightClickSpeed.value;
        boolean enabled2 = this.playerContext.playerController().canAcceptEntityPlayerSP2(this.playerContext.player(), this.playerContext.world(), movingObjectPosition3.getBlockPos(), movingObjectPosition3.sideHit, movingObjectPosition3.hitVec);
        if (enabled2) {
            this.playerContext.player().swingItem();
            return;
        }
        boolean enabled3 = ItemStackUtil.canAcceptItemStack((ItemStack)this.playerContext.player().getHeldItem());
        if (!enabled3 && this.playerContext.playerController().canAcceptEntityPlayerSP(this.playerContext.player(), this.playerContext.world())) {
            return;
        }
    }
}

