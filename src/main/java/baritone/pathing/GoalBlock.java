package baritone.pathing;

import baritone.api.pathing.goals.GoalXZ;
import baritone.api.pathing.goals.BlockPosApiEntry;
import baritone.api.pathing.goals.GoalYLevelHelper;
import baritone.api.pathing.goals.IGoal;
import net.minecraft.util.BlockPos;

public class GoalBlock
implements BlockPosApiEntry,
IGoal {
    public transient int goalX;
    public transient int goalY;
    public transient int goalZ;

    public GoalBlock(BlockPos blockPos) {
        this(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    public GoalBlock(int goalX, int goalZ, int goalY) {
        this.goalX = goalX;
        this.goalZ = goalZ;
        this.goalY = goalY;
    }

    public String toString() {
        return "GoalBlock{x=" + this.goalX + ",y=" + this.goalZ + ",z=" + this.goalY + "}";
    }

    public BlockPos getBlockPos() {
        return new BlockPos(this.goalX, this.goalZ, this.goalY);
    }

    public double resolveDistance(int posX, int posY, int posZ) {
        int value = posX - this.goalX;
        int value2 = posY - this.goalZ;
        int value3 = posZ - this.goalY;
        return GoalBlock.transformDistance((double)value, value2, (double)value3);
    }

    public static final double transformDistance(double amountD, int value, double amountD2) {
        double amountD3 = 0.0;
        double amountD4 = amountD3 + GoalYLevelHelper.resolveDistance2((int)value, (int)0);
        double amountD5 = amountD4 + GoalXZ.transformDistance((double)amountD, (double)amountD2);
        return amountD5;
    }

    public boolean canAcceptIndex(int posX, int posY, int posZ) {
        return posX == this.goalX && posY == this.goalZ && posZ == this.goalY;
    }
}

