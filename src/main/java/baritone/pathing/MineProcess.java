package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.GoalBlock;
import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.BaritoneCore;
import baritone.api.process.IMineProcess;
import baritone.api.utils.IPlayerContext;
import baritone.api.movement.BlockStateInterface;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.utils.BaritoneType;
import intent.zeroday.util.BitSetHelper;
import intent.zeroday.util.BlockUtilHelper;
import baritone.api.movement.BaritoneInput;
import baritone.api.process.PathingCommandType;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalRunAwayFrom;
import baritone.api.pathing.goals.GoalTwoBlocks;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.utils.IBaritone;
import baritone.api.utils.PlayerRotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public final class MineProcess
extends BaritoneProcessBase
implements IMineProcess {
    private transient BlockPos blockPos;
    private transient List<Block> value;
    private transient List<BlockPos> present;
    private transient int count;
    private transient int value2;
    private transient GoalRunAwayFrom goalRunAwayFrom;
    private transient List<BlockPos> entries;
    private static int count2 = 64;

    private static final boolean canAcceptList(List<BlockPos> list, List<Block> list2, CalculationContext calcContext, BlockPos blockPos) {
        for (BlockPos blockPos2 : list) {
            if (!(blockPos2.distanceSq((Vec3i)blockPos) <= 9.0) || !list2.contains(calcContext.resolveBlock(blockPos2.getX(), blockPos2.getY(), blockPos2.getZ()))) continue;
            MineProcess.canAcceptCalculationContext2(calcContext, blockPos2);
        }
        return false;
    }

    private void updateState() {
        this.present.addAll(MineProcess.transformList(this.value, this.playerContext.world()));
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        BlockStateInterface blockStateInterface = new BlockStateInterface(this.playerContext);
        double amountD = 20.0;
        int deltaX = betterBlockPos.getX() - 10;
        while (deltaX <= betterBlockPos.getX() + 10) {
            int deltaY = betterBlockPos.getY() - 10;
            while (deltaY <= betterBlockPos.getY() + 10) {
                int deltaZ = betterBlockPos.getZ() - 10;
                while (deltaZ <= betterBlockPos.getZ() + 10) {
                    if (this.value.contains(blockStateInterface.resolveBlockState(deltaX, deltaY, deltaZ).getBlock())) {
                        BlockPos blockPos = new BlockPos(deltaX, deltaY, deltaZ);
                        if (((Boolean)BaritoneCore.getBaritoneSettings().legitMineIncludeDiagonals.value).booleanValue() && this.present.stream().anyMatch(pos -> MineProcess.canAcceptBlockPos5(blockPos, pos)) || BaritoneRotationUtil.resolveOptional((EntityPlayerSP)this.playerContext.player(), (BlockPos)blockPos, (double)amountD).isPresent()) {
                            this.present.add(blockPos);
                        }
                    }
                    ++deltaZ;
                }
                ++deltaY;
            }
            ++deltaX;
        }
        this.present = MineProcess.resolveList(new CalculationContext((IBaritone)this.baritoneCore), this.present, this.value, 64, this.entries);
    }

    private static final Block[] resolveBlockArray(int value) {
        return new Block[value];
    }

    public void handleIndex(int value, String ... stringArray) {
        Block[] blockArray = stringArray == null || stringArray.length == 0 ? null : (Block[])Arrays.stream(stringArray).map(BlockUtilHelper::resolveBlock2).toArray(MineProcess::resolveBlockArray);
        this.handleIndex2(value, blockArray);
    }

    private static final IGoal[] resolveGoalArray(int value) {
        return new IGoal[value];
    }

    public MineProcess(BaritoneCore baritone) {
        super(baritone);
    }

    private static final List<BlockPos> resolveList(CalculationContext calcContext, List<BlockPos> list, List<Block> list2, int value, List<BlockPos> list3) {
        List<BlockPos> list4 = MineProcess.transformList(list2, calcContext.world);
        list4.removeIf(pos2 -> MineProcess.canAcceptList(list, list2, calcContext, pos2));
        List<BlockPos> list5 = list.stream().distinct().filter(pos3 -> MineProcess.canAcceptCalculationContext3(calcContext, list2, list4, pos3)).filter(pos4 -> MineProcess.canAcceptCalculationContext(calcContext, pos4)).filter(pos5 -> MineProcess.canAcceptList2(list3, pos5)).sorted(Comparator.comparingDouble(pos6 -> ((EntityPlayerSP)calcContext.getBaritone().getBaritoneApiUtil().player()).getDistanceSq(pos6))).collect(Collectors.toList());
        if (list5.size() > value) {
            return list5.subList(0, value);
        }
        return list5;
    }

    private static final boolean canAcceptCalculationContext(CalculationContext calcContext, BlockPos blockPos) {
        return MineProcess.canAcceptCalculationContext2(calcContext, blockPos);
    }

    public String getString() {
        return "Mine " + this.value;
    }

    public static final boolean canAcceptCalculationContext2(CalculationContext calcContext, BlockPos blockPos) {
        if (MovementHelper.resolveDistance(calcContext, blockPos.getX(), blockPos.getY(), blockPos.getZ(), calcContext.blockStateInterface.resolveBlockState2(blockPos), true) >= 1000000.0) {
            return false;
        }
        return calcContext.blockStateInterface.resolveBlockState2(blockPos.up()).getBlock() != Blocks.bedrock || calcContext.blockStateInterface.resolveBlockState2(blockPos.down()).getBlock() != Blocks.bedrock;
    }

    public static final List<BlockPos> transformList(List<Block> list, World world) {
        if (!((Boolean)BaritoneCore.getBaritoneSettings().mineScanDroppedItems.value).booleanValue()) {
            return Collections.emptyList();
        }
        HashSet<Item> set = new HashSet<Item>();
        if (list != null) {
            for (Block block : list) {
                if (block == null) continue;
                Item item = block.getItemDropped(block.getDefaultState(), new Random(), 0);
                Item item2 = Item.getItemFromBlock((Block)block);
                set.add(item);
                set.add(item2);
            }
        }
        ArrayList<BlockPos> list2 = new ArrayList<BlockPos>();
        try {
            for (Entity entity : world.loadedEntityList) {
                EntityItem entityItem;
                if (!(entity instanceof EntityItem) || !set.contains((entityItem = (EntityItem)entity).getEntityItem().getItem())) continue;
                list2.add(new BlockPos(entity));
            }
        }
        catch (ConcurrentModificationException concurrentModificationException) {
            // empty catch block
        }
        return list2;
    }

    private void handleList(List list, CalculationContext calcContext) {
        this.handleList2(list, calcContext);
    }

    public boolean isActive2() {
        return this.value != null;
    }

    private IGoal resolveGoal(BlockPos blockPos, List list) {
        boolean enabled;
        boolean enabled2 = enabled = !(this.baritoneCore.blockStateInterface.resolveBlockState2(blockPos.up()).getBlock() instanceof BlockFalling);
        if (!((Boolean)BaritoneCore.getBaritoneSettings().forceInternalMining.value).booleanValue()) {
            if (enabled) {
                return new Inner2(blockPos);
            }
            return new GoalTwoBlocks(blockPos);
        }
        boolean enabled3 = this.canAcceptBlockPos(blockPos.up(), this.playerContext, list);
        boolean enabled4 = this.canAcceptBlockPos(blockPos.down(), this.playerContext, list);
        boolean enabled5 = this.canAcceptBlockPos(blockPos.down(2), this.playerContext, list);
        if (enabled3 == enabled4) {
            if (enabled5 && enabled) {
                return new Inner2(blockPos);
            }
            return new GoalTwoBlocks(blockPos);
        }
        if (enabled3) {
            return new GoalBlock(blockPos);
        }
        if (enabled5 && enabled) {
            return new GoalTwoBlocks(blockPos.down());
        }
        return new GoalBlock(blockPos.down());
    }

    private boolean canAcceptBlockPos(BlockPos blockPos, IPlayerContext playerContext, List list) {
        if (list.contains(blockPos)) {
            return true;
        }
        Block block = BlockStateInterface.resolveBlock((IPlayerContext)playerContext, (BlockPos)blockPos);
        if (((Boolean)BaritoneCore.getBaritoneSettings().internalMiningAirException.value).booleanValue() && block instanceof BlockAir) {
            return true;
        }
        return this.value.contains(block);
    }

    private boolean canAcceptBlockPos2(BlockPos blockPos) {
        return !(BlockStateInterface.resolveBlockState3((IPlayerContext)this.playerContext, (BlockPos)blockPos).getBlock() instanceof BlockAir);
    }

    private boolean canAcceptBlockPos3(BlockPos blockPos) {
        return blockPos.getX() == this.playerContext.playerFeet().getX() && blockPos.getZ() == this.playerContext.playerFeet().getZ();
    }

    public void handleIndex2(int count, Block ... blockArray) {
        List<Block> list = this.value = blockArray == null || blockArray.length == 0 ? null : Arrays.asList(blockArray);
        if (this.value != null && !((Boolean)BaritoneCore.getBaritoneSettings().allowBreak.value).booleanValue()) {
            this.updateString2("Unable to mine when allowBreak is false!");
            this.value = null;
        }
        this.count = count;
        this.present = new ArrayList<BlockPos>();
        this.entries = new ArrayList<BlockPos>();
        this.blockPos = null;
        this.goalRunAwayFrom = null;
        if (this.value != null) {
            this.handleList2(new ArrayList(), new CalculationContext((IBaritone)this.baritoneCore));
        }
    }

    private static final boolean canAcceptList2(List list, BlockPos blockPos) {
        return list != null && !list.contains(blockPos);
    }

    private void handleList2(List list, CalculationContext calcContext) {
        if (this.value == null) {
            return;
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().legitMine.value).booleanValue()) {
            return;
        }
        List list2 = MineProcess.resolveList2(calcContext, this.value, 64, list, this.entries);
        list2.addAll(MineProcess.transformList(this.value, this.playerContext.world()));
        if (list2.isEmpty()) {
            this.updateString2("No locations for " + this.value + " known, cancelling");
            this.updateState2();
            return;
        }
        this.present = list2;
    }

    private static final boolean canAcceptCalculationContext3(CalculationContext calcContext, List list, List list2, BlockPos blockPos) {
        return !calcContext.blockStateInterface.canAcceptIndex2(blockPos.getX(), blockPos.getZ()) || list != null && list.contains(calcContext.resolveBlock(blockPos.getX(), blockPos.getY(), blockPos.getZ())) || list2.contains(blockPos);
    }

    private boolean canAcceptBlockPos4(BlockPos blockPos) {
        return blockPos.getY() >= this.playerContext.playerFeet().getY();
    }

    private static final boolean canAcceptBlockPos5(BlockPos blockPos, BlockPos blockPos2) {
        return blockPos2.distanceSq((Vec3i)blockPos) <= 2.0;
    }

    public void resetState() {
        Block[] blockArray = null;
        this.handleIndex2(0, blockArray);
    }

    private GuiClientBlockUtil getGuiClientBlockUtil() {
        boolean value = (Boolean)BaritoneCore.getBaritoneSettings().legitMine.value;
        List<BlockPos> list = this.present;
        if (!list.isEmpty()) {
            List<BlockPos> list2 = MineProcess.resolveList(new CalculationContext((IBaritone)this.baritoneCore), new ArrayList<BlockPos>(list), this.value, 64, this.entries);
            GoalComposite goalCompositeHelper = new GoalComposite((IGoal[])list2.stream().map(pos7 -> this.resolveGoal2(list2, pos7)).toArray(MineProcess::resolveGoalArray));
            this.present = list2;
            return new GuiClientBlockUtil((IGoal)goalCompositeHelper, value ? PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH : PathingCommandType.REVALIDATE_GOAL_AND_PATH);
        }
        if (!value) {
            return null;
        }
        int value2 = (Integer)BaritoneCore.getBaritoneSettings().legitMineYLevel.value;
        if (this.blockPos == null) {
            this.blockPos = this.playerContext.playerFeet();
        }
        if (this.goalRunAwayFrom == null) {
            this.goalRunAwayFrom = new GoalRunAwayFrom(1.0, value2, new BlockPos[]{this.blockPos}){

                public boolean canAcceptIndex(int posX, int posY, int posZ) {
                    return false;
                }
            };
        }
        return new GuiClientBlockUtil((IGoal)this.goalRunAwayFrom, PathingCommandType.REVALIDATE_GOAL_AND_PATH);
    }

    private IGoal resolveGoal2(List list, BlockPos blockPos) {
        return this.resolveGoal(blockPos, list);
    }

    public static final List<BlockPos> resolveList2(CalculationContext calcContext, List<Block> list, int value, List<BlockPos> list2, List<BlockPos> list3) {
        List<BlockPos> list4;
        ArrayList<BlockPos> list6 = new ArrayList<BlockPos>();
        List<Block> list5 = new ArrayList<Block>();
        if (list != null) {
            for (Block block : list) {
                if (BitSetHelper.immutableSet.contains(block)) {
                    list6.addAll(calcContext.baritoneWorldData.getCacheBaritoneComponent022().resolveArrayList(BlockUtilHelper.resolveString((Block)block), ((Integer)BaritoneCore.getBaritoneSettings().maxCachedWorldScanCount.value).intValue(), calcContext.getBaritone().getBaritoneApiUtil().playerFeet().getX(), calcContext.getBaritone().getBaritoneApiUtil().playerFeet().getZ(), 2));
                    continue;
                }
                list5.add(block);
            }
        }
        if ((list4 = MineProcess.resolveList(calcContext, list6, list, value, list3)).isEmpty() || ((Boolean)BaritoneCore.getBaritoneSettings().extendCacheOnThreshold.value).booleanValue() && list4.size() < value) {
            list5 = list;
        }
        if (list5 != null && !list5.isEmpty()) {
            list4.addAll(BaritoneType.INSTANCE.resolveList2(calcContext.getBaritone().getBaritoneApiUtil(), list5, value, 10, 32));
        }
        list4.addAll(list2);
        return MineProcess.resolveList(calcContext, list4, list, value, list3);
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        GuiClientBlockUtil guiClientBlockUtil;
        if (this.count > 0) {
            Item item = this.value.get(0).getItemDropped(this.value.get(0).getDefaultState(), new Random(), 0);
            int value = 0;
            ItemStack[] itemStackArray = this.playerContext.player().inventory.mainInventory;
            int length = this.playerContext.player().inventory.mainInventory.length;
            int value2 = 0;
            while (value2 < length) {
                ItemStack itemStack = itemStackArray[value2];
                if (itemStack != null && itemStack.getItem().equals(item)) {
                    value += itemStack.stackSize;
                }
                ++value2;
            }
            if (value >= this.count) {
                this.updateState2();
                return null;
            }
        }
        if (enabled) {
            if (!this.present.isEmpty() && ((Boolean)BaritoneCore.getBaritoneSettings().blacklistClosestOnFailure.value).booleanValue()) {
                this.updateString2("Unable to find any path to " + this.value + ", blacklisting presumably unreachable closest instance...");
                this.present.stream().min(Comparator.comparingDouble(pos8 -> ((EntityPlayerSP)this.playerContext.player()).getDistanceSq(pos8))).ifPresent(this.entries::add);
                this.present.removeIf(this.entries::contains);
            } else {
                this.updateString2("Unable to find any path to " + this.value + ", canceling Mine");
                this.updateState2();
                return null;
            }
        }
        if (!((Boolean)BaritoneCore.getBaritoneSettings().allowBreak.value).booleanValue()) {
            this.updateString2("Unable to mine when allowBreak is false!");
            this.updateState2();
            return null;
        }
        int value3 = (Integer)BaritoneCore.getBaritoneSettings().mineGoalUpdateInterval.value;
        ArrayList<BlockPos> list = new ArrayList<BlockPos>(this.present);
        if (value3 != 0 && this.value2++ % value3 == 0) {
            CalculationContext calcContext = new CalculationContext((IBaritone)this.baritoneCore, true);
            BaritoneCore.getBaritoneThreadPoolExecutor().execute(() -> this.handleList(list, calcContext));
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().legitMine.value).booleanValue()) {
            this.updateState();
        }
        Optional<BlockPos> optional = list.stream().filter(this::canAcceptBlockPos3).filter(this::canAcceptBlockPos4).filter(this::canAcceptBlockPos2).min(Comparator.comparingDouble(pos9 -> ((EntityPlayerSP)this.playerContext.player()).getDistanceSq(pos9)));
        this.baritoneCore.getInputOverrideHandler2().updateState2();
        if (optional.isPresent() && this.playerContext.player().onGround) {
            Optional optional2;
            BlockPos blockPos = optional.get();
            IBlockState iBlockState = this.baritoneCore.blockStateInterface.resolveBlockState2(blockPos);
            if (!MovementHelper.canAcceptBlockStateInterface8(this.baritoneCore.blockStateInterface, blockPos.getX(), blockPos.getY(), blockPos.getZ(), iBlockState) && (optional2 = BaritoneRotationUtil.resolveOptional2((IPlayerContext)this.playerContext, (BlockPos)blockPos)).isPresent() && enabled2) {
                this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation((PlayerRotation)optional2.get(), true);
                MovementHelper.handlePlayerContext3(this.playerContext, this.playerContext.world().getBlockState(blockPos));
                if (this.playerContext.canAcceptBlockPos(blockPos) || this.playerContext.playerRotations().canAcceptPlayerRotation2((PlayerRotation)optional2.get())) {
                    this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_LEFT, true);
                }
                return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
            }
        }
        if ((guiClientBlockUtil = this.getGuiClientBlockUtil()) == null) {
            this.updateState2();
            return null;
        }
        return guiClientBlockUtil;
    }

    public static final class Inner2
    extends GoalTwoBlocks {
        public Inner2(BlockPos blockPos) {
            super(blockPos);
        }

        public double resolveDistance(int posX, int posY, int posZ) {
            int value = posX - this.offsetPx3;
            int value2 = posY - this.offsetPx2;
            int value3 = posZ - this.offsetPx;
            return GoalBlock.transformDistance((double)value, value2 < -1 ? value2 + 2 : (value2 == -1 ? 0 : value2), (double)value3);
        }

        public boolean canAcceptIndex(int posX, int posY, int posZ) {
            return posX == this.offsetPx3 && (posY == this.offsetPx2 || posY == this.offsetPx2 - 1 || posY == this.offsetPx2 - 2) && posZ == this.offsetPx;
        }
    }
}

