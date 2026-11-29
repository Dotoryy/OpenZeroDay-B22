package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
import baritone.pathing.MovementPillar;
import com.google.common.collect.ImmutableSet;
import baritone.api.utils.IPlayerContext;
import baritone.api.movement.BlockStateInterface;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.movement.MovementTarget;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import intent.zeroday.util.EntityUtilHelper;
import baritone.api.utils.IBaritone;
import baritone.api.utils.PlayerRotation;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public final class MovementTraverse
extends MovementBase {
    private static int[] intValueArray;
    private static String g;
    private transient boolean hasOpposite = true;

    @Override
    public boolean canAcceptMovementState2(MovementState movementState) {
        return movementState.getMovementStatus() != MovementStatus.RUNNING || MovementHelper.canAcceptPlayerContext5(this.playerContext, this.betterBlockPos3.downPos());
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        return MovementTraverse.resolveDistance6(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ, this.betterBlockPos3.blockX, this.betterBlockPos3.blockZ);
    }

    @Override
    protected boolean canAcceptMovementState(MovementState movementState) {
        Block block;
        if ((this.playerContext.playerFeet().equals((Object)this.betterBlockPos) || this.playerContext.playerFeet().equals((Object)this.betterBlockPos.downPos())) && ((block = BlockStateInterface.resolveBlock((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos.downPos())) == Blocks.ladder || block == Blocks.vine)) {
            movementState.resolveMovementState2(BaritoneInput.SNEAK, true);
        }
        return super.canAcceptMovementState(movementState);
    }

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        double maxVal;
        boolean condition;
        super.transformMovementState(movementState);
        IBlockState iBlockState = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPosArray[0]);
        IBlockState iBlockState2 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPosArray[1]);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            if (!((Boolean)BaritoneCore.getBaritoneSettings().walkWhileBreaking.value).booleanValue()) {
                return movementState;
            }
            if (movementState.getMovementStatus() != MovementStatus.PREPPING) {
                return movementState;
            }
            if (MovementHelper.canAcceptBlock2(iBlockState.getBlock())) {
                return movementState;
            }
            if (MovementHelper.canAcceptBlock2(iBlockState2.getBlock())) {
                return movementState;
            }
            double maxVal2 = Math.max(Math.abs(this.playerContext.player().posX - ((double)this.betterBlockPos3.getX() + 0.5)), Math.abs(this.playerContext.player().posZ - ((double)this.betterBlockPos3.getZ() + 0.5)));
            if (maxVal2 < 0.83) {
                return movementState;
            }
            if (!movementState.getMovementTarget().getOptional().isPresent()) {
                return movementState;
            }
            float yaw = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)EntityUtilHelper.resolveVec3((World)this.playerContext.world(), (BlockPos)this.betterBlockPos3), (PlayerRotation)this.playerContext.playerRotations()).getYaw();
            float pitch = ((PlayerRotation)movementState.getMovementTarget().getOptional().get()).getPitch();
            if (iBlockState.getBlock().isFullCube() || iBlockState.getBlock() instanceof BlockAir && (iBlockState2.getBlock().isFullCube() || iBlockState2.getBlock() instanceof BlockAir)) {
                pitch = 26.0f;
            }
            return movementState.resolveMovementState(new MovementTarget(new PlayerRotation(yaw, pitch), true)).resolveMovementState2(BaritoneInput.MOVE_FORWARD, true).resolveMovementState2(BaritoneInput.SPRINT, true);
        }
        movementState.resolveMovementState2(BaritoneInput.SNEAK, false);
        Block block = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos.downPos()).getBlock();
        boolean enabled = condition = block == Blocks.ladder || block == Blocks.vine;
        if ((iBlockState.getBlock() instanceof BlockDoor || iBlockState2.getBlock() instanceof BlockDoor) && (iBlockState.getBlock() instanceof BlockDoor && !MovementHelper.canAcceptPlayerContext6(this.playerContext, (BlockPos)this.betterBlockPos, (BlockPos)this.betterBlockPos3) || iBlockState2.getBlock() instanceof BlockDoor && !MovementHelper.canAcceptPlayerContext6(this.playerContext, (BlockPos)this.betterBlockPos3, (BlockPos)this.betterBlockPos)) && !Blocks.iron_door.equals(iBlockState.getBlock()) && !Blocks.iron_door.equals(iBlockState2.getBlock())) {
            return movementState.resolveMovementState(new MovementTarget(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)EntityUtilHelper.resolveVec3((World)this.playerContext.world(), (BlockPos)this.betterBlockPosArray[0]), (PlayerRotation)this.playerContext.playerRotations()), true)).resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
        }
        if (iBlockState.getBlock() instanceof BlockFenceGate || iBlockState2.getBlock() instanceof BlockFenceGate) {
            BetterBlockPos betterBlockPos = !MovementHelper.canAcceptPlayerContext7(this.playerContext, this.betterBlockPosArray[0], this.betterBlockPos.upPos()) ? this.betterBlockPosArray[0] : (!MovementHelper.canAcceptPlayerContext7(this.playerContext, this.betterBlockPosArray[1], this.betterBlockPos) ? this.betterBlockPosArray[1] : null);
            if (betterBlockPos != null) {
                return movementState.resolveMovementState(new MovementTarget(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)EntityUtilHelper.resolveVec3((World)this.playerContext.world(), (BlockPos)betterBlockPos), (PlayerRotation)this.playerContext.playerRotations()), true)).resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
            }
        }
        boolean condition2 = MovementHelper.canAcceptPlayerContext5(this.playerContext, this.betterBlockPos2) || condition;
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        if (betterBlockPos.getY() != this.betterBlockPos3.getY() && !condition) {
            this.updateString(g);
            if (betterBlockPos.getY() < this.betterBlockPos3.getY()) {
                return movementState.resolveMovementState2(BaritoneInput.JUMP, true);
            }
            return movementState;
        }
        if (condition2) {
            if (betterBlockPos.equals((Object)this.betterBlockPos3)) {
                return movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
            if (((Boolean)BaritoneCore.getBaritoneSettings().overshootTraverse.value).booleanValue() && (betterBlockPos.equals(this.betterBlockPos3.add((Vec3i)this.getBlockPos())) || betterBlockPos.equals(this.betterBlockPos3.add((Vec3i)this.getBlockPos()).add((Vec3i)this.getBlockPos())))) {
                return movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
            Block block2 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos).getBlock();
            Block block3 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos.upPos()).getBlock();
            if (this.playerContext.player().posY > (double)this.betterBlockPos.blockY + 0.1 && !this.playerContext.player().onGround && (block2 == Blocks.vine || block2 == Blocks.ladder || block3 == Blocks.vine || block3 == Blocks.ladder)) {
                return movementState;
            }
            BlockPos blockPos = this.betterBlockPos3.subtract((Vec3i)this.betterBlockPos).add((Vec3i)this.betterBlockPos3);
            Block block4 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)blockPos).getBlock();
            Block block5 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)blockPos.up()).getBlock();
            if (!(!this.hasOpposite || MovementHelper.canAcceptPlayerContext(this.playerContext, betterBlockPos) && !((Boolean)BaritoneCore.getBaritoneSettings().sprintInWater.value).booleanValue() || MovementHelper.canAcceptBlock2(block4) && !MovementHelper.canAcceptBlock(block4) || MovementHelper.canAcceptBlock2(block5))) {
                movementState.resolveMovementState2(BaritoneInput.SPRINT, true);
            }
            IBlockState iBlockState3 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos3.downPos());
            BlockPos betterBlockPos3 = this.betterBlockPosArray[0];
            if (betterBlockPos.getY() != this.betterBlockPos3.getY() && condition && (iBlockState3.getBlock() == Blocks.vine || iBlockState3.getBlock() == Blocks.ladder)) {
                betterBlockPos3 = iBlockState3.getBlock() == Blocks.vine ? MovementPillar.resolveBlockPos(new CalculationContext(this.baritone), this.betterBlockPos3.downPos()) : this.betterBlockPos3.offsetFacing(((EnumFacing)iBlockState3.getValue((IProperty)BlockLadder.FACING)).getOpposite());
            }
            MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)betterBlockPos3);
            return movementState;
        }
        this.hasOpposite = false;
        Block block6 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)betterBlockPos.down()).getBlock();
        if ((block6.equals(Blocks.soul_sand) || block6 instanceof BlockSlab) && (maxVal = Math.max(Math.abs((double)this.betterBlockPos3.getX() + 0.5 - this.playerContext.player().posX), Math.abs((double)this.betterBlockPos3.getZ() + 0.5 - this.playerContext.player().posZ))) < 0.85) {
            MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPos3);
            return movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, false).resolveMovementState2(BaritoneInput.MOVE_BACK, true);
        }
        double maxVal3 = Math.max(Math.abs(this.playerContext.player().posX - ((double)this.betterBlockPos3.getX() + 0.5)), Math.abs(this.playerContext.player().posZ - ((double)this.betterBlockPos3.getZ() + 0.5)));
        MovementHelper.Inner1 inner1 = MovementHelper.resolveMovementHelperInner1(movementState, this.baritone, (BlockPos)this.betterBlockPos3.downPos(), false);
        if ((inner1 == MovementHelper.Inner1.READY_TO_PLACE || maxVal3 < 0.6) && !((Boolean)BaritoneCore.getBaritoneSettings().assumeSafeWalk.value).booleanValue()) {
            movementState.resolveMovementState2(BaritoneInput.SNEAK, true);
        }
        switch (MovementTraverse.getIndexArray()[inner1.ordinal()]) {
            case 1: {
                if (this.playerContext.player().isSneaking() || ((Boolean)BaritoneCore.getBaritoneSettings().assumeSafeWalk.value).booleanValue()) {
                    movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
                }
                return movementState;
            }
            case 2: {
                if (maxVal3 > 0.83) {
                    float yaw2 = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos3), (PlayerRotation)this.playerContext.playerRotations()).getYaw();
                    if ((double)Math.abs(movementState.getMovementTarget().playerRotation.getYaw() - yaw2) < 0.1) {
                        return movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
                    }
                } else if (this.playerContext.playerRotations().canAcceptPlayerRotation2(movementState.getMovementTarget().playerRotation)) {
                    return movementState.resolveMovementState2(BaritoneInput.CLICK_LEFT, true);
                }
                return movementState;
            }
        }
        if (!betterBlockPos.equals((Object)this.betterBlockPos3)) {
            MovementHelper.handlePlayerContext2(this.playerContext, movementState, (BlockPos)this.betterBlockPosArray[0]);
            return movementState;
        }
        double amountD = ((double)(this.betterBlockPos3.getX() + this.betterBlockPos.getX()) + 1.0) * 0.5;
        double amountD2 = ((double)(this.betterBlockPos3.getY() + this.betterBlockPos.getY()) - 1.0) * 0.5;
        double amountD3 = ((double)(this.betterBlockPos3.getZ() + this.betterBlockPos.getZ()) + 1.0) * 0.5;
        BetterBlockPos betterBlockPos4 = this.betterBlockPos.downPos();
        PlayerRotation rotation = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)new Vec3(amountD, amountD2, amountD3), (PlayerRotation)this.playerContext.playerRotations());
        float pitch2 = rotation.getPitch();
        double maxVal4 = Math.max(Math.abs(this.playerContext.player().posX - amountD), Math.abs(this.playerContext.player().posZ - amountD3));
        if (maxVal4 < 0.29) {
            float yaw3 = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos3), (Vec3)this.playerContext.playerHead(), (PlayerRotation)this.playerContext.playerRotations()).getYaw();
            movementState.resolveMovementState(new MovementTarget(new PlayerRotation(yaw3, pitch2), true));
            movementState.resolveMovementState2(BaritoneInput.MOVE_BACK, true);
        } else {
            movementState.resolveMovementState(new MovementTarget(rotation, true));
        }
        if (this.playerContext.canAcceptBlockPos((BlockPos)betterBlockPos4)) {
            return movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
        }
        if (this.playerContext.playerRotations().canAcceptPlayerRotation2(movementState.getMovementTarget().playerRotation)) {
            movementState.resolveMovementState2(BaritoneInput.CLICK_LEFT, true);
        }
        return movementState;
    }

    @Override
    protected Set<BetterBlockPos> getSet2() {
        return ImmutableSet.of(this.betterBlockPos, this.betterBlockPos3);
    }

    static {
        g = "Wrong Y coordinate";
    }

    static final int[] getIndexArray() {
        if (intValueArray != null) {
            return intValueArray;
        }
        int[] nArray = new int[MovementHelper.Inner1.values().length];
        try {
            nArray[MovementHelper.Inner1.WAITING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[MovementHelper.Inner1.NO_OPTION.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[MovementHelper.Inner1.READY_TO_PLACE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        intValueArray = nArray;
        return nArray;
    }

    @Override
    public void updateState() {
        super.updateState();
        this.hasOpposite = true;
    }

    public static final double resolveDistance6(CalculationContext calcContext, int value, int value2, int value3, int value4, int value5) {
        boolean condition;
        IBlockState iBlockState = calcContext.resolveBlockState(value4, value2 + 1, value5);
        IBlockState iBlockState2 = calcContext.resolveBlockState(value4, value2, value5);
        IBlockState iBlockState3 = calcContext.resolveBlockState(value4, value2 - 1, value5);
        Block block = calcContext.resolveBlock(value, value2 - 1, value3);
        if (MovementHelper.canAcceptBlockStateInterface3(calcContext.blockStateInterface, value4, value2 - 1, value5, iBlockState3)) {
            double amountD = 4.63284688441047;
            boolean enabled = false;
            if (MovementHelper.canAcceptBlock(iBlockState.getBlock()) || MovementHelper.canAcceptBlock(iBlockState2.getBlock())) {
                amountD = calcContext.coordVal;
                enabled = true;
            } else {
                if (iBlockState3.getBlock() == Blocks.soul_sand) {
                    amountD += 2.316423442205235;
                } else if (iBlockState3.getBlock() == Blocks.water) {
                    amountD += calcContext.value6;
                }
                if (block == Blocks.soul_sand) {
                    amountD += 2.316423442205235;
                }
            }
            double amountD2 = MovementHelper.resolveDistance(calcContext, value4, value2, value5, iBlockState2, false);
            if (amountD2 >= 1000000.0) {
                return 1000000.0;
            }
            double amountD3 = MovementHelper.resolveDistance(calcContext, value4, value2 + 1, value5, iBlockState, true);
            if (amountD2 == 0.0 && amountD3 == 0.0) {
                if (!enabled && calcContext.hasFoodLevel) {
                    amountD *= 0.7692444761225944;
                }
                return amountD;
            }
            if (block == Blocks.ladder || block == Blocks.vine) {
                amountD2 *= 5.0;
                amountD3 *= 5.0;
            }
            return amountD + amountD2 + amountD3;
        }
        if (block == Blocks.ladder || block == Blocks.vine) {
            return 1000000.0;
        }
        if (!MovementHelper.canAcceptIndex(value4, value2 - 1, value5, iBlockState3, calcContext.blockStateInterface)) {
            return 1000000.0;
        }
        boolean enabled2 = condition = MovementHelper.canAcceptBlock(iBlockState.getBlock()) || MovementHelper.canAcceptBlock(iBlockState2.getBlock());
        if (MovementHelper.canAcceptBlock(iBlockState3.getBlock()) && condition) {
            return 1000000.0;
        }
        double amountD4 = calcContext.resolveDistance3(value4, value2 - 1, value5);
        if (amountD4 >= 1000000.0) {
            return 1000000.0;
        }
        double amountD5 = MovementHelper.resolveDistance(calcContext, value4, value2, value5, iBlockState2, false);
        if (amountD5 >= 1000000.0) {
            return 1000000.0;
        }
        double amountD6 = MovementHelper.resolveDistance(calcContext, value4, value2 + 1, value5, iBlockState, true);
        double amountD7 = condition ? calcContext.coordVal : 4.632846884410469;
        int value6 = 0;
        while (value6 < 5) {
            int value7 = value4 + enumFacingArray[value6].getFrontOffsetX();
            int value8 = value2 - 1 + enumFacingArray[value6].getFrontOffsetY();
            int value9 = value5 + enumFacingArray[value6].getFrontOffsetZ();
            if ((value7 != value || value9 != value3) && MovementHelper.canAcceptBlockStateInterface4(calcContext.blockStateInterface, value7, value8, value9)) {
                return amountD7 + amountD4 + amountD5 + amountD6;
            }
            ++value6;
        }
        if (block == Blocks.soul_sand || block instanceof BlockSlab && !((BlockSlab)block).isDouble()) {
            return 1000000.0;
        }
        if (block != Blocks.flowing_water && block != Blocks.water) {
            double amountD8 = amountD7 * 3.3207692307692307;
            return amountD8 + amountD4 + amountD5 + amountD6;
        }
        return 1000000.0;
    }

    public MovementTraverse(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2) {
        super(baritone, betterBlockPos, betterBlockPos2, new BetterBlockPos[]{betterBlockPos2.upPos(), betterBlockPos2}, betterBlockPos2.downPos());
    }
}

