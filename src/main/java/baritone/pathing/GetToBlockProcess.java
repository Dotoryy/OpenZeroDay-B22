package baritone.pathing;

import baritone.pathing.GoalBlock;
import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.MineProcess;
import baritone.pathing.BaritoneCore;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.movement.BaritoneInput;
import baritone.api.process.PathingCommandType;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalRunAwayFrom;
import baritone.api.pathing.goals.GoalTwoBlocks;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.utils.IBaritone;
import baritone.api.process.IGetToBlockProcess;
import baritone.api.utils.PlayerRotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.util.BlockPos;

public final class GetToBlockProcess
extends BaritoneProcessBase
implements IGetToBlockProcess {
    private transient BlockPos blockPos;
    private transient int openContainer = 0;
    private transient int value = 0;
    private transient List<BlockPos> entries;
    public transient List<BlockPos> entries2;
    private transient List<Block> entries3;

    private boolean canAcceptBlockPos(BlockPos blockPos, BlockPos blockPos2) {
        int absDeltaZ;
        int absDeltaY;
        int absDeltaX = Math.abs(blockPos.getX() - blockPos2.getX());
        return absDeltaX + (absDeltaY = Math.abs(blockPos.getY() - blockPos2.getY())) + (absDeltaZ = Math.abs(blockPos.getZ() - blockPos2.getZ())) == 1;
    }

    public GetToBlockProcess(BaritoneCore baritone) {
        super(baritone);
    }

    public synchronized void resetState() {
        this.entries3 = null;
        this.entries2 = null;
        this.blockPos = null;
        this.entries = null;
        this.baritoneCore.getInputOverrideHandler2().updateState2();
    }

    public boolean isActive3() {
        return this.entries2 != null && !this.entries2.isEmpty();
    }

    public boolean isActive2() {
        return this.entries3 != null;
    }

    public synchronized boolean isActive4() {
        ArrayList<BlockPos> list = new ArrayList<BlockPos>();
        this.entries2.stream().min(Comparator.comparingDouble(pos -> ((EntityPlayerSP)this.playerContext.player()).getDistanceSq(pos))).ifPresent(list::add);
        block0: while (true) {
            for (BlockPos blockPos : this.entries2) {
                for (BlockPos blockPos2 : list) {
                    if (!this.canAcceptBlockPos(blockPos, blockPos2)) continue;
                    list.add(blockPos);
                    this.entries2.remove(blockPos);
                    continue block0;
                }
            }
            break;
        }
        list.size();
        this.updateString("Blacklisting unreachable locations " + list);
        this.entries.addAll(list);
        return !list.isEmpty();
    }

    private static final IGoal[] resolveGoalArray(int value) {
        return new IGoal[value];
    }

    private IGoal resolveGoal(BlockPos blockPos) {
        for (Block block : this.entries3) {
            if (!this.canAcceptBlock(block)) continue;
            return new GoalTwoBlocks(blockPos);
        }
        for (Block block : this.entries3) {
            if (!this.canAcceptBlock2(block) || !this.baritoneCore.blockStateInterface.resolveBlockState2(blockPos.up()).getBlock().isBlockNormalCube()) continue;
            return new GoalBlock(blockPos.up());
        }
        return new GoalGetToBlock(blockPos);
    }

    private synchronized void handleList(List list, CalculationContext calcContext) {
        List list2 = MineProcess.resolveList2(calcContext, this.entries3, 64, list, this.entries);
        if (this.entries != null) {
            list2.removeIf(this.entries::contains);
        }
        this.entries2 = list2;
    }

    private boolean canAcceptList(List<Block> list) {
        if (!((Boolean)BaritoneCore.getBaritoneSettings().rightClickContainerOnArrival.value).booleanValue()) {
            return false;
        }
        for (Block block : list) {
            if (block != Blocks.crafting_table && block != Blocks.furnace && block != Blocks.lit_furnace && block != Blocks.ender_chest && block != Blocks.chest && block != Blocks.trapped_chest) continue;
            return true;
        }
        return false;
    }

    public synchronized GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        if (this.entries2 == null) {
            this.handleList(new ArrayList(), new CalculationContext((IBaritone)this.baritoneCore));
        }
        if (this.entries2.isEmpty()) {
            if (((Boolean)BaritoneCore.getBaritoneSettings().exploreForBlocks.value).booleanValue() && !enabled) {
                return new GuiClientBlockUtil((IGoal)new GoalRunAwayFrom(1.0, new BlockPos[]{this.blockPos}){

                    public boolean canAcceptIndex(int posX, int posY, int posZ) {
                        return false;
                    }
                }, PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH);
            }
            this.updateString2("No known locations of " + this.entries3 + ", canceling GetToBlock");
            if (enabled2) {
                this.resetState();
            }
            return new GuiClientBlockUtil(null, PathingCommandType.CANCEL_AND_SET_GOAL);
        }
        GoalComposite goalCompositeHelper = new GoalComposite((IGoal[])this.entries2.stream().map(this::resolveGoal).toArray(GetToBlockProcess::resolveGoalArray));
        if (enabled) {
            if (((Boolean)BaritoneCore.getBaritoneSettings().blacklistClosestOnFailure.value).booleanValue()) {
                this.updateString2("Unable to find any path to " + this.entries3 + ", blacklisting presumably unreachable closest instances...");
                this.isActive4();
                return this.resolveGuiClientBlockUtil(false, enabled2);
            }
            this.updateString2("Unable to find any path to " + this.entries3 + ", canceling GetToBlock");
            if (enabled2) {
                this.resetState();
            }
            return new GuiClientBlockUtil((IGoal)goalCompositeHelper, PathingCommandType.CANCEL_AND_SET_GOAL);
        }
        int value = (Integer)BaritoneCore.getBaritoneSettings().mineGoalUpdateInterval.value;
        if (value != 0 && this.value++ % value == 0) {
            ArrayList<BlockPos> list = new ArrayList<BlockPos>(this.entries2);
            CalculationContext calcContext = new CalculationContext((IBaritone)this.baritoneCore, true);
            BaritoneCore.getBaritoneThreadPoolExecutor().execute(() -> this.handleList2(list, calcContext));
        }
        if (goalCompositeHelper.canAcceptBlockPos((BlockPos)this.playerContext.playerFeet()) && goalCompositeHelper.canAcceptBlockPos((BlockPos)this.baritoneCore.getPathingBehavior().getBetterBlockPos()) && enabled2) {
            if (!this.canAcceptList(this.entries3)) {
                this.resetState();
                return new GuiClientBlockUtil(null, PathingCommandType.CANCEL_AND_SET_GOAL);
            }
            if (this.isActive5()) {
                this.resetState();
                return new GuiClientBlockUtil(null, PathingCommandType.CANCEL_AND_SET_GOAL);
            }
        }
        return new GuiClientBlockUtil((IGoal)goalCompositeHelper, PathingCommandType.REVALIDATE_GOAL_AND_PATH);
    }

    private void handleList2(List list, CalculationContext calcContext) {
        this.handleList(list, calcContext);
    }

    private boolean canAcceptBlock(Block block) {
        if (!((Boolean)BaritoneCore.getBaritoneSettings().enterPortal.value).booleanValue()) {
            return false;
        }
        return block == Blocks.portal;
    }

    private boolean canAcceptBlock2(Block block) {
        if (!this.canAcceptList(Arrays.asList(block))) {
            return false;
        }
        return block == Blocks.ender_chest || block == Blocks.chest || block == Blocks.trapped_chest;
    }

    public String getString() {
        if (this.entries2.isEmpty()) {
            return "Exploring randomly to find " + this.entries3 + ", no known locations";
        }
        return "Get To " + this.entries3 + ", " + this.entries2.size() + " known locations";
    }

    public void updateBlockArray(Block ... blockArray) {
        this.resetState();
        this.entries3 = Arrays.asList(blockArray);
        this.value = 0;
        this.blockPos = this.playerContext.playerFeet();
        this.entries = new ArrayList<BlockPos>();
        this.openContainer = 0;
        this.handleList(new ArrayList(), new CalculationContext((IBaritone)this.baritoneCore));
    }

    private boolean isActive5() {
        for (BlockPos blockPos : this.entries2) {
            Optional optional = BaritoneRotationUtil.resolveOptional((EntityPlayerSP)this.playerContext.player(), (BlockPos)blockPos, (double)this.playerContext.playerController().getDistance());
            if (!optional.isPresent()) continue;
            this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation((PlayerRotation)optional.get(), true);
            if (this.entries2.contains(this.playerContext.getOptional().orElse(null))) {
                this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_RIGHT, true);
                if (!(this.playerContext.player().openContainer instanceof ContainerPlayer)) {
                    return true;
                }
            }
            if (this.openContainer++ > 20) {
                this.updateString2("Right click timed out");
                return true;
            }
            return false;
        }
        this.updateString2("Arrived but failed to right click open");
        return true;
    }
}

