package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.AbstractNodeCostSearch;
import baritone.pathing.MovementHelper;
import baritone.pathing.PathExecutor;
import baritone.pathing.PathRenderer;
import baritone.pathing.BaritoneCore;
import baritone.pathing.AStarPathFinderCore;
import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.impl.combat.KillAura;
import intent.zeroday.module.impl.player.AutoEat;
import intent.zeroday.module.impl.player.Baritone;
import intent.zeroday.module.impl.player.Scaffold;
import baritone.api.utils.BaritoneApi;
import baritone.api.movement.BaritoneApiEntry;
import baritone.api.utils.BaritoneBaritoneApiUtil;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneLong2DoubleOpenHash;
import baritone.api.pathing.goals.BlockPosApiEntry;
import baritone.api.event.PathRenderEvent;
import baritone.api.event.SprintStateEvent;
import baritone.api.event.PlayerUpdateEvent;
import baritone.api.event.PathCalcEvent;
import baritone.api.event.PathCalcResultType;
import baritone.api.event.PathCalcResult;
import baritone.api.event.BaritoneTickType;
import baritone.api.event.BaritoneTickEvent;
import baritone.api.movement.IPathingBehavior;
import intent.zeroday.util.GuiClientBlockEntry;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.utils.IBaritone;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.LinkedBlockingQueue;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockVine;
import net.minecraft.util.BlockPos;

