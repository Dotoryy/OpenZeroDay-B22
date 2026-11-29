package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.MovementBase;
import com.google.common.collect.ImmutableSet;
import baritone.api.movement.CalculationContext;
import baritone.api.movement.MovementState;
import baritone.api.movement.MovementStatus;
import baritone.api.utils.IBaritone;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;

public final class MovementDownward
extends MovementBase {
    private transient int posZ = 0;

    @Override
    protected Set<BetterBlockPos> getSet2() {
        return ImmutableSet.of(this.betterBlockPos, this.betterBlockPos3);
    }

    @Override
    public void updateState() {
        super.updateState();
        this.posZ = 0;
    }

    public MovementDownward(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2) {
        super(baritone, betterBlockPos, betterBlockPos2, new BetterBlockPos[]{betterBlockPos2});
    }

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        MovementDownward movementDownward = this;
        super.transformMovementState(movementState);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            return movementState;
        }
        boolean enabled = this.playerContext.playerFeet().equals((Object)this.betterBlockPos3);
        if (enabled) {
            return movementState.resolveMovementState3(MovementStatus.SUCCESS);
        }
        if (!this.isActive3()) {
            return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
        }
        double deltaX = this.playerContext.player().posX - ((double)this.betterBlockPos3.getX() + 0.5);
        double deltaZ = this.playerContext.player().posZ - ((double)this.betterBlockPos3.getZ() + 0.5);
        double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        MovementDownward movementDownward2 = this;
        if (movementDownward2.posZ++ < 10 && distance < 0.2) {
            return movementState;
        }
        MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPosArray[0]);
        return movementState;
    }

    public static final double resolveDistance6(CalculationContext calcContext, int posX, int posY, int posZ) {
        if (!calcContext.hasValue) {
            return 1000000.0;
        }
        if (!MovementHelper.canAcceptBlockStateInterface(calcContext.blockStateInterface, posX, posY - 2, posZ)) {
            return 1000000.0;
        }
        IBlockState iBlockState = calcContext.resolveBlockState(posX, posY - 1, posZ);
        Block block = iBlockState.getBlock();
        if (block != Blocks.ladder && block != Blocks.vine) {
            return doubleValueArray[1] + MovementHelper.resolveDistance(calcContext, posX, posY - 1, posZ, iBlockState, false);
        }
        return 6.666666666666668;
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        return MovementDownward.resolveDistance6(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ);
    }
}

