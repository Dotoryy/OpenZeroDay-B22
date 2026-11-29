package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.MovementHelper;
import baritone.pathing.PathingBehavior;
import baritone.pathing.BaritoneCore;
import baritone.api.movement.BaritoneApiHelper;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import net.minecraft.block.BlockLiquid;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;

public abstract class MovementBase
implements MovementHelper,
BaritoneApiHelper {
    public transient List<BlockPos> betterBlockPos22 = null;
    protected transient BetterBlockPos betterBlockPos;
    protected transient IBaritone baritone;
    private transient MovementState movementState = new MovementState().resolveMovementState3(MovementStatus.PREPPING);
    private transient Boolean betterBlockPos32;
    private transient Double valueRef;
    public transient List<BlockPos> entries = null;
    protected transient BetterBlockPos betterBlockPos2;
    protected transient BetterBlockPos betterBlockPos3;
    protected transient IPlayerContext playerContext;
    private transient Set<BetterBlockPos> visitedSet = null;
    protected transient BetterBlockPos[] betterBlockPosArray;
    public transient List<BlockPos> betterBlockPosArray3 = null;
    public static EnumFacing[] enumFacingArray = new EnumFacing[]{EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.EAST, EnumFacing.WEST, EnumFacing.DOWN};

    public double resolveDistance3(CalculationContext calcContext) {
        if (this.valueRef == null) {
            this.valueRef = this.resolveDistance4(calcContext);
        }
        return this.valueRef;
    }

    public abstract double resolveDistance4(CalculationContext calcContext);

    public List resolveList(BlockStateInterface blockStateInterface) {
        if (this.betterBlockPosArray3 != null) {
            return this.betterBlockPosArray3;
        }
        ArrayList<BlockPos> betterBlockPosArray3 = new ArrayList<BlockPos>();
        BetterBlockPos[] betterBlockPosArray = this.betterBlockPosArray;
        int length = this.betterBlockPosArray.length;
        int value = 0;
        while (value < length) {
            BetterBlockPos betterBlockPos = betterBlockPosArray[value];
            if (!MovementHelper.canAcceptBlockStateInterface7(blockStateInterface, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ)) {
                betterBlockPosArray3.add(betterBlockPos);
            }
            ++value;
        }
        this.betterBlockPosArray3 = betterBlockPosArray3;
        return betterBlockPosArray3;
    }

    private void updatePlayerRotation(PlayerRotation rotation) {
        this.baritone.getLookBehavior().handlePlayerRotation(rotation, this.movementState.getMovementTarget().isActive());
    }

    public boolean isActive() {
        return this.canAcceptMovementState2(this.movementState);
    }

    public boolean isActive2() {
        return this.betterBlockPos32;
    }

    public List resolveList2(BlockStateInterface blockStateInterface) {
        if (this.betterBlockPos22 != null) {
            return this.betterBlockPos22;
        }
        ArrayList<BlockPos> betterBlockPos22 = new ArrayList<BlockPos>();
        if (this.betterBlockPos2 != null && !MovementHelper.canAcceptBlockStateInterface(blockStateInterface, this.betterBlockPos2.blockX, this.betterBlockPos2.blockY, this.betterBlockPos2.blockZ)) {
            betterBlockPos22.add(this.betterBlockPos2);
        }
        this.betterBlockPos22 = betterBlockPos22;
        return betterBlockPos22;
    }

    public MovementStatus getMovementStatus() {
        this.playerContext.player().capabilities.isFlying = false;
        this.movementState = this.transformMovementState(this.movementState);
        if (MovementHelper.canAcceptPlayerContext(this.playerContext, this.playerContext.playerFeet())) {
            this.movementState.resolveMovementState2(BaritoneInput.JUMP, true);
        }
        if (this.playerContext.player().isEntityInsideOpaqueBlock()) {
            this.playerContext.getOptional().ifPresent(pos -> this.updateBlockPos((BlockPos)pos));
            this.movementState.resolveMovementState2(BaritoneInput.CLICK_LEFT, true);
        }
        this.movementState.getMovementTarget().getOptional().ifPresent(this::updatePlayerRotation);
        this.baritone.getInputOverrideHandler().updateState2();
        this.movementState.getLookupMap().forEach(this::handleBaritoneInput);
        this.movementState.getLookupMap().clear();
        if (this.movementState.getMovementStatus().isActive()) {
            this.baritone.getInputOverrideHandler().updateState2();
        }
        return this.movementState.getMovementStatus();
    }

    private void handleBaritoneInput(BaritoneInput baritoneInput, Boolean instance) {
        this.baritone.getInputOverrideHandler().handleBaritoneInput(baritoneInput, instance.booleanValue());
    }

    public Set<BetterBlockPos> getSet() {
        if (this.visitedSet == null) {
            this.visitedSet = this.getSet2();
            Objects.requireNonNull(this.visitedSet);
        }
        return this.visitedSet;
    }

    protected boolean canAcceptMovementState(MovementState movementState) {
        if (movementState.getMovementStatus() == MovementStatus.WAITING) {
            return true;
        }
        boolean enabled = false;
        BetterBlockPos[] betterBlockPosArray = this.betterBlockPosArray;
        int length = this.betterBlockPosArray.length;
        int value = 0;
        while (value < length) {
            BetterBlockPos betterBlockPos = betterBlockPosArray[value];
            if (!this.playerContext.world().getEntitiesWithinAABB(EntityFallingBlock.class, new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 1.1, 1.0).offset((double)betterBlockPos.getX(), (double)betterBlockPos.getY(), (double)betterBlockPos.getZ())).isEmpty() && ((Boolean)BaritoneCore.getBaritoneSettings().pauseMiningForFallingBlocks.value).booleanValue()) {
                return false;
            }
            if (!MovementHelper.canAcceptPlayerContext9(this.playerContext, betterBlockPos) && !(BlockStateInterface.resolveBlock((IPlayerContext)this.playerContext, (BlockPos)betterBlockPos) instanceof BlockLiquid)) {
                boolean enabled2 = true;
                MovementHelper.handlePlayerContext3(this.playerContext, BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)betterBlockPos));
                Optional optional = BaritoneRotationUtil.resolveOptional((EntityPlayerSP)this.playerContext.player(), (BlockPos)betterBlockPos, (double)this.playerContext.playerController().getDistance());
                if (!optional.isPresent()) {
                    movementState.resolveMovementState(new MovementTarget(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.player().getPositionEyes(1.0f), (Vec3)EntityUtilHelper.resolveVec32((BlockPos)betterBlockPos), (PlayerRotation)this.playerContext.playerRotations()), true));
                    movementState.resolveMovementState2(BaritoneInput.CLICK_LEFT, true);
                    return false;
                }
                PlayerRotation rotation = (PlayerRotation)optional.get();
                movementState.resolveMovementState(new MovementTarget(rotation, true));
                if (this.playerContext.canAcceptBlockPos((BlockPos)betterBlockPos) || this.playerContext.playerRotations().canAcceptPlayerRotation2(rotation)) {
                    movementState.resolveMovementState2(BaritoneInput.CLICK_LEFT, true);
                }
                return false;
            }
            ++value;
        }
        if (enabled) {
            movementState.resolveMovementState3(MovementStatus.UNREACHABLE);
            return true;
        }
        return true;
    }

    public void updateDistance(double valueRef) {
        this.valueRef = valueRef;
    }

    public List resolveList3(BlockStateInterface blockStateInterface) {
        if (this.entries == null) {
            this.entries = new ArrayList<BlockPos>();
        }
        return this.entries;
    }

    protected boolean canAcceptMovementState2(MovementState movementState) {
        return true;
    }

    protected MovementBase(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2, BetterBlockPos[] betterBlockPosArray, BetterBlockPos betterBlockPos3) {
        this.baritone = baritone;
        this.playerContext = baritone.getBaritoneApiUtil();
        this.betterBlockPos = betterBlockPos;
        this.betterBlockPos3 = betterBlockPos2;
        this.betterBlockPosArray = betterBlockPosArray;
        this.betterBlockPos2 = betterBlockPos3;
    }

    public double resolveDistance5(CalculationContext calcContext) {
        this.valueRef = null;
        return this.resolveDistance3(calcContext);
    }

    public BetterBlockPos getBetterBlockPos3() {
        return this.betterBlockPos3;
    }

    protected MovementBase(IBaritone baritone, BetterBlockPos betterBlockPos, BetterBlockPos betterBlockPos2, BetterBlockPos[] betterBlockPosArray) {
        this(baritone, betterBlockPos, betterBlockPos2, betterBlockPosArray, null);
    }

    private void updateBlockPos(BlockPos blockPos) {
        MovementHelper.handlePlayerContext3(this.playerContext, BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)blockPos));
    }

    public BlockPos getBlockPos() {
        return this.getBetterBlockPos3().subtract((Vec3i)this.getBetterBlockPos());
    }

    public MovementState transformMovementState(MovementState movementState) {
        if (!this.canAcceptMovementState(movementState)) {
            return movementState.resolveMovementState3(MovementStatus.PREPPING);
        }
        if (movementState.getMovementStatus() == MovementStatus.PREPPING) {
            movementState.resolveMovementState3(MovementStatus.WAITING);
        }
        if (movementState.getMovementStatus() == MovementStatus.WAITING) {
            movementState.resolveMovementState3(MovementStatus.RUNNING);
        }
        return movementState;
    }

    protected boolean isActive3() {
        return this.getSet().contains((Object)this.playerContext.playerFeet()) || this.getSet().contains((Object)((PathingBehavior)this.baritone.getPathingBehavior2()).getBetterBlockPos());
    }

    public void updateCalculationContext(CalculationContext calcContext) {
        this.betterBlockPos32 = calcContext.blockStateInterface.canAcceptIndex2(this.betterBlockPos3.blockX, this.betterBlockPos3.blockZ);
    }

    public void updateState() {
        this.movementState = new MovementState().resolveMovementState3(MovementStatus.PREPPING);
    }

    protected abstract Set<BetterBlockPos> getSet2();

    public BetterBlockPos getBetterBlockPos() {
        return this.betterBlockPos;
    }

    public double getDistance() throws NullPointerException {
        return this.valueRef;
    }

    public BlockPos[] getBetterBlockPosArray() {
        return this.betterBlockPosArray;
    }

    public void resetState() {
        this.betterBlockPosArray3 = null;
        this.betterBlockPos22 = null;
        this.entries = null;
    }
}