public final class PathingBehavior
extends BaritoneBaritoneApiUtil
implements BaritoneHelperCore,
IPathingBehavior {
    private transient boolean active;
    private transient boolean active2;
    private transient boolean active3;
    private transient boolean hasLinkedBlockingQueue;
    private transient Object valueRef = new Object();
    private transient CalculationContext calculationContext;
    private transient PathExecutor pathExecutor;
    private transient LinkedBlockingQueue<PathCalcEvent> linkedBlockingQueue;
    private transient BetterBlockPos betterBlockPos;
    private transient IGoal goal;
    private transient PathExecutor pathExecutor2;
    private transient Object valueRef2 = new Object();
    private transient boolean active4;
    private volatile transient AbstractNodeCostSearch abstractNodeCostSearch;
    private transient boolean active5;

    private static final double transformDistance(double amountD, double amountD2, BetterBlockPos betterBlockPos) {
        return ((double)betterBlockPos.blockX + 0.5 - amountD) * ((double)betterBlockPos.blockX + 0.5 - amountD) + ((double)betterBlockPos.blockZ + 0.5 - amountD2) * ((double)betterBlockPos.blockZ + 0.5 - amountD2);
    }

    public boolean isActive() {
        boolean active2 = this.isActive2();
        if (active2) {
            this.updateState5();
        }
        this.baritoneCore.getBaritoneGuiClientHelper().updateState();
        return active2;
    }

    public BaritoneApiEntry getBaritoneApiEntry() {
        return this.getPathExecutor2();
    }

    public static final AbstractNodeCostSearch resolveAbstractNodeCostSearch(BlockPos blockPos, IGoal goal, BaritoneApi baritoneApi, CalculationContext calcContext) {
        BlockPos blockPos2;
        IGoal goal2 = goal;
        if (((Boolean)BaritoneCore.getBaritoneSettings().simplifyUnloadedYCoord.value).booleanValue() && goal instanceof BlockPosApiEntry && !calcContext.blockStateInterface.canAcceptIndex2((blockPos2 = ((BlockPosApiEntry)goal).getBlockPos()).getX(), blockPos2.getZ())) {
            goal2 = new GoalXZ(blockPos2.getX(), blockPos2.getZ());
        }
        BaritoneLong2DoubleOpenHash baritoneLong2DoubleOpenHash = new BaritoneLong2DoubleOpenHash(calcContext.getBaritone().getBaritoneApiUtil(), baritoneApi, calcContext);
        return new AStarPathFinderCore(blockPos.getX(), blockPos.getY(), blockPos.getZ(), goal2, baritoneLong2DoubleOpenHash, calcContext);
    }

    private PathExecutor resolvePathExecutor(BaritoneApi baritoneApi) {
        return new PathExecutor(this, baritoneApi);
    }

    public IGoal getGuiClientBlockPos() {
        return this.goal;
    }

    public PathExecutor getPathExecutor2() {
        return this.pathExecutor2;
    }

    public boolean isHasLinkedBlockingQueue() {
        return this.hasLinkedBlockingQueue;
    }

    public PathingBehavior(BaritoneCore baritone) {
        super(baritone);
        this.linkedBlockingQueue = new LinkedBlockingQueue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public BetterBlockPos getBetterBlockPos() {
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        if (MovementHelper.canAcceptPlayerContext5(this.playerContext, betterBlockPos.downPos())) return betterBlockPos;
        if (!this.playerContext.player().onGround) {
            if (!MovementHelper.canAcceptPlayerContext5(this.playerContext, betterBlockPos.downPos().downPos())) return betterBlockPos;
            return betterBlockPos.downPos();
        }
        double posX = this.playerContext.player().posX;
        double posZ = this.playerContext.player().posZ;
        ArrayList<BetterBlockPos> list = new ArrayList<BetterBlockPos>();
        int value = -1;
        while (value <= 1) {
            int value2 = -1;
            while (value2 <= 1) {
                list.add(new BetterBlockPos(betterBlockPos.blockX + value, betterBlockPos.blockY, betterBlockPos.blockZ + value2));
                ++value2;
            }
            ++value;
        }
        list.sort(Comparator.comparingDouble(pos -> PathingBehavior.transformDistance(posX, posZ, pos)));
        int value3 = 0;
        while (value3 < 4) {
            BetterBlockPos betterBlockPos2 = (BetterBlockPos)((Object)list.get(value3));
            double absDeltaX = Math.abs((double)betterBlockPos2.blockX + 0.5 - posX);
            double absDeltaZ = Math.abs((double)betterBlockPos2.blockZ + 0.5 - posZ);
            if ((!(absDeltaX > 0.8) || !(absDeltaZ > 0.8)) && MovementHelper.canAcceptPlayerContext5(this.playerContext, betterBlockPos2.downPos()) && MovementHelper.canAcceptPlayerContext9(this.playerContext, betterBlockPos2) && MovementHelper.canAcceptPlayerContext9(this.playerContext, betterBlockPos2.upPos())) {
                return betterBlockPos2;
            }
            ++value3;
        }
        return betterBlockPos;
    }

    public void onPathRender(PathRenderEvent pathRenderEvent) {
        PathRenderer.writePathRenderEvent(pathRenderEvent, this);
    }

    public void onSprintState(SprintStateEvent sprintStateEvent) {
        if (this.pathExecutor != null) {
            sprintStateEvent.updateFlag(this.pathExecutor.isActive5());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean canAcceptGuiClientBlockUtil(GuiClientBlockUtil guiClientBlockUtil) {
        this.setGoal(guiClientBlockUtil.goal);
        this.calculationContext = guiClientBlockUtil instanceof GuiClientBlockEntry ? ((GuiClientBlockEntry)guiClientBlockUtil).calculationContext : new CalculationContext((IBaritone)this.baritoneCore, true);
        if (this.goal == null) {
            return false;
        }
        if (this.goal.canAcceptBlockPos((BlockPos)this.playerContext.playerFeet()) || this.goal.canAcceptBlockPos((BlockPos)this.betterBlockPos)) {
            return false;
        }
        Object valueRef2 = this.valueRef2;
        synchronized (valueRef2) {
            if (this.pathExecutor != null) {
                return false;
            }
            Object valueRef = this.valueRef;
            synchronized (valueRef) {
                if (this.abstractNodeCostSearch != null) {
                    return false;
                }
                this.onPathCalc2(PathCalcEvent.CALC_STARTED);
                this.handleBlockPos(this.betterBlockPos, true, this.calculationContext);
                return true;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void updateState2() {
        this.isActive();
        this.updateState5();
        Object valueRef = this.valueRef;
        synchronized (valueRef) {
            this.abstractNodeCostSearch = null;
        }
    }

    public CalculationContext getBaritoneItemStackHelper() {
        return this.calculationContext;
    }

    private void updateState3() {
        ArrayList<PathCalcEvent> list = new ArrayList<PathCalcEvent>();
        this.linkedBlockingQueue.drainTo(list);
        this.hasLinkedBlockingQueue = list.contains(PathCalcEvent.CALC_FAILED);
        for (PathCalcEvent pathCalcEvent : list) {
            this.baritoneCore.getGameEventHandler().onPathCalc(pathCalcEvent);
        }
    }

    public boolean isActive2() {
        return this.pathExecutor == null || this.active3;
    }

    public void resetState() {
        this.active5 = true;
    }

    public Optional<AbstractNodeCostSearch> getOptional() {
        return Optional.ofNullable(this.abstractNodeCostSearch);
    }

    private void handleBlockPos(BlockPos blockPos, boolean enabled, CalculationContext calcContext) {
        long value;
        long value2;
        if (!Thread.holdsLock(this.valueRef)) {
            throw new IllegalStateException("Must be called with synchronization on pathCalcLock");
        }
        if (this.abstractNodeCostSearch != null) {
            throw new IllegalStateException("Already doing it");
        }
        if (!calcContext.active) {
            throw new IllegalStateException("Improper context thread safety level");
        }
        IGoal goal = this.goal;
        if (goal == null) {
            this.updateString("no goal");
            return;
        }
        if (this.pathExecutor == null) {
            value2 = (Long)BaritoneCore.getBaritoneSettings().primaryTimeoutMS.value;
            value = (Long)BaritoneCore.getBaritoneSettings().failureTimeoutMS.value;
        } else {
            value2 = (Long)BaritoneCore.getBaritoneSettings().planAheadPrimaryTimeoutMS.value;
            value = (Long)BaritoneCore.getBaritoneSettings().planAheadFailureTimeoutMS.value;
        }
        AbstractNodeCostSearch abstractNodeCostSearch = PathingBehavior.resolveAbstractNodeCostSearch(blockPos, goal, this.pathExecutor == null ? null : this.pathExecutor.getBaritoneApi(), calcContext);
        if (!Objects.equals(abstractNodeCostSearch.getGuiClientBlockPos(), goal)) {
            this.updateString("Simplifying " + goal.getClass() + " to GoalXZ due to distance");
        }
        this.abstractNodeCostSearch = abstractNodeCostSearch;
        BaritoneCore.getBaritoneThreadPoolExecutor().execute(() -> this.handleFlag(enabled, blockPos, goal, abstractNodeCostSearch, value2, value));
    }

    public void onPlayerUpdate(PlayerUpdateEvent playerUpdateEvent) {
    }

    public void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
        this.updateState3();
        if (baritoneTickEvent.getBaritoneTickType() == BaritoneTickType.OUT) {
            this.updateState5();
            this.baritoneCore.getBaritoneGuiClientHelper().updateState();
            return;
        }
        this.betterBlockPos = this.getBetterBlockPos();
        this.baritoneCore.getBaritoneGuiClientHelper().updateState3();
        this.updateState6();
        this.updateState3();
    }

    public void setGoal(IGoal goal) {
        this.goal = goal;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void updateState4() {
        Object valueRef2 = this.valueRef2;
        synchronized (valueRef2) {
            this.getOptional().ifPresent(AbstractNodeCostSearch::resetState);
            if (!this.isActive2()) {
                return;
            }
            this.pathExecutor = null;
            this.pathExecutor2 = null;
        }
        this.active4 = true;
    }

    public PathExecutor getPathExecutor() {
        return this.pathExecutor;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void updateState5() {
        this.onPathCalc2(PathCalcEvent.CANCELED);
        Object valueRef2 = this.valueRef2;
        synchronized (valueRef2) {
            this.getOptional().ifPresent(AbstractNodeCostSearch::resetState);
            if (this.pathExecutor != null) {
                this.pathExecutor = null;
                this.pathExecutor2 = null;
                this.baritoneCore.getInputOverrideHandler2().updateState2();
                this.baritoneCore.getInputOverrideHandler2().getBlockBreakHelper().updateState();
            }
        }
    }

    private void onPathCalc2(PathCalcEvent pathCalcEvent) {
        this.linkedBlockingQueue.add(pathCalcEvent);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void handleFlag(boolean enabled, BlockPos blockPos, IGoal goal, AbstractNodeCostSearch abstractNodeCostSearch, long timestampMs, long timestampMs2) {
        if (enabled) {
            this.updateString("Starting to search for path from " + blockPos + " to " + goal);
        }
        PathCalcResult pathCalcResult = abstractNodeCostSearch.resolvePathCalcResult(timestampMs, timestampMs2);
        Object valueRef2 = this.valueRef2;
        synchronized (valueRef2) {
            Optional<PathExecutor> optional = pathCalcResult.getOptional().map(this::resolvePathExecutor);
            if (this.pathExecutor == null) {
                if (optional.isPresent()) {
                    if (optional.get().getBaritoneApi().getList2().contains((Object)this.betterBlockPos)) {
                        this.onPathCalc2(PathCalcEvent.CALC_FINISHED_NOW_EXECUTING);
                        this.pathExecutor = optional.get();
                    } else {
                        this.updateString("Warning: discarding orphan path segment with incorrect start");
                    }
                } else if (pathCalcResult.getPathCalcResultType() != PathCalcResultType.CANCELLATION && pathCalcResult.getPathCalcResultType() != PathCalcResultType.EXCEPTION) {
                    this.onPathCalc2(PathCalcEvent.CALC_FAILED);
                }
            } else if (this.pathExecutor2 == null) {
                if (optional.isPresent()) {
                    if (optional.get().getBaritoneApi().getBetterBlockPos().equals((Object)this.pathExecutor.getBaritoneApi().getBetterBlockPos2())) {
                        this.onPathCalc2(PathCalcEvent.NEXT_SEGMENT_CALC_FINISHED);
                        this.pathExecutor2 = optional.get();
                    } else {
                        this.updateString("Warning: discarding orphan next segment with incorrect start");
                    }
                } else {
                    this.onPathCalc2(PathCalcEvent.NEXT_CALC_FAILED);
                }
            } else {
                this.updateString2("Warning: PathingBehaivor illegal state! Discarding invalid path!");
            }
            if (enabled && this.pathExecutor != null && this.pathExecutor.getBaritoneApi() != null) {
                if (goal == null || goal.canAcceptBlockPos((BlockPos)this.pathExecutor.getBaritoneApi().getBetterBlockPos2())) {
                    this.updateString("Finished finding a path from " + blockPos + " to " + goal + ". " + this.pathExecutor.getBaritoneApi().getCount() + " nodes considered");
                } else {
                    this.updateString("Found path segment from " + blockPos + " towards " + goal + ". " + this.pathExecutor.getBaritoneApi().getCount() + " nodes considered");
                }
            }
            Object valueRef = this.valueRef;
            synchronized (valueRef) {
                this.abstractNodeCostSearch = null;
            }
        }
    }

    public boolean isActive3() {
        if (this.isActive2()) {
            this.updateState5();
            return true;
        }
        return false;
    }

    public BaritoneApiEntry getBaritoneApiEntry2() {
        return this.getPathExecutor();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void updateState6() {
        if (this.active5 && this.active3) {
            this.active5 = false;
            if (this.active) {
                this.baritoneCore.getInputOverrideHandler2().updateState2();
                this.baritoneCore.getInputOverrideHandler2().getBlockBreakHelper().updateState();
            }
            this.active = false;
            return;
        }
        this.active = true;
        if (this.active4) {
            this.active4 = false;
            this.baritoneCore.getInputOverrideHandler2().updateState2();
        }
        if (this.getPathExecutor() != null && ((Baritone)ZeroDayClient.computeObjectFromClass(Baritone.class)).assumeScaffoldSetting.isActive()) {
            boolean condition;
            BetterBlockPos betterBlockPos = (BetterBlockPos)((Object)this.getPathExecutor().getBaritoneApi().getList2().get(this.getPathExecutor().getBaritoneApi2()));
            BetterBlockPos betterBlockPos2 = this.getPathExecutor().getBaritoneApi2() + 1 < this.getPathExecutor().getBaritoneApi().getList2().size() ? (BetterBlockPos)((Object)this.getPathExecutor().getBaritoneApi().getList2().get(this.getPathExecutor().getBaritoneApi2() + 1)) : betterBlockPos;
            boolean enabled = true;
            int value = 0;
            int value2 = betterBlockPos2.getY() + 1;
            while (value2 > 0) {
                Block block = PathingBehavior.c_.theWorld.getBlockState(new BlockPos(betterBlockPos2.getX(), value2, betterBlockPos2.getZ())).getBlock();
                if (block instanceof BlockAir || block instanceof BlockVine || block instanceof BlockLadder || block instanceof BlockLiquid) {
                    ++value;
                    --value2;
                    continue;
                }
                enabled = false;
                break;
            }
            boolean enabled2 = condition = enabled && KillAura.entityLivingBase2 == null && !AutoEat.hasKeyBindUseItem;
            if (condition) {
                if (!((Scaffold)ZeroDayClient.computeObjectFromClass(Scaffold.class)).isActive6()) {
                    ((Scaffold)ZeroDayClient.computeObjectFromClass(Scaffold.class)).toggle();
                }
            } else if (((Scaffold)ZeroDayClient.computeObjectFromClass(Scaffold.class)).isActive6()) {
                ((Scaffold)ZeroDayClient.computeObjectFromClass(Scaffold.class)).toggle();
            }
        }
        Object valueRef2 = this.valueRef2;
        // MONITORENTER : object
        Object valueRef = this.valueRef;
        // MONITORENTER : object2
        if (this.abstractNodeCostSearch != null) {
            BetterBlockPos betterBlockPos = this.abstractNodeCostSearch.getBetterBlockPos();
            Optional optional = this.abstractNodeCostSearch.getOptional();
            if (!(this.pathExecutor != null && this.pathExecutor.getBaritoneApi().getBetterBlockPos2().equals((Object)betterBlockPos) || betterBlockPos.equals((Object)this.playerContext.playerFeet()) || betterBlockPos.equals((Object)this.betterBlockPos) || optional.isPresent() && (((BaritoneApi)optional.get()).getList2().contains((Object)this.playerContext.playerFeet()) || ((BaritoneApi)optional.get()).getList2().contains((Object)this.betterBlockPos)))) {
                this.abstractNodeCostSearch.resetState();
                this.abstractNodeCostSearch = null;
            }
        }
        // MONITOREXIT : object2
        if (this.pathExecutor == null) {
            // MONITOREXIT : object
            return;
        }
        this.active3 = this.pathExecutor.isActive6();
        if (this.pathExecutor.isActive2() || this.pathExecutor.isActive4()) {
            this.pathExecutor = null;
            if (this.goal == null || this.goal.canAcceptBlockPos((BlockPos)this.playerContext.playerFeet())) {
                this.updateString("All done. At " + this.goal);
                this.onPathCalc2(PathCalcEvent.AT_GOAL);
                this.pathExecutor2 = null;
                if (((Boolean)BaritoneCore.getBaritoneSettings().disconnectOnArrival.value).booleanValue()) {
                    this.playerContext.world().sendQuittingDisconnectingPacket();
                }
                // MONITOREXIT : object
                return;
            }
            if (this.pathExecutor2 != null && !this.pathExecutor2.getBaritoneApi().getList2().contains((Object)this.playerContext.playerFeet()) && !this.pathExecutor2.getBaritoneApi().getList2().contains((Object)this.betterBlockPos)) {
                this.updateString("Discarding next path as it does not contain current position");
                this.onPathCalc2(PathCalcEvent.DISCARD_NEXT);
                this.pathExecutor2 = null;
            }
            if (this.pathExecutor2 != null) {
                this.updateString("Continuing on to planned next path");
                this.onPathCalc2(PathCalcEvent.CONTINUING_ONTO_PLANNED_NEXT);
                this.pathExecutor = this.pathExecutor2;
                this.pathExecutor2 = null;
                this.pathExecutor.isActive6();
                // MONITOREXIT : object
                return;
            }
            Object valueRef3 = this.valueRef;
            // MONITORENTER : object3
            if (this.abstractNodeCostSearch != null) {
                this.onPathCalc2(PathCalcEvent.PATH_FINISHED_NEXT_STILL_CALCULATING);
                // MONITOREXIT : object3
                // MONITOREXIT : object
                return;
            }
            this.onPathCalc2(PathCalcEvent.CALC_STARTED);
            this.handleBlockPos(this.betterBlockPos, true, this.calculationContext);
            // MONITOREXIT : object3
            // MONITOREXIT : object
            return;
        }
        if (this.active3 && this.pathExecutor2 != null && this.pathExecutor2.isActive7()) {
            this.updateString("Splicing into planned next path early...");
            this.onPathCalc2(PathCalcEvent.SPLICING_ONTO_NEXT_EARLY);
            this.pathExecutor = this.pathExecutor2;
            this.pathExecutor2 = null;
            this.pathExecutor.isActive6();
            // MONITOREXIT : object
            return;
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().splicePath.value).booleanValue()) {
            this.pathExecutor = this.pathExecutor.transformPathExecutor(this.pathExecutor2);
        }
        if (this.pathExecutor2 != null && this.pathExecutor.getBaritoneApi().getBetterBlockPos2().equals((Object)this.pathExecutor2.getBaritoneApi().getBetterBlockPos2())) {
            this.pathExecutor2 = null;
        }
        Object valueRef4 = this.valueRef;
        // MONITORENTER : object4
        if (this.abstractNodeCostSearch != null) {
            // MONITOREXIT : object4
            // MONITOREXIT : object
            return;
        }
        if (this.pathExecutor2 != null) {
            // MONITOREXIT : object4
            // MONITOREXIT : object
            return;
        }
        if (this.goal == null || this.goal.canAcceptBlockPos((BlockPos)this.pathExecutor.getBaritoneApi().getBetterBlockPos2())) {
            // MONITOREXIT : object4
            // MONITOREXIT : object
            return;
        }
        if ((Double)this.resolveOptional(false).get() < (double)((Integer)BaritoneCore.getBaritoneSettings().planningTickLookahead.value).intValue()) {
            this.updateString("Path almost over. Planning ahead...");
            this.onPathCalc2(PathCalcEvent.NEXT_SEGMENT_CALC_STARTED);
            this.handleBlockPos(this.pathExecutor.getBaritoneApi().getBetterBlockPos2(), false, this.calculationContext);
        }
        // MONITOREXIT : object4
        // MONITOREXIT : object
        return;
    }
}

