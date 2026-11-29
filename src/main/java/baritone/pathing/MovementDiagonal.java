package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
import com.google.common.collect.ImmutableSet;
import baritone.api.movement.BlockStateInterface;
import baritone.api.movement.CalculationContext;
import baritone.api.movement.MutableMoveResult;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import baritone.api.utils.IBaritone;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class MovementDiagonal
extends MovementBase {
    private static double coordVal = Math.sqrt(2.0);

    @Override
    protected boolean canAcceptMovementState(MovementState movementState) {
        return true;
    }

    @Override
    public List resolveList3(BlockStateInterface blockStateInterface) {
        if (this.entries == null) {
            this.entries = new ArrayList();
        }
        ArrayList<BlockPos> entries = new ArrayList<BlockPos>();
        int value = 0;
        while (value < 4) {
            if (!MovementHelper.canAcceptBlockStateInterface7(blockStateInterface, this.betterBlockPosArray[value].blockX, this.betterBlockPosArray[value].blockY, this.betterBlockPosArray[value].blockZ)) {
                entries.add(this.betterBlockPosArray[value]);
            }
            ++value;
        }
        this.entries = entries;
        return this.entries;
    }

    private MovementDiagonal(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2, BetterBlockPos betterBlockPos3, EnumFacing enumFacing, int value) {
        this(baritone, betterBlockPos, betterBlockPos2.offsetFacing(enumFacing).upBy(value), betterBlockPos2, betterBlockPos3);
    }

    @Override
    protected Set<BetterBlockPos> getSet2() {
        BetterBlockPos betterBlockPos = new BetterBlockPos(this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos3.blockZ);
        BetterBlockPos betterBlockPos2 = new BetterBlockPos(this.betterBlockPos3.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ);
        if (this.betterBlockPos3.blockY != this.betterBlockPos.blockY) {
            return ImmutableSet.of(this.betterBlockPos, this.betterBlockPos3.upPos(), betterBlockPos, betterBlockPos2, this.betterBlockPos3, betterBlockPos.downPos(), new BetterBlockPos[]{betterBlockPos2.downPos()});
        }
        return ImmutableSet.of(this.betterBlockPos, this.betterBlockPos3, betterBlockPos, betterBlockPos2);
    }

    @Override
    public List resolveList(BlockStateInterface blockStateInterface) {
        if (this.betterBlockPosArray3 != null) {
            return this.betterBlockPosArray3;
        }
        ArrayList<BlockPos> betterBlockPosArray3 = new ArrayList<BlockPos>();
        int value = 4;
        while (value < 6) {
            if (!MovementHelper.canAcceptBlockStateInterface7(blockStateInterface, this.betterBlockPosArray[value].blockX, this.betterBlockPosArray[value].blockY, this.betterBlockPosArray[value].blockZ)) {
                betterBlockPosArray3.add(this.betterBlockPosArray[value]);
            }
            ++value;
        }
        this.betterBlockPosArray3 = betterBlockPosArray3;
        return betterBlockPosArray3;
    }

    public static final void handleCalculationContext(CalculationContext calcContext, int value, int value2, int value3, int value4, int value5, MutableMoveResult mutableMoveResult) {
        Block block;
        IBlockState iBlockState = calcContext.resolveBlockState(value4, value2, value5);
        if (!MovementHelper.canAcceptBlockStateInterface2(calcContext.blockStateInterface, value4, value2, value5, iBlockState) || !MovementHelper.canAcceptBlockStateInterface7(calcContext.blockStateInterface, value4, value2 + 1, value5)) {
            return;
        }
        IBlockState iBlockState2 = calcContext.resolveBlockState(value4, value2 - 1, value5);
        boolean enabled = false;
        if (!MovementHelper.canAcceptBlockStateInterface3(calcContext.blockStateInterface, value4, value2 - 1, value5, iBlockState2)) {
            enabled = true;
            if (!(calcContext.hasValue3 && MovementHelper.canAcceptBlockStateInterface(calcContext.blockStateInterface, value4, value2 - 2, value5) && MovementHelper.canAcceptBlockStateInterface2(calcContext.blockStateInterface, value4, value2 - 1, value5, iBlockState2))) {
                return;
            }
        }
        double amountD = 4.63284688441047;
        if (iBlockState2.getBlock() == Blocks.soul_sand) {
            amountD += 2.3164234422052346;
        } else if (iBlockState2.getBlock() == Blocks.water) {
            amountD += calcContext.value6 * coordVal;
        }
        Block block2 = calcContext.resolveBlockState(value, value2 - 1, value3).getBlock();
        if (block2 == Blocks.ladder || block2 == Blocks.vine) {
            return;
        }
        if (block2 == Blocks.soul_sand) {
            amountD += 2.316423442205235;
        }
        if (MovementHelper.canAcceptBlock3(block = calcContext.resolveBlockState(value, value2 - 1, value5).getBlock())) {
            return;
        }
        Block block3 = calcContext.resolveBlockState(value4, value2 - 1, value3).getBlock();
        if (MovementHelper.canAcceptBlock3(block3)) {
            return;
        }
        IBlockState iBlockState3 = calcContext.resolveBlockState(value, value2, value5);
        IBlockState iBlockState4 = calcContext.resolveBlockState(value4, value2, value3);
        double amountD2 = MovementHelper.resolveDistance(calcContext, value, value2, value5, iBlockState3, false);
        double amountD3 = MovementHelper.resolveDistance(calcContext, value4, value2, value3, iBlockState4, false);
        if (amountD2 != 0.0 && amountD3 != 0.0) {
            return;
        }
        IBlockState iBlockState5 = calcContext.resolveBlockState(value, value2 + 1, value5);
        double amountD4 = amountD2 + MovementHelper.resolveDistance(calcContext, value, value2 + 1, value5, iBlockState5, true);
        if (amountD4 != 0.0 && amountD3 != 0.0) {
            return;
        }
        IBlockState iBlockState6 = calcContext.resolveBlockState(value4, value2 + 1, value3);
        if (amountD4 == 0.0 && (MovementHelper.canAcceptBlock2(iBlockState4.getBlock()) && iBlockState4.getBlock() != Blocks.water || MovementHelper.canAcceptBlock2(iBlockState6.getBlock()))) {
            return;
        }
        double amountD5 = amountD3 + MovementHelper.resolveDistance(calcContext, value4, value2 + 1, value3, iBlockState6, true);
        if (amountD4 != 0.0 && amountD5 != 0.0) {
            return;
        }
        if (amountD5 == 0.0 && (MovementHelper.canAcceptBlock2(iBlockState3.getBlock()) && iBlockState3.getBlock() != Blocks.water || MovementHelper.canAcceptBlock2(iBlockState5.getBlock()))) {
            return;
        }
        boolean enabled2 = false;
        Block block4 = calcContext.resolveBlock(value, value2, value3);
        if (MovementHelper.canAcceptBlock(block4) || MovementHelper.canAcceptBlock(iBlockState.getBlock())) {
            amountD = calcContext.coordVal;
            enabled2 = true;
        }
        if (amountD4 != 0.0 || amountD5 != 0.0) {
            amountD *= coordVal - 0.001;
            if (block4 == Blocks.ladder || block4 == Blocks.vine) {
                return;
            }
        } else if (calcContext.hasFoodLevel && !enabled2) {
            amountD *= 0.7692444761225944;
        }
        mutableMoveResult.cost = amountD * coordVal;
        if (enabled) {
            mutableMoveResult.cost += Math.max(doubleValueArray[1], 0.9265693768820937);
            mutableMoveResult.destY = value2 - 1;
        } else {
            mutableMoveResult.destY = value2;
        }
        mutableMoveResult.destX = value4;
        mutableMoveResult.destZ = value5;
    }

    public MovementDiagonal(IBaritone baritone, BetterBlockPos betterBlockPos, EnumFacing enumFacing, EnumFacing enumFacing2, int value) {
        this(baritone, betterBlockPos, betterBlockPos.offsetFacing(enumFacing), betterBlockPos.offsetFacing(enumFacing2), enumFacing2, value);
    }

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        super.transformMovementState(movementState);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            return movementState;
        }
        if (this.playerContext.playerFeet().equals((Object)this.betterBlockPos3)) {
            return movementState.resolveMovementState3(MovementStatus.SUCCESS);
        }
        if (!(this.isActive3() || MovementHelper.canAcceptPlayerContext(this.playerContext, this.betterBlockPos) && this.getSet().contains((Object)this.playerContext.playerFeet().upPos()))) {
            return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
        }
        if (this.isActive4()) {
            movementState.resolveMovementState2(BaritoneInput.SPRINT, true);
        }
        MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPos3);
        return movementState;
    }

    private MovementDiagonal(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2, BetterBlockPos betterBlockPos3, BetterBlockPos betterBlockPos4) {
        super(baritone, betterBlockPos, betterBlockPos2, new BetterBlockPos[]{betterBlockPos3, betterBlockPos3.upPos(), betterBlockPos4, betterBlockPos4.upPos(), betterBlockPos2, betterBlockPos2.upPos()});
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        MutableMoveResult mutableMoveResult = new MutableMoveResult();
        MovementDiagonal.handleCalculationContext(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ, this.betterBlockPos3.blockX, this.betterBlockPos3.blockZ, mutableMoveResult);
        if (mutableMoveResult.destY != this.betterBlockPos3.blockY) {
            return 1000000.0;
        }
        return mutableMoveResult.cost;
    }

    private boolean isActive4() {
        if (MovementHelper.canAcceptPlayerContext(this.playerContext, this.playerContext.playerFeet()) && !((Boolean)BaritoneCore.getBaritoneSettings().sprintInWater.value).booleanValue()) {
            return false;
        }
        int value = 0;
        while (value < 4) {
            if (!MovementHelper.canAcceptPlayerContext9(this.playerContext, this.betterBlockPosArray[value])) {
                return false;
            }
            ++value;
        }
        return true;
    }
}

