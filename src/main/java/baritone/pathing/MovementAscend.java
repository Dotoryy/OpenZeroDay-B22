package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
import com.google.common.collect.ImmutableSet;
import baritone.api.utils.IPlayerContext;
import baritone.api.movement.BlockStateInterface;
import baritone.api.movement.CalculationContext;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import baritone.api.utils.IBaritone;
import java.util.Set;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;

public final class MovementAscend
extends MovementBase {
    private transient int betterBlockPos23 = 0;

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        boolean enabled;
        MovementAscend movementAscend = this;
        if (movementAscend.playerContext.playerFeet().blockY < this.betterBlockPos.blockY) {
            return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
        }
        MovementAscend movementAscend2 = this;
        super.transformMovementState(movementState);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            return movementState;
        }
        IPlayerContext playerContext = this.playerContext;
        if (playerContext.playerFeet().equals((Object)this.betterBlockPos3)) {
            return movementState.resolveMovementState3(MovementStatus.SUCCESS);
        }
        IBlockState iBlockState = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos2);
        boolean enabled2 = MovementHelper.canAcceptPlayerContext3(this.playerContext, this.betterBlockPos2, iBlockState);
        if (!enabled2) {
            ++this.betterBlockPos23;
            if (MovementHelper.resolveMovementHelperInner1(movementState, this.baritone, (BlockPos)this.betterBlockPos3.downPos(), false) == MovementHelper.Inner1.READY_TO_PLACE) {
                movementState.resolveMovementState2(BaritoneInput.SNEAK, true);
                if (this.playerContext.player().isSneaking()) {
                    movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
                }
            }
            if (this.betterBlockPos23 > 10) {
                movementState.resolveMovementState2(BaritoneInput.MOVE_BACK, true);
            }
            return movementState;
        }
        MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPos3);
        boolean enabled3 = MovementHelper.canAcceptBlockState3(iBlockState);
        if (enabled3 && !MovementHelper.canAcceptBlockState3(BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos.downPos()))) {
            return movementState;
        }
        boolean value = (Boolean)BaritoneCore.getBaritoneSettings().assumeStep.value;
        if (value || (enabled = this.playerContext.playerFeet().equals((Object)this.betterBlockPos.upPos()))) {
            return movementState;
        }
        int absDeltaX = Math.abs(this.betterBlockPos.getX() - this.betterBlockPos3.getX());
        int absDeltaZ = Math.abs(this.betterBlockPos.getZ() - this.betterBlockPos3.getZ());
        double amountD = (double)absDeltaX * Math.abs((double)this.betterBlockPos3.getX() + 0.5 - this.playerContext.player().posX) + (double)absDeltaZ * Math.abs((double)this.betterBlockPos3.getZ() + 0.5 - this.playerContext.player().posZ);
        double amountD2 = (double)absDeltaZ * Math.abs((double)this.betterBlockPos3.getX() + 0.5 - this.playerContext.player().posX) + (double)absDeltaX * Math.abs((double)this.betterBlockPos3.getZ() + 0.5 - this.playerContext.player().posZ);
        double amountD3 = (double)absDeltaX * this.playerContext.player().motionZ + (double)absDeltaZ * this.playerContext.player().motionX;
        double amountD4 = Math.abs(amountD3) - 0.1;
        double amountD5 = amountD4 == 0.0 ? 0 : (amountD4 > 0.0 ? 1 : -1);
        if (amountD5 > 0) {
            return movementState;
        }
        boolean active4 = this.isActive4();
        if (active4) {
            return movementState.resolveMovementState2(BaritoneInput.JUMP, true);
        }
        double amountD6 = amountD - 1.2;
        double amountD7 = amountD6 == 0.0 ? 0 : (amountD6 > 0.0 ? 1 : -1);
        if (amountD7 <= 0 && !(amountD2 > 0.2)) {
            return movementState.resolveMovementState2(BaritoneInput.JUMP, true);
        }
        return movementState;
    }

    public boolean isActive4() {
        BetterBlockPos betterBlockPos = this.betterBlockPos.upBy(2);
        int value = 0;
        while (value < 4) {
            BetterBlockPos betterBlockPos2 = betterBlockPos.offsetFacing(EnumFacing.getHorizontal((int)value));
            if (!MovementHelper.canAcceptPlayerContext9(this.playerContext, betterBlockPos2)) {
                return false;
            }
            ++value;
        }
        return true;
    }

    @Override
    protected Set<BetterBlockPos> getSet2() {
        BetterBlockPos betterBlockPos = new BetterBlockPos(this.betterBlockPos.subtract((Vec3i)this.getBlockPos()).up());
        return ImmutableSet.of(this.betterBlockPos, this.betterBlockPos.upPos(), this.betterBlockPos3, betterBlockPos, betterBlockPos.upPos());
    }

    public MovementAscend(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2) {
        super(baritone, betterBlockPos, betterBlockPos2, new BetterBlockPos[]{betterBlockPos2, betterBlockPos.upBy(2), betterBlockPos2.upPos()}, betterBlockPos2.downPos());
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        return MovementAscend.resolveDistance6(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ, this.betterBlockPos3.blockX, this.betterBlockPos3.blockZ);
    }

    @Override
    public boolean canAcceptMovementState2(MovementState movementState) {
        return movementState.getMovementStatus() != MovementStatus.RUNNING || this.betterBlockPos23 == 0;
    }

    @Override
    public void updateState() {
        super.updateState();
        this.betterBlockPos23 = 0;
    }

    public static final double resolveDistance6(CalculationContext calcContext, int value, int value2, int value3, int value4, int value5) {
        double amountD;
        IBlockState iBlockState = calcContext.resolveBlockState(value4, value2, value5);
        double amountD2 = 0.0;
        if (!MovementHelper.canAcceptBlockStateInterface3(calcContext.blockStateInterface, value4, value2, value5, iBlockState)) {
            amountD2 = calcContext.resolveDistance3(value4, value2, value5);
            if (amountD2 >= 1000000.0) {
                return 1000000.0;
            }
            if (!MovementHelper.canAcceptIndex(value4, value2, value5, iBlockState, calcContext.blockStateInterface)) {
                return 1000000.0;
            }
            boolean enabled = false;
            int value6 = 0;
            while (value6 < 5) {
                int value7 = value4 + enumFacingArray[value6].getFrontOffsetX();
                int value8 = value2 + enumFacingArray[value6].getFrontOffsetY();
                int value9 = value5 + enumFacingArray[value6].getFrontOffsetZ();
                if ((value7 != value || value9 != value3) && MovementHelper.canAcceptBlockStateInterface4(calcContext.blockStateInterface, value7, value8, value9)) {
                    enabled = true;
                    break;
                }
                ++value6;
            }
            if (!enabled) {
                return 1000000.0;
            }
        }
        IBlockState iBlockState2 = calcContext.resolveBlockState(value, value2 + 2, value3);
        if (calcContext.resolveBlockState(value, value2 + 3, value3).getBlock() instanceof BlockFalling && (MovementHelper.canAcceptBlockStateInterface7(calcContext.blockStateInterface, value, value2 + 1, value3) || !(iBlockState2.getBlock() instanceof BlockFalling))) {
            return 1000000.0;
        }
        IBlockState iBlockState3 = calcContext.resolveBlockState(value, value2 - 1, value3);
        if (iBlockState3.getBlock() == Blocks.ladder || iBlockState3.getBlock() == Blocks.vine) {
            return 1000000.0;
        }
        boolean enabled2 = MovementHelper.canAcceptBlockState3(iBlockState3);
        boolean enabled3 = MovementHelper.canAcceptBlockState3(iBlockState);
        if (enabled2 && !enabled3) {
            return 1000000.0;
        }
        if (enabled3) {
            if (enabled2) {
                double maxVal = Math.max(coordVal14, 4.63284688441047);
                amountD = maxVal + calcContext.value4;
            } else {
                amountD = 4.63284688441047;
            }
        } else {
            double amountD3 = iBlockState.getBlock() == Blocks.soul_sand ? 9.26569376882094 : Math.max(coordVal14, 4.63284688441047);
            amountD = amountD3 + calcContext.value4;
        }
        double amountD4 = amountD + amountD2;
        double amountD5 = amountD4 + MovementHelper.resolveDistance(calcContext, value, value2 + 2, value3, iBlockState2, false);
        if (amountD5 >= 1000000.0) {
            return 1000000.0;
        }
        double amountD6 = amountD5 + MovementHelper.resolveDistance2(calcContext, value4, value2 + 1, value5, false);
        if (amountD6 >= 1000000.0) {
            return 1000000.0;
        }
        double amountD7 = amountD6 + MovementHelper.resolveDistance2(calcContext, value4, value2 + 2, value5, true);
        return amountD7;
    }
}

