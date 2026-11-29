package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.MovementBase;
import baritone.api.utils.IPlayerContext;
import baritone.api.movement.BlockStateInterface;
import baritone.api.movement.CalculationContext;
import baritone.api.movement.MutableMoveResult;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import baritone.api.utils.IBaritone;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public final class MovementParkour
extends MovementBase {
    private transient EnumFacing enumFacing;
    private static BetterBlockPos[] betterBlockPosArray2 = new BetterBlockPos[0];
    private transient int count;

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        super.transformMovementState(movementState);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            return movementState;
        }
        if (this.playerContext.player().isSwingInProgress) {
            this.updateString("Pausing parkour since hand is active");
            return movementState;
        }
        if (this.playerContext.playerFeet().blockY < this.betterBlockPos.blockY) {
            this.updateString("sorry");
            return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
        }
        if (this.count >= 4) {
            movementState.resolveMovementState2(BaritoneInput.SPRINT, true);
        }
        MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPos3);
        if (this.playerContext.playerFeet().equals((Object)this.betterBlockPos3)) {
            Block block = BlockStateInterface.resolveBlock((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos3);
            if (block == Blocks.vine || block == Blocks.ladder) {
                return movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
            if (this.playerContext.player().posY - (double)this.playerContext.playerFeet().getY() < 0.094) {
                movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
        } else if (!this.playerContext.playerFeet().equals((Object)this.betterBlockPos)) {
            if (this.playerContext.playerFeet().equals((Object)this.betterBlockPos.offsetFacing(this.enumFacing)) || this.playerContext.player().posY - (double)this.betterBlockPos.blockY > 1.0E-4) {
                if (!MovementHelper.canAcceptPlayerContext5(this.playerContext, this.betterBlockPos3.downPos()) && !this.playerContext.player().onGround && MovementHelper.resolveMovementHelperInner1(movementState, this.baritone, (BlockPos)this.betterBlockPos3.downPos(), true) == MovementHelper.Inner1.READY_TO_PLACE) {
                    movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
                }
                if (this.count == 3) {
                    double deltaX = (double)this.betterBlockPos.blockX + 0.5 - this.playerContext.player().posX;
                    double deltaZ = (double)this.betterBlockPos.blockZ + 0.5 - this.playerContext.player().posZ;
                    double maxVal = Math.max(Math.abs(deltaX), Math.abs(deltaZ));
                    if (maxVal < 0.7) {
                        return movementState;
                    }
                }
                movementState.resolveMovementState2(BaritoneInput.JUMP, true);
            } else if (!this.playerContext.playerFeet().equals((Object)this.betterBlockPos3.offsetFacing2(this.enumFacing, -1))) {
                movementState.resolveMovementState2(BaritoneInput.SPRINT, false);
                if (this.playerContext.playerFeet().equals((Object)this.betterBlockPos.offsetFacing2(this.enumFacing, -1))) {
                    MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPos);
                } else {
                    MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPos.offsetFacing2(this.enumFacing, -1));
                }
            }
        }
        return movementState;
    }

    private MovementParkour(IBaritone baritone, BetterBlockPos betterBlockPos, int count, EnumFacing enumFacing) {
        super(baritone, betterBlockPos, betterBlockPos.offsetFacing2(enumFacing, count), betterBlockPosArray2, betterBlockPos.offsetFacing2(enumFacing, count).downPos());
        this.enumFacing = enumFacing;
        this.count = count;
    }

    public static final void handleCalculationContext(CalculationContext calcContext, int posX, int posY, int posZ, EnumFacing enumFacing, MutableMoveResult mutableMoveResult) {
        boolean hasFoodLevel;
        boolean enabled;
        boolean matchesType;
        int frontOffsetZ;
        int value;
        int value2;
        boolean hasValue7 = calcContext.hasValue7;
        if (!hasValue7) {
            return;
        }
        int value3 = posY;
        if (value3 == 256 && !calcContext.hasValue2) {
            return;
        }
        CalculationContext calcContext2 = calcContext;
        int frontOffsetX = enumFacing.getFrontOffsetX();
        int value4 = posX + frontOffsetX;
        if (!MovementHelper.canAcceptCalculationContext(calcContext2, value4, value2 = posY, value = posZ + (frontOffsetZ = enumFacing.getFrontOffsetZ()))) {
            return;
        }
        IBlockState iBlockState = calcContext.resolveBlockState(posX + frontOffsetX, posY - 1, posZ + frontOffsetZ);
        boolean enabled2 = MovementHelper.canAcceptBlockStateInterface3(calcContext.blockStateInterface, posX + frontOffsetX, posY - 1, posZ + frontOffsetZ, iBlockState);
        if (enabled2) {
            return;
        }
        boolean enabled3 = MovementHelper.canAcceptBlock2(iBlockState.getBlock());
        if (enabled3 && iBlockState.getBlock() != Blocks.water && iBlockState.getBlock() != Blocks.flowing_water) {
            return;
        }
        boolean enabled4 = MovementHelper.canAcceptCalculationContext(calcContext, posX + frontOffsetX, posY + 1, posZ + frontOffsetZ);
        if (!enabled4) {
            return;
        }
        boolean enabled5 = MovementHelper.canAcceptCalculationContext(calcContext, posX + frontOffsetX, posY + 2, posZ + frontOffsetZ);
        if (!enabled5) {
            return;
        }
        if (!MovementHelper.canAcceptCalculationContext(calcContext, posX, posY + 2, posZ)) {
            return;
        }
        IBlockState iBlockState2 = calcContext.resolveBlockState(posX, posY - 1, posZ);
        Block block = Blocks.vine;
        Block block2 = iBlockState2.getBlock();
        if (block2 == block || iBlockState2.getBlock() == Blocks.ladder || (matchesType = iBlockState2.getBlock() instanceof BlockStairs) || (enabled = MovementHelper.canAcceptBlockState3(iBlockState2)) || iBlockState2.getBlock() instanceof BlockLiquid) {
            return;
        }
        int value5 = iBlockState2.getBlock() == Blocks.soul_sand ? 2 : ((hasFoodLevel = calcContext.hasFoodLevel) ? 4 : 3);
        int value6 = 2;
        while (value6 <= value5) {
            int value7 = 0;
            while (value7 < 4) {
                if (!MovementHelper.canAcceptCalculationContext(calcContext, posX + frontOffsetX * value6, posY + value7, posZ + frontOffsetZ * value6)) {
                    return;
                }
                ++value7;
            }
            CalculationContext calcContext3 = calcContext;
            IBlockState iBlockState3 = calcContext3.blockStateInterface.resolveBlockState(posX + frontOffsetX * value6, posY - 1, posZ + frontOffsetZ * value6);
            if (iBlockState3.getBlock() != Blocks.farmland && MovementHelper.canAcceptBlockStateInterface3(calcContext.blockStateInterface, posX + frontOffsetX * value6, posY - 1, posZ + frontOffsetZ * value6, iBlockState3)) {
                mutableMoveResult.destX = posX + frontOffsetX * value6;
                mutableMoveResult.destY = posY;
                mutableMoveResult.destZ = posZ + frontOffsetZ * value6;
                mutableMoveResult.cost = MovementParkour.resolveDistance6(value6) + calcContext.value4;
                return;
            }
            ++value6;
        }
        if (value5 != 4) {
            return;
        }
        if (!calcContext.hasValue4) {
            return;
        }
        int value8 = posX + 4 * frontOffsetX;
        int value9 = posZ + 4 * frontOffsetZ;
        double amountD = calcContext.resolveDistance3(value8, posY - 1, value9);
        if (amountD >= 1000000.0) {
            return;
        }
        IBlockState iBlockState4 = calcContext.resolveBlockState(value8, posY - 1, value9);
        if (!MovementHelper.canAcceptIndex(value8, posY - 1, value9, iBlockState4, calcContext.blockStateInterface)) {
            return;
        }
        int value10 = 0;
        while (value10 < 5) {
            int value11 = value8 + enumFacingArray[value10].getFrontOffsetX();
            int value12 = posY - 1 + enumFacingArray[value10].getFrontOffsetY();
            int value13 = value9 + enumFacingArray[value10].getFrontOffsetZ();
            if ((value11 != posX + frontOffsetX * 3 || value13 != posZ + frontOffsetZ * 3) && MovementHelper.canAcceptBlockStateInterface4(calcContext.blockStateInterface, value11, value12, value13)) {
                mutableMoveResult.destX = value8;
                mutableMoveResult.destY = posY;
                mutableMoveResult.destZ = value9;
                mutableMoveResult.cost = MovementParkour.resolveDistance6(4) + amountD + calcContext.value4;
                return;
            }
            ++value10;
        }
    }

    private static final double resolveDistance6(int value) {
        switch (value) {
            case 2: {
                return 9.26569376882094;
            }
            case 3: {
                return 13.89854065323141;
            }
            case 4: {
                return 14.255167498218103;
            }
        }
        throw new IllegalStateException("LOL " + value);
    }

    @Override
    protected Set<BetterBlockPos> getSet2() {
        HashSet<BetterBlockPos> set = new HashSet<BetterBlockPos>();
        int value = 0;
        while (value <= this.count) {
            int value2 = 0;
            while (value2 < 2) {
                set.add(this.betterBlockPos.offsetFacing2(this.enumFacing, value).upBy(value2));
                ++value2;
            }
            ++value;
        }
        return set;
    }

    @Override
    public boolean canAcceptMovementState2(MovementState movementState) {
        return movementState.getMovementStatus() != MovementStatus.RUNNING;
    }

    public static final MovementParkour resolveMovementParkour(CalculationContext calcContext, BetterBlockPos betterBlockPos, EnumFacing enumFacing) {
        MutableMoveResult mutableMoveResult = new MutableMoveResult();
        MovementParkour.handleCalculationContext(calcContext, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, enumFacing, mutableMoveResult);
        int value = Math.abs(mutableMoveResult.destX - betterBlockPos.blockX) + Math.abs(mutableMoveResult.destZ - betterBlockPos.blockZ);
        return new MovementParkour(calcContext.getBaritone(), betterBlockPos, value, enumFacing);
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        MutableMoveResult mutableMoveResult = new MutableMoveResult();
        MovementParkour.handleCalculationContext(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ, this.enumFacing, mutableMoveResult);
        if (mutableMoveResult.destX == this.betterBlockPos3.blockX && mutableMoveResult.destZ == this.betterBlockPos3.blockZ) {
            return mutableMoveResult.cost;
        }
        return 1000000.0;
    }
}

