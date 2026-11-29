package baritone.api.utils;

import baritone.api.pathing.goals.GoalRunAwayFrom;
import net.minecraft.util.BlockPos;

public final class BaritoneChatControl$1 extends GoalRunAwayFrom {
    public transient BaritoneChatControl chatControl;

    public BaritoneChatControl$1(BaritoneChatControl chatControl, double distance, BlockPos... positions) {
        super(distance, positions);
        this.chatControl = chatControl;
    }

    @Override
    public boolean canAcceptIndex(int posX, int posY, int posZ) {
        return false;
    }
}
