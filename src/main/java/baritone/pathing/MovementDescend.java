package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.MovementBase;
import com.google.common.collect.ImmutableSet;
import baritone.api.utils.IPlayerContext;
import baritone.api.movement.BlockStateInterface;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.movement.MutableMoveResult;
import baritone.api.movement.MovementTarget;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import baritone.api.utils.IBaritone;
import baritone.api.utils.PlayerRotation;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;

public final class MovementDescend
extends MovementBase {
    private transient int betterBlockPos33 = 0;

    public static final void handleCalculationContext(CalculationContext calcContext, int value, int value2, int value3, int value4, int value5, MutableMoveResult mutableMoveResult) {
        double amountD = 0.0;
        IBlockState iBlockState = calcContext.resolveBlockState(value4, value2 - 1, value5);
        double amountD2 = amountD + MovementHelper.resolveDistance(calcContext, value4, value2 - 1, value5, iBlockState, false);
        if (amountD2 >= 1000000.0) {
            return;
        }
        double amountD3 = amountD2 + MovementHelper.resolveDistance2(calcContext, value4, value2, value5, false);
        if (amountD3 >= 1000000.0) {
            return;
        }
        double amountD4 = amountD3 + MovementHelper.resolveDistance2(calcContext, value4, value2 + 1, value5, true);
        if (amountD4 >= 1000000.0) {
            return;
        }
        Block block = calcContext.resolveBlockState(value, value2 - 1, value3).getBlock();
        if (block == Blocks.ladder || block == Blocks.vine) {
            return;
        }
        IBlockState iBlockState2 = calcContext.resolveBlockState(value4, value2 - 2, value5);
        if (!MovementHelper.canAcceptBlockStateInterface3(calcContext.blockStateInterface, value4, value2 - 2, value5, iBlockState2)) {
            MovementDescend.canAcceptCalculationContext2(calcContext, value, value2, value3, value4, value5, amountD4, iBlockState2, mutableMoveResult);
            return;
        }
        if (iBlockState.getBlock() == Blocks.ladder || iBlockState.getBlock() == Blocks.vine) {
            return;
        }
        double amountD5 = 3.7062775075283763;
        if (block == Blocks.soul_sand) {
            amountD5 *= 2.0;
        }
        double amountD6 = amountD4 + (amountD5 + Math.max(doubleValueArray[1], 0.9265693768820937));
        mutableMoveResult.destX = value4;
        mutableMoveResult.destY = value2 - 1;
        mutableMoveResult.destZ = value5;
        mutableMoveResult.cost = amountD6;
    }

    public MovementDescend(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2) {
        super(baritone, betterBlockPos, betterBlockPos2, new BetterBlockPos[]{betterBlockPos2.upBy(2), betterBlockPos2.upPos(), betterBlockPos2}, betterBlockPos2.downPos());
    }

    public boolean isActive4() {
        BlockPos blockPos = this.betterBlockPos3.subtract((Vec3i)this.betterBlockPos.downPos()).add((Vec3i)this.betterBlockPos3);
        if (this.isActive5()) {
            return true;
        }
        int value = 0;
        while (value <= 2) {
            if (MovementHelper.canAcceptBlock2(BlockStateInterface.resolveBlock((IPlayerContext)this.playerContext, (BlockPos)blockPos.up(value)))) {
                return true;
            }
            ++value;
        }
        return false;
    }

    @Override
    protected Set<BetterBlockPos> getSet2() {
        return ImmutableSet.of(this.betterBlockPos, this.betterBlockPos3.upPos(), this.betterBlockPos3);
    }

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        super.transformMovementState(movementState);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            return movementState;
        }
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        BlockPos blockPos = new BlockPos(this.betterBlockPos3.getX() * 2 - this.betterBlockPos.getX(), this.betterBlockPos3.getY(), this.betterBlockPos3.getZ() * 2 - this.betterBlockPos.getZ());
        if ((betterBlockPos.equals((Object)this.betterBlockPos3) || betterBlockPos.equals(blockPos)) && (MovementHelper.canAcceptPlayerContext(this.playerContext, this.betterBlockPos3) || this.playerContext.player().posY - (double)this.betterBlockPos3.getY() < 0.5)) {
            return movementState.resolveMovementState3(MovementStatus.SUCCESS);
        }
        if (this.isActive4()) {
            double amountD = ((double)this.betterBlockPos.getX() + 0.5) * 0.17 + ((double)this.betterBlockPos3.getX() + 0.5) * 0.83;
            double amountD2 = ((double)this.betterBlockPos.getZ() + 0.5) * 0.17 + ((double)this.betterBlockPos3.getZ() + 0.5) * 0.83;
            EntityPlayerSP entityPlayerSP = this.playerContext.player();
            movementState.resolveMovementState(new MovementTarget(new PlayerRotation(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)entityPlayerSP.getPositionEyes(1.0f), (Vec3)new Vec3(amountD, (double)this.betterBlockPos3.getY(), amountD2), (PlayerRotation)new PlayerRotation(entityPlayerSP.rotationYaw, entityPlayerSP.horseJumpPower)).getYaw(), entityPlayerSP.horseJumpPower), false)).resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
            return movementState;
        }
        double deltaX = this.playerContext.player().posX - ((double)this.betterBlockPos3.getX() + 0.5);
        double deltaZ = this.playerContext.player().posZ - ((double)this.betterBlockPos3.getZ() + 0.5);
        double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        double deltaX2 = this.playerContext.player().posX - ((double)this.betterBlockPos.getX() + 0.5);
        double deltaZ2 = this.playerContext.player().posZ - ((double)this.betterBlockPos.getZ() + 0.5);
        double distance2 = Math.sqrt(deltaX2 * deltaX2 + deltaZ2 * deltaZ2);
        if (!betterBlockPos.equals((Object)this.betterBlockPos3) || distance > 0.25) {
            if (this.betterBlockPos33++ < 20 && distance2 < 1.25) {
                MovementHelper.handlePlayerContext2(this.playerContext, movementState, blockPos);
            } else {
                MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPos3);
            }
        }
        return movementState;
    }

    @Override
    public void updateState() {
        super.updateState();
        this.betterBlockPos33 = 0;
    }

    public static final boolean canAcceptCalculationContext2(CalculationContext calcContext, int value, int value2, int value3, int value4, int value5, double amountD, IBlockState iBlockState, MutableMoveResult mutableMoveResult) {
        if (amountD != 0.0 && calcContext.resolveBlockState(value4, value2 + 2, value5).getBlock() instanceof BlockFalling) {
            return false;
        }
        if (!MovementHelper.canAcceptBlockStateInterface2(calcContext.blockStateInterface, value4, value2 - 2, value5, iBlockState)) {
            return false;
        }
        double amountD2 = 0.0;
        int value6 = value2;
        int value7 = 3;
        int value8;
        while ((value8 = value2 - value7) >= 0) {
            IBlockState iBlockState2 = calcContext.resolveBlockState(value4, value8, value5);
            int value9 = value7 - (value2 - value6);
            double amountD3 = 3.7062775075283767 + doubleValueArray[value9] + amountD + amountD2;
            if (MovementHelper.canAcceptBlock(iBlockState2.getBlock())) {
                if (!MovementHelper.canAcceptBlockStateInterface2(calcContext.blockStateInterface, value4, value8, value5, iBlockState2)) {
                    return false;
                }
                if (calcContext.hasValue5) {
                    return false;
                }
                if (MovementHelper.canAcceptIndex2(value4, value8, value5, iBlockState2, calcContext.blockStateInterface)) {
                    return false;
                }
                if (!MovementHelper.canAcceptBlockStateInterface(calcContext.blockStateInterface, value4, value8 - 1, value5)) {
                    return false;
                }
                mutableMoveResult.destX = value4;
                mutableMoveResult.destY = value8;
                mutableMoveResult.destZ = value5;
                mutableMoveResult.cost = amountD3;
                return false;
            }
            if (value9 <= 11 && (iBlockState2.getBlock() == Blocks.vine || iBlockState2.getBlock() == Blocks.ladder)) {
                double amountD4 = amountD2 + doubleValueArray[value9 - 1];
                amountD2 = amountD4 + 6.666666666666668;
                value6 = value8;
            } else if (!MovementHelper.canAcceptBlockStateInterface2(calcContext.blockStateInterface, value4, value8, value5, iBlockState2)) {
                if (!MovementHelper.canAcceptBlockStateInterface3(calcContext.blockStateInterface, value4, value8, value5, iBlockState2)) {
                    return false;
                }
                if (MovementHelper.canAcceptBlockState3(iBlockState2)) {
                    return false;
                }
                if (value9 <= calcContext.value + 1) {
                    mutableMoveResult.destX = value4;
                    mutableMoveResult.destY = value8 + 1;
                    mutableMoveResult.destZ = value5;
                    mutableMoveResult.cost = amountD3;
                    return false;
                }
                if (calcContext.isHellWorld && value9 <= calcContext.value3 + 1) {
                    mutableMoveResult.destX = value4;
                    mutableMoveResult.destY = value8 + 1;
                    mutableMoveResult.destZ = value5;
                    mutableMoveResult.cost = amountD3 + calcContext.getValue2();
                    return true;
                }
                return false;
            }
            ++value7;
        }
        return false;
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        MutableMoveResult mutableMoveResult = new MutableMoveResult();
        MovementDescend.handleCalculationContext(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ, this.betterBlockPos3.blockX, this.betterBlockPos3.blockZ, mutableMoveResult);
        if (mutableMoveResult.destY != this.betterBlockPos3.blockY) {
            return 1000000.0;
        }
        return mutableMoveResult.cost;
    }

    public boolean isActive5() {
        BlockPos blockPos = this.betterBlockPos3.subtract((Vec3i)this.betterBlockPos.downPos()).add((Vec3i)this.betterBlockPos3);
        return !MovementHelper.canAcceptPlayerContext9(this.playerContext, new BetterBlockPos(blockPos)) && MovementHelper.canAcceptPlayerContext9(this.playerContext, new BetterBlockPos(blockPos).upPos()) && MovementHelper.canAcceptPlayerContext9(this.playerContext, new BetterBlockPos(blockPos).upBy(2));
    }
}

