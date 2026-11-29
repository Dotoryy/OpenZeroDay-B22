package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.AbstractNodeCostSearch;
import baritone.pathing.MovementHelper;
import baritone.pathing.PathingBehavior;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
import baritone.pathing.MovementDiagonal;
import baritone.pathing.MovementAscend;
import baritone.pathing.MovementDescend;
import baritone.pathing.MovementFall;
import baritone.pathing.MovementTraverse;
import baritone.api.utils.BaritoneApi;
import baritone.api.movement.BaritoneApiEntry;
import baritone.api.movement.BaritoneApiHelper;
import baritone.api.utils.IPlayerContext;
import baritone.api.movement.BlockStateInterface;
import baritone.api.utils.BaritoneGuiClientBlock;
import baritone.api.utils.BaritoneHelperEntry;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.movement.BaritoneInput;
import baritone.api.movement.MovementStatus;
import intent.zeroday.util.EntityUtilHelper;
import baritone.api.utils.IBaritone;
import baritone.api.utils.PlayerRotation;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.block.BlockLiquid;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Tuple;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;

public final class PathExecutor
implements BaritoneHelperCore,
BaritoneApiEntry {
    private transient IPlayerContext playerContext;
    private transient int count;
    private transient Double valueRef;
    private transient HashSet<BlockPos> visitedSet;
    private transient int first;
    private transient int baritoneApi2;
    private transient HashSet<BlockPos> visitedSet2 = new HashSet();
    private transient boolean active;
    private transient boolean active2;
    private transient boolean active3 = true;
    private static double coordVal = 2.0;
    private transient HashSet<BlockPos> visitedSet3 = new HashSet();
    private static double coordVal2 = 200.0;
    private transient BaritoneApi baritoneApi;
    private transient Integer integer;
    private static double coordVal3 = 3.0;
    private transient PathingBehavior pathingBehavior;

    private void updateState() {
        this.pathingBehavior.baritoneCore.getInputOverrideHandler2().updateState2();
    }

    private static final boolean canAcceptPlayerContext(IPlayerContext playerContext, MovementTraverse movementTraverse, MovementAscend movementAscend, BaritoneApiHelper baritoneApiHelper) {
        if (!((Boolean)BaritoneCore.getBaritoneSettings().sprintAscends.value).booleanValue()) {
            return false;
        }
        if (!movementTraverse.getBlockPos().equals((Object)movementAscend.getBlockPos().down())) {
            return false;
        }
        if (baritoneApiHelper.getBlockPos().getX() != movementAscend.getBlockPos().getX() || baritoneApiHelper.getBlockPos().getZ() != movementAscend.getBlockPos().getZ()) {
            return false;
        }
        if (!MovementHelper.canAcceptPlayerContext5(playerContext, movementTraverse.getBetterBlockPos3().downPos())) {
            return false;
        }
        if (!MovementHelper.canAcceptPlayerContext5(playerContext, movementAscend.getBetterBlockPos3().downPos())) {
            return false;
        }
        if (!movementAscend.betterBlockPosArray3.isEmpty()) {
            return false;
        }
        int value = 0;
        while (value < 2) {
            int value2 = 0;
            while (value2 < 3) {
                BetterBlockPos betterBlockPos = movementTraverse.getBetterBlockPos().upBy(value2);
                if (value == 1) {
                    betterBlockPos = new BetterBlockPos(betterBlockPos.add((Vec3i)movementTraverse.getBlockPos()));
                }
                if (!MovementHelper.canAcceptBlockState2(playerContext.world().getBlockState((BlockPos)betterBlockPos))) {
                    return false;
                }
                ++value2;
            }
            ++value;
        }
        if (MovementHelper.canAcceptBlock2(playerContext.world().getBlockState((BlockPos)movementTraverse.getBetterBlockPos().upBy(3)).getBlock())) {
            return false;
        }
        return !MovementHelper.canAcceptBlock2(playerContext.world().getBlockState((BlockPos)movementAscend.getBetterBlockPos3().upBy(2)).getBlock());
    }

    private Tuple resolveTuple(BaritoneApi baritoneApi) {
        double amountD = -1.0;
        BlockPos blockPos = null;
        for (BaritoneApiHelper baritoneApiHelper : baritoneApi.getList()) {
            for (BlockPos blockPos2 : ((MovementBase)baritoneApiHelper).getSet()) {
                double amountD2 = EntityUtilHelper.resolveDistance((Entity)this.playerContext.player(), (BlockPos)blockPos2);
                if (!(amountD2 < amountD) && amountD != -1.0) continue;
                amountD = amountD2;
                blockPos = blockPos2;
            }
        }
        return new Tuple((Object)amountD, blockPos);
    }

    public Set<BlockPos> getSet() {
        return Collections.unmodifiableSet(this.visitedSet3);
    }

    public Set<BlockPos> getSet2() {
        return Collections.unmodifiableSet(this.visitedSet);
    }

    private void updateState2() {
        this.updateState();
        this.count = 0;
    }

    private static final boolean canAcceptPlayerContext2(IPlayerContext playerContext, BaritoneApiHelper baritoneApiHelper, BaritoneApiHelper baritoneApiHelper2) {
        if (baritoneApiHelper2 instanceof MovementDescend && baritoneApiHelper2.getBlockPos().equals((Object)baritoneApiHelper.getBlockPos())) {
            return true;
        }
        if (!MovementHelper.canAcceptPlayerContext8(playerContext, baritoneApiHelper.getBetterBlockPos3().add((Vec3i)baritoneApiHelper.getBlockPos()))) {
            return false;
        }
        if (baritoneApiHelper2 instanceof MovementTraverse && baritoneApiHelper2.getBlockPos().down().equals((Object)baritoneApiHelper.getBlockPos())) {
            return true;
        }
        return baritoneApiHelper2 instanceof MovementDiagonal && (Boolean)BaritoneCore.getBaritoneSettings().allowOvershootDiagonalDescend.value != false;
    }

    public PathExecutor(PathingBehavior pathingBehavior, BaritoneApi baritoneApi) {
        this.visitedSet = new HashSet();
        this.pathingBehavior = pathingBehavior;
        this.playerContext = pathingBehavior.playerContext;
        this.baritoneApi = baritoneApi;
        this.baritoneApi2 = 0;
    }

    public int getBaritoneApi2() {
        return this.baritoneApi2;
    }

    public Set<BlockPos> getSet3() {
        return Collections.unmodifiableSet(this.visitedSet2);
    }

    private boolean isActive() {
        Optional<AbstractNodeCostSearch> optional = this.pathingBehavior.getOptional();
        if (!optional.isPresent()) {
            return false;
        }
        if (!this.playerContext.player().onGround) {
            return false;
        }
        if (!MovementHelper.canAcceptPlayerContext5(this.playerContext, this.playerContext.playerFeet().downPos())) {
            return false;
        }
        if (!MovementHelper.canAcceptPlayerContext9(this.playerContext, this.playerContext.playerFeet()) || !MovementHelper.canAcceptPlayerContext9(this.playerContext, this.playerContext.playerFeet().upPos())) {
            return false;
        }
        if (!((BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2)).isActive()) {
            return false;
        }
        Optional optional2 = optional.get().getOptional();
        if (!optional2.isPresent()) {
            return false;
        }
        List list = ((BaritoneApi)optional2.get()).getList2();
        if (list.size() < 3) {
            return false;
        }
        List list2 = list.subList(1, list.size());
        return list2.contains((Object)this.playerContext.playerFeet());
    }

    public BaritoneApi getBaritoneApi() {
        return this.baritoneApi;
    }

    public PathExecutor transformPathExecutor(PathExecutor pathExecutor) {
        if (pathExecutor == null) {
            return this.getPathExecutor();
        }
        return ((Optional<BaritoneGuiClientBlock>)BaritoneGuiClientBlock.resolveOptional((BaritoneApi)this.baritoneApi, (BaritoneApi)pathExecutor.baritoneApi, (boolean)false)).map(baritoneGuiClientBlock2 -> this.transformPathExecutor2(pathExecutor, baritoneGuiClientBlock2)).orElseGet(this::getPathExecutor);
    }

    private static final boolean canAcceptPlayerContext3(IPlayerContext playerContext, BaritoneApiHelper baritoneApiHelper) {
        double amountD = Math.abs((double)baritoneApiHelper.getBlockPos().getX() * ((double)baritoneApiHelper.getBetterBlockPos().blockZ + 0.5 - playerContext.player().posZ)) + Math.abs((double)baritoneApiHelper.getBlockPos().getZ() * ((double)baritoneApiHelper.getBetterBlockPos().blockX + 0.5 - playerContext.player().posX));
        if (amountD > 0.1) {
            return false;
        }
        BlockPos blockPos = baritoneApiHelper.getBetterBlockPos().subtract((Vec3i)baritoneApiHelper.getBlockPos()).up(2);
        if (MovementHelper.canAcceptBlockState2(playerContext.world().getBlockState(blockPos))) {
            return true;
        }
        double amountD2 = Math.abs((double)baritoneApiHelper.getBlockPos().getX() * ((double)blockPos.getX() + 0.5 - playerContext.player().posX)) + Math.abs((double)baritoneApiHelper.getBlockPos().getZ() * ((double)blockPos.getZ() + 0.5 - playerContext.player().posZ));
        return amountD2 > 0.8;
    }

    public boolean isActive2() {
        return this.active2;
    }

    private PathExecutor transformPathExecutor2(PathExecutor pathExecutor, BaritoneGuiClientBlock baritoneGuiClientBlock) {
        if (!baritoneGuiClientBlock.getBetterBlockPos2().equals((Object)pathExecutor.getBaritoneApi().getBetterBlockPos2())) {
            throw new IllegalStateException();
        }
        PathExecutor pathExecutor2 = new PathExecutor(this.pathingBehavior, (BaritoneApi)baritoneGuiClientBlock);
        pathExecutor2.baritoneApi2 = this.baritoneApi2;
        pathExecutor2.valueRef = this.valueRef;
        pathExecutor2.integer = this.integer;
        pathExecutor2.count = this.count;
        return pathExecutor2;
    }

    private boolean isActive3() {
        Tuple tuple;
        BaritoneApiHelper baritoneApiHelper;
        boolean enabled = this.pathingBehavior.baritoneCore.getInputOverrideHandler2().canAcceptBaritoneInput(BaritoneInput.SPRINT);
        this.pathingBehavior.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.SPRINT, false);
        if (!new CalculationContext((IBaritone)this.pathingBehavior.baritoneCore).hasFoodLevel) {
            return false;
        }
        BaritoneApiHelper baritoneApiHelper2 = (BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2);
        if (baritoneApiHelper2 instanceof MovementTraverse && this.baritoneApi2 < this.baritoneApi.getIndex() - 3 && (baritoneApiHelper = (BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2 + 1)) instanceof MovementAscend && PathExecutor.canAcceptPlayerContext(this.playerContext, (MovementTraverse)baritoneApiHelper2, (MovementAscend)baritoneApiHelper, (BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2 + 2))) {
            if (PathExecutor.canAcceptPlayerContext3(this.playerContext, baritoneApiHelper2)) {
                this.updateString("Skipping traverse to straight ascend");
                ++this.baritoneApi2;
                this.updateState2();
                this.isActive6();
                this.pathingBehavior.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.JUMP, true);
                return true;
            }
            this.updateString("Too far to the side to safely sprint ascend");
        }
        if (enabled) {
            return true;
        }
        if (baritoneApiHelper2 instanceof MovementDescend) {
            if (((MovementDescend)baritoneApiHelper2).isActive4() && !((MovementDescend)baritoneApiHelper2).isActive5()) {
                this.updateString("Sprinting would be unsafe");
                return false;
            }
            if (this.baritoneApi2 < this.baritoneApi.getIndex() - 2) {
                BaritoneApiHelper baritoneApiHelper3 = (BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2 + 1);
                if (baritoneApiHelper3 instanceof MovementAscend && baritoneApiHelper2.getBlockPos().up().equals((Object)baritoneApiHelper3.getBlockPos().down())) {
                    ++this.baritoneApi2;
                    this.updateState2();
                    this.isActive6();
                    this.updateString("Skipping descend to straight ascend");
                    return true;
                }
                if (PathExecutor.canAcceptPlayerContext2(this.playerContext, baritoneApiHelper2, baritoneApiHelper3)) {
                    if (this.playerContext.playerFeet().equals((Object)baritoneApiHelper2.getBetterBlockPos3())) {
                        ++this.baritoneApi2;
                        this.updateState2();
                        this.isActive6();
                    }
                    return true;
                }
            }
        }
        if (baritoneApiHelper2 instanceof MovementAscend && this.baritoneApi2 != 0) {
            BetterBlockPos betterBlockPos;
            BaritoneApiHelper baritoneApiHelper4 = (BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2 - 1);
            if (baritoneApiHelper4 instanceof MovementDescend && baritoneApiHelper4.getBlockPos().up().equals((Object)baritoneApiHelper2.getBlockPos().down()) && this.playerContext.player().posY >= (double)(betterBlockPos = baritoneApiHelper2.getBetterBlockPos().upPos()).getY() - 0.07) {
                this.pathingBehavior.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.JUMP, false);
                return true;
            }
            if (this.baritoneApi2 < this.baritoneApi.getIndex() - 2 && baritoneApiHelper4 instanceof MovementTraverse && PathExecutor.canAcceptPlayerContext(this.playerContext, (MovementTraverse)baritoneApiHelper4, (MovementAscend)baritoneApiHelper2, (BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2 + 1))) {
                return true;
            }
        }
        if (baritoneApiHelper2 instanceof MovementFall && (tuple = this.resolveTuple2((MovementFall)baritoneApiHelper2)) != null) {
            BetterBlockPos betterBlockPos = new BetterBlockPos((BlockPos)tuple.getSecond());
            if (!this.baritoneApi.getList2().contains((Object)betterBlockPos)) {
                throw new IllegalStateException();
            }
            if (this.playerContext.playerFeet().equals((Object)betterBlockPos)) {
                this.baritoneApi2 = this.baritoneApi.getList2().indexOf((Object)betterBlockPos);
                this.updateState2();
                this.isActive6();
                return true;
            }
            this.updateState();
            this.pathingBehavior.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation(BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)((Vec3)tuple.getFirst()), (PlayerRotation)this.playerContext.playerRotations()), false);
            this.pathingBehavior.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.MOVE_FORWARD, true);
            return true;
        }
        return false;
    }

    private boolean canAcceptTuple(Tuple tuple, double amountD) {
        double first = (Double)tuple.getFirst();
        if (!(first > amountD)) {
            return false;
        }
        if (!(this.baritoneApi.getList().get(this.baritoneApi2) instanceof MovementFall)) {
            return true;
        }
        BlockPos blockPos = (BlockPos)this.baritoneApi.getList2().get(this.baritoneApi2 + 1);
        return EntityUtilHelper.resolveDistance3((Entity)this.playerContext.player(), (BlockPos)blockPos) >= amountD;
    }

    private PathExecutor getPathExecutor() {
        if (this.baritoneApi2 <= (Integer)BaritoneCore.getBaritoneSettings().maxPathHistoryLength.value) {
            return this;
        }
        int value = (Integer)BaritoneCore.getBaritoneSettings().pathHistoryCutoffAmount.value;
        BaritoneHelperEntry baritoneHelperEntry = new BaritoneHelperEntry(this.baritoneApi, value, this.baritoneApi.getIndex() - 1);
        if (!baritoneHelperEntry.getBetterBlockPos2().equals((Object)this.baritoneApi.getBetterBlockPos2())) {
            throw new IllegalStateException();
        }
        this.updateString("Discarding earliest segment movements, length cut from " + this.baritoneApi.getIndex() + " to " + baritoneHelperEntry.getIndex());
        PathExecutor pathExecutor = new PathExecutor(this.pathingBehavior, (BaritoneApi)baritoneHelperEntry);
        pathExecutor.baritoneApi2 = this.baritoneApi2 - value;
        pathExecutor.valueRef = this.valueRef;
        if (this.integer != null) {
            pathExecutor.integer = this.integer - value;
        }
        pathExecutor.count = this.count;
        return pathExecutor;
    }

    public boolean isActive4() {
        return this.baritoneApi2 >= this.baritoneApi.getIndex();
    }

    public boolean isActive5() {
        return this.active;
    }

    public boolean isActive6() {
        if (this.baritoneApi2 == this.baritoneApi.getIndex() - 1) {
            ++this.baritoneApi2;
        }
        if (this.baritoneApi2 >= this.baritoneApi.getIndex()) {
            return true;
        }
        MovementBase list = (MovementBase)this.baritoneApi.getList().get(this.baritoneApi2);
        BetterBlockPos pos = this.playerContext.playerFeet();
        if (!list.getSet().contains((Object)pos)) {
            int baritoneApi2 = 0;
            while (baritoneApi2 < this.baritoneApi2 && baritoneApi2 < this.baritoneApi.getIndex()) {
                if (((MovementBase)this.baritoneApi.getList().get(baritoneApi2)).getSet().contains((Object)pos)) {
                    int baritoneApi3 = this.baritoneApi2;
                    int value = this.baritoneApi2 = baritoneApi2;
                    while (value <= baritoneApi3) {
                        ((BaritoneApiHelper)this.baritoneApi.getList().get(value)).updateState();
                        ++value;
                    }
                    this.updateState2();
                    this.isActive6();
                    return false;
                }
                ++baritoneApi2;
            }
            int value2 = this.baritoneApi2 + 3;
            while (value2 < this.baritoneApi.getIndex() - 1) {
                if (((MovementBase)this.baritoneApi.getList().get(value2)).getSet().contains((Object)pos)) {
                    if (value2 - this.baritoneApi2 > 2) {
                        this.updateString("Skipping forward " + (value2 - this.baritoneApi2) + " steps, to " + value2);
                    }
                    this.baritoneApi2 = value2 - 1;
                    this.updateState2();
                    this.isActive6();
                    return false;
                }
                ++value2;
            }
        }
        Tuple tuple2 = this.resolveTuple(this.baritoneApi);
        if (this.canAcceptTuple(tuple2, 2.0)) {
            ++this.first;
            System.out.println("FAR AWAY FROM PATH FOR " + this.first + " TICKS. Current distance: " + tuple2.getFirst() + ". Threshold: " + 2.0);
            if ((double)this.first > 200.0) {
                this.updateString("Too far away from path for too long, cancelling path");
                this.updateState3();
                return false;
            }
        } else {
            this.first = 0;
        }
        if (this.canAcceptTuple(tuple2, 3.0)) {
            this.updateString("too far from path");
            this.updateState3();
            return false;
        }
        BlockStateInterface blockStateInterface = new BlockStateInterface(this.playerContext);
        int value3 = this.baritoneApi2 - 10;
        while (value3 < this.baritoneApi2 + 10) {
            if (value3 >= 0 && value3 < this.baritoneApi.getList().size()) {
                MovementBase list2 = (MovementBase)this.baritoneApi.getList().get(value3);
                List<BlockPos> list3 = list2.resolveList(blockStateInterface);
                List<BlockPos> list4 = list2.resolveList2(blockStateInterface);
                List<BlockPos> list5 = list2.resolveList3(blockStateInterface);
                list2.resetState();
                if (!list3.equals(list2.resolveList(blockStateInterface))) {
                    this.active3 = true;
                }
                if (!list4.equals(list2.resolveList2(blockStateInterface))) {
                    this.active3 = true;
                }
                if (!list5.equals(list2.resolveList3(blockStateInterface))) {
                    this.active3 = true;
                }
            }
            ++value3;
        }
        if (this.active3) {
            HashSet<BlockPos> visitedSet2 = new HashSet<BlockPos>();
            HashSet<BlockPos> visitedSet3 = new HashSet<BlockPos>();
            HashSet<BlockPos> visitedSet = new HashSet<BlockPos>();
            int baritoneApi4 = this.baritoneApi2;
            while (baritoneApi4 < this.baritoneApi.getList().size()) {
                MovementBase list6 = (MovementBase)this.baritoneApi.getList().get(baritoneApi4);
                visitedSet2.addAll(list6.resolveList(blockStateInterface));
                visitedSet3.addAll(list6.resolveList2(blockStateInterface));
                visitedSet.addAll(list6.resolveList3(blockStateInterface));
                ++baritoneApi4;
            }
            this.visitedSet2 = visitedSet2;
            this.visitedSet3 = visitedSet3;
            this.visitedSet = visitedSet;
            this.active3 = false;
        }
        if (this.baritoneApi2 < this.baritoneApi.getList().size() - 1) {
            BaritoneApiHelper baritoneApiHelper5 = (BaritoneApiHelper)this.baritoneApi.getList().get(this.baritoneApi2 + 1);
            if (!this.pathingBehavior.baritoneCore.blockStateInterface.canAcceptIndex2(baritoneApiHelper5.getBetterBlockPos3().blockX, baritoneApiHelper5.getBetterBlockPos3().blockZ)) {
                this.updateString("Pausing since destination is at edge of loaded chunks");
                this.updateState();
                return true;
            }
        }
        boolean active = list.isActive();
        if (this.integer == null || this.integer != this.baritoneApi2) {
            this.integer = this.baritoneApi2;
            this.valueRef = list.getDistance();
            int value4 = 1;
            while (value4 < (Integer)BaritoneCore.getBaritoneSettings().costVerificationLookahead.value && this.baritoneApi2 + value4 < this.baritoneApi.getIndex() - 1) {
                if (((MovementBase)this.baritoneApi.getList().get(this.baritoneApi2 + value4)).resolveDistance4(this.pathingBehavior.getBaritoneItemStackHelper()) >= 1000000.0 && active) {
                    this.updateString("Something has changed in the world and a future movement has become impossible. Cancelling.");
                    this.updateState3();
                    return true;
                }
                ++value4;
            }
        }
        double amountD;
        if ((amountD = list.resolveDistance5(this.pathingBehavior.getBaritoneItemStackHelper())) >= 1000000.0 && active) {
            this.updateString("Something has changed in the world and this movement has become impossible. Cancelling.");
            this.updateState3();
            return true;
        }
        if (!list.isActive2() && amountD - this.valueRef > (Double)BaritoneCore.getBaritoneSettings().maxCostIncrease.value && active) {
            this.updateString("Original cost " + this.valueRef + " current cost " + amountD + ". Cancelling.");
            this.updateState3();
            return true;
        }
        if (this.isActive()) {
            this.updateString("Pausing since current best path is a backtrack");
            this.updateState();
            return true;
        }
        MovementStatus movementStatus = list.getMovementStatus();
        if (movementStatus == MovementStatus.UNREACHABLE || movementStatus == MovementStatus.FAILED) {
            this.updateString("Movement returns status " + movementStatus);
            this.updateState3();
            return true;
        }
        if (movementStatus == MovementStatus.SUCCESS) {
            ++this.baritoneApi2;
            this.updateState2();
            this.isActive6();
            return true;
        }
        this.active = this.isActive3();
        if (!this.active) {
            this.playerContext.player().setSprinting(false);
        }
        ++this.count;
        if ((double)this.count > this.valueRef + (double)((Integer)BaritoneCore.getBaritoneSettings().movementTimeoutTicks.value).intValue()) {
            this.updateString("This movement has taken too long (" + this.count + " ticks, expected " + this.valueRef + "). Cancelling.");
            this.updateState3();
            return true;
        }
        return active;
    }

    private Tuple resolveTuple2(MovementFall movementFall) {
        BlockPos blockPos = movementFall.getBlockPos();
        if (blockPos.getY() < -3) {
            return null;
        }
        if (!movementFall.betterBlockPosArray3.isEmpty()) {
            return null;
        }
        Vec3i vec3i = new Vec3i(blockPos.getX(), 0, blockPos.getZ());
        int value = this.baritoneApi2 + 1;
        block0: while (value < this.baritoneApi.getIndex() - 1 && value < this.baritoneApi2 + 3) {
            BaritoneApiHelper baritoneApiHelper = (BaritoneApiHelper)this.baritoneApi.getList().get(value);
            if (!(baritoneApiHelper instanceof MovementTraverse) || !vec3i.equals((Object)baritoneApiHelper.getBlockPos())) break;
            int posY = baritoneApiHelper.getBetterBlockPos3().blockY;
            while (posY <= movementFall.getBetterBlockPos().blockY + 1) {
                BlockPos blockPos2 = new BlockPos(baritoneApiHelper.getBetterBlockPos3().blockX, posY, baritoneApiHelper.getBetterBlockPos3().blockZ);
                if (!MovementHelper.canAcceptBlockState2(this.playerContext.world().getBlockState(blockPos2))) break block0;
                ++posY;
            }
            if (!MovementHelper.canAcceptPlayerContext5(this.playerContext, baritoneApiHelper.getBetterBlockPos3().downPos())) break;
            ++value;
        }
        if (--value == this.baritoneApi2) {
            return null;
        }
        double amountD = (double)(value - this.baritoneApi2) - 0.4;
        return new Tuple((Object)new Vec3((double)vec3i.getX() * amountD + (double)movementFall.getBetterBlockPos3().blockX + 0.5, (double)movementFall.getBetterBlockPos3().blockY, (double)vec3i.getZ() * amountD + (double)movementFall.getBetterBlockPos3().blockZ + 0.5), (Object)movementFall.getBetterBlockPos3().add(vec3i.getX() * (value - this.baritoneApi2), 0, vec3i.getZ() * (value - this.baritoneApi2)));
    }

    public boolean isActive7() {
        if (!this.playerContext.player().onGround && !(this.playerContext.world().getBlockState((BlockPos)this.playerContext.playerFeet()).getBlock() instanceof BlockLiquid)) {
            return false;
        }
        if (this.playerContext.player().motionY < -0.1) {
            return false;
        }
        int baritoneApi2 = this.baritoneApi.getList2().indexOf((Object)this.playerContext.playerFeet());
        if (baritoneApi2 == -1) {
            return false;
        }
        this.baritoneApi2 = baritoneApi2;
        this.updateState();
        return true;
    }

    private void updateState3() {
        this.updateState();
        this.pathingBehavior.baritoneCore.getInputOverrideHandler2().getBlockBreakHelper().updateState();
        this.baritoneApi2 = this.baritoneApi.getIndex() + 3;
        this.active2 = true;
    }
}

