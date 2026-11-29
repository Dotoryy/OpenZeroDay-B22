package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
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
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;

public final class MovementPillar
extends MovementBase {
    private static String g = "Unable to climb vines";

    public static final BlockPos resolveBlockPos(CalculationContext calcContext, BetterBlockPos betterBlockPos) {
        if (calcContext.resolveBlockState4((BlockPos)betterBlockPos.northPos()).getBlock().isBlockNormalCube()) {
            return betterBlockPos.northPos();
        }
        if (calcContext.resolveBlockState4((BlockPos)betterBlockPos.southPos()).getBlock().isBlockNormalCube()) {
            return betterBlockPos.southPos();
        }
        if (calcContext.resolveBlockState4((BlockPos)betterBlockPos.eastPos()).getBlock().isBlockNormalCube()) {
            return betterBlockPos.eastPos();
        }
        if (calcContext.resolveBlockState4((BlockPos)betterBlockPos.westPos()).getBlock().isBlockNormalCube()) {
            return betterBlockPos.westPos();
        }
        return null;
    }

    @Override
    protected Set<BetterBlockPos> getSet2() {
        return ImmutableSet.of(this.betterBlockPos, this.betterBlockPos3);
    }

    public static final double resolveDistance6(CalculationContext calcContext, int posX, int posY, int posZ) {
        Block block = calcContext.resolveBlockState(posX, posY, posZ).getBlock();
        boolean condition = block == Blocks.ladder || block == Blocks.vine;
        IBlockState iBlockState = calcContext.resolveBlockState(posX, posY - 1, posZ);
        if (!condition) {
            if (iBlockState.getBlock() == Blocks.ladder || iBlockState.getBlock() == Blocks.vine) {
                return 1000000.0;
            }
            if (iBlockState.getBlock() instanceof BlockSlab && !((BlockSlab)iBlockState.getBlock()).isDouble() && iBlockState.getValue((IProperty)BlockSlab.HALF) == BlockSlab.EnumBlockHalf.BOTTOM) {
                return 1000000.0;
            }
        }
        if (block == Blocks.vine && !MovementPillar.canAcceptCalculationContext2(calcContext, posX, posY, posZ)) {
            return 1000000.0;
        }
        IBlockState iBlockState2 = calcContext.resolveBlockState(posX, posY + 2, posZ);
        Block block2 = iBlockState2.getBlock();
        if (block2 instanceof BlockFenceGate) {
            return 1000000.0;
        }
        Block block3 = null;
        if (MovementHelper.canAcceptBlock(block2) && MovementHelper.canAcceptBlock(block) && MovementHelper.canAcceptBlock(block3 = calcContext.resolveBlockState(posX, posY + 1, posZ).getBlock())) {
            return 8.51063829787234;
        }
        double amountD = 0.0;
        if (!condition) {
            amountD = calcContext.resolveDistance3(posX, posY, posZ);
            if (amountD >= 1000000.0) {
                return 1000000.0;
            }
            if (iBlockState.getBlock() == Blocks.air) {
                amountD += 0.1;
            }
        }
        if (block instanceof BlockLiquid || iBlockState.getBlock() instanceof BlockLiquid && calcContext.hasValue5) {
            return 1000000.0;
        }
        double amountD2 = MovementHelper.resolveDistance(calcContext, posX, posY + 2, posZ, iBlockState2, true);
        if (amountD2 >= 1000000.0) {
            return 1000000.0;
        }
        if (amountD2 != 0.0) {
            if (block2 == Blocks.ladder || block2 == Blocks.vine) {
                amountD2 = 0.0;
            } else {
                IBlockState iBlockState3 = calcContext.resolveBlockState(posX, posY + 3, posZ);
                if (iBlockState3.getBlock() instanceof BlockFalling) {
                    if (block3 == null) {
                        block3 = calcContext.resolveBlockState(posX, posY + 1, posZ).getBlock();
                    }
                    if (!(block2 instanceof BlockFalling) || !(block3 instanceof BlockFalling)) {
                        return 1000000.0;
                    }
                }
            }
        }
        if (condition) {
            return 8.51063829787234 + amountD2 * 5.0;
        }
        return coordVal14 + amountD + calcContext.value4 + amountD2;
    }

    public static final boolean canAcceptCalculationContext2(CalculationContext calcContext, int posX, int posY, int posZ) {
        return calcContext.resolveBlockState(posX + 1, posY, posZ).getBlock().isBlockNormalCube() || calcContext.resolveBlockState(posX - 1, posY, posZ).getBlock().isBlockNormalCube() || calcContext.resolveBlockState(posX, posY, posZ + 1).getBlock().isBlockNormalCube() || calcContext.resolveBlockState(posX, posY, posZ - 1).getBlock().isBlockNormalCube();
    }

    @Override
    protected boolean canAcceptMovementState(MovementState movementState) {
        Block block;
        if ((this.playerContext.playerFeet().equals((Object)this.betterBlockPos) || this.playerContext.playerFeet().equals((Object)this.betterBlockPos.downPos())) && ((block = BlockStateInterface.resolveBlock((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos.downPos())) == Blocks.ladder || block == Blocks.vine)) {
            movementState.resolveMovementState2(BaritoneInput.SNEAK, true);
        }
        if (MovementHelper.canAcceptPlayerContext2(this.playerContext, this.betterBlockPos3.upPos())) {
            return true;
        }
        return super.canAcceptMovementState(movementState);
    }

    @Override
    public double resolveDistance4(CalculationContext calcContext) {
        return MovementPillar.resolveDistance6(calcContext, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ);
    }

    @Override
    public MovementState transformMovementState(MovementState movementState) {
        boolean condition;
        super.transformMovementState(movementState);
        if (movementState.getMovementStatus() != MovementStatus.RUNNING) {
            return movementState;
        }
        if (this.playerContext.playerFeet().blockY < this.betterBlockPos.blockY) {
            return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
        }
        IBlockState iBlockState = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos);
        if (MovementHelper.canAcceptBlock(iBlockState.getBlock()) && MovementHelper.canAcceptPlayerContext2(this.playerContext, this.betterBlockPos3)) {
            movementState.resolveMovementState(new MovementTarget(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos3), (PlayerRotation)this.playerContext.playerRotations()), false));
            Vec3 vec3 = EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos3);
            if (Math.abs(this.playerContext.player().posX - vec3.xCoord) > 0.2 || Math.abs(this.playerContext.player().posZ - vec3.zCoord) > 0.2) {
                movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
            }
            if (this.playerContext.playerFeet().equals((Object)this.betterBlockPos3)) {
                return movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
            return movementState;
        }
        boolean condition2 = iBlockState.getBlock() == Blocks.ladder || iBlockState.getBlock() == Blocks.vine;
        boolean condition3 = iBlockState.getBlock() == Blocks.vine;
        PlayerRotation rotation = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.player().getPositionEyes(1.0f), (Vec3)EntityUtilHelper.resolveVec32((BlockPos)this.betterBlockPos2), (PlayerRotation)new PlayerRotation(this.playerContext.player().rotationYaw, this.playerContext.player().horseJumpPower));
        if (!condition2) {
            movementState.resolveMovementState(new MovementTarget(new PlayerRotation(this.playerContext.player().rotationYaw, rotation.getPitch()), true));
        }
        boolean enabled = condition = MovementHelper.canAcceptPlayerContext5(this.playerContext, this.betterBlockPos) || condition2;
        if (condition2) {
            BlockPos blockPos;
            Object target = blockPos = condition3 ? MovementPillar.resolveBlockPos(new CalculationContext(this.baritone), this.betterBlockPos) : this.betterBlockPos.offsetFacing(((EnumFacing)iBlockState.getValue((IProperty)BlockLadder.FACING)).getOpposite());
            if (blockPos == null) {
                this.updateString(g);
                return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
            }
            if (this.playerContext.playerFeet().equals(blockPos.up()) || this.playerContext.playerFeet().equals((Object)this.betterBlockPos3)) {
                return movementState.resolveMovementState3(MovementStatus.SUCCESS);
            }
            if (MovementHelper.canAcceptBlockState3(BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos.downPos()))) {
                movementState.resolveMovementState2(BaritoneInput.JUMP, true);
            }
            MovementHelper.handlePlayerContext2(this.playerContext, movementState, blockPos);
            return movementState;
        }
        if (!((BaritoneCore)this.baritone).getBaritoneItemStackUtil().canAcceptFlag(true, this.betterBlockPos.blockX, this.betterBlockPos.blockY, this.betterBlockPos.blockZ)) {
            return movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
        }
        movementState.resolveMovementState2(BaritoneInput.SNEAK, this.playerContext.player().posY > (double)this.betterBlockPos3.getY() || this.playerContext.player().posY < (double)this.betterBlockPos.getY() + 0.2);
        double deltaX = this.playerContext.player().posX - ((double)this.betterBlockPos3.getX() + 0.5);
        double deltaZ = this.playerContext.player().posZ - ((double)this.betterBlockPos3.getZ() + 0.5);
        double distance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        double distance2 = Math.sqrt(this.playerContext.player().motionX * this.playerContext.player().motionX + this.playerContext.player().motionZ * this.playerContext.player().motionZ);
        if (distance > 0.17) {
            movementState.resolveMovementState2(BaritoneInput.MOVE_FORWARD, true);
            movementState.resolveMovementState(new MovementTarget(rotation, true));
        } else if (distance2 < 0.05) {
            movementState.resolveMovementState2(BaritoneInput.JUMP, this.playerContext.player().posY < (double)this.betterBlockPos3.getY());
        }
        if (!condition) {
            IBlockState iBlockState2 = BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)this.betterBlockPos);
            Block block = iBlockState2.getBlock();
            if (!(block instanceof BlockAir) && !iBlockState2.getBlock().getMaterial().isReplaceable()) {
                ((Optional<PlayerRotation>)BaritoneRotationUtil.resolveOptional((EntityPlayerSP)this.playerContext.player(), (BlockPos)this.betterBlockPos, (double)this.playerContext.playerController().getDistance())).map((PlayerRotation rot) -> MovementPillar.resolveMovementTarget(rot)).ifPresent(movementTarget -> ((MovementState)movementState).resolveMovementState(movementTarget));
                movementState.resolveMovementState2(BaritoneInput.JUMP, false);
                movementState.resolveMovementState2(BaritoneInput.CLICK_LEFT, true);
                condition = false;
            } else if (this.playerContext.player().isSneaking() && (Objects.equals((Object)this.betterBlockPos.downPos(), this.playerContext.objectMouseOver().getBlockPos()) || Objects.equals((Object)this.betterBlockPos, this.playerContext.objectMouseOver().getBlockPos())) && this.playerContext.player().posY > (double)this.betterBlockPos3.getY() + 0.1) {
                movementState.resolveMovementState2(BaritoneInput.CLICK_RIGHT, true);
            }
        }
        if (this.playerContext.playerFeet().equals((Object)this.betterBlockPos3) && condition) {
            return movementState.resolveMovementState3(MovementStatus.SUCCESS);
        }
        return movementState;
    }

    public MovementPillar(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2) {
        super(baritone, betterBlockPos, betterBlockPos2, new BetterBlockPos[]{betterBlockPos.upBy(2)}, betterBlockPos);
    }

    private static final MovementTarget resolveMovementTarget(PlayerRotation rotation) {
        return new MovementTarget(rotation, true);
    }
}

