package baritone.pathing;

import baritone.pathing.GoalBlock;
import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.BaritoneCore;
import baritone.pathing.BuilderProcess;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.BaritoneRotationUtil;
import baritone.api.utils.BaritoneType;
import baritone.api.movement.BaritoneInput;
import baritone.api.process.PathingCommandType;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.process.IFarmProcess;
import intent.zeroday.util.ItemStackUtil;
import intent.zeroday.util.MovingObjectPositionUtil;
import baritone.api.utils.PlayerRotation;
import intent.zeroday.util.TimerUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockNetherWart;
import net.minecraft.block.BlockReed;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public final class FarmProcess
extends BaritoneProcessBase
implements IFarmProcess {
    public transient boolean hasTimerUtil;
    private transient List<BlockPos> entries;
    public transient BlockPos blockPos;
    private static String c = "Farming";
    public transient TimerUtil timerUtil = new TimerUtil();
    private static List<Item> carrot = Arrays.asList(Items.melon_seeds, Items.wheat_seeds, Items.pumpkin_seeds, Items.potato, Items.carrot);
    private transient boolean active;
    private static List<Item> itemFromBlock = Arrays.asList(Items.melon_seeds, Items.melon, Item.getItemFromBlock((Block)Blocks.melon_block), Items.wheat_seeds, Items.wheat, Items.pumpkin_seeds, Item.getItemFromBlock((Block)Blocks.pumpkin), Items.potato, Items.carrot, Items.nether_wart, Items.reeds, Item.getItemFromBlock((Block)Blocks.cactus));
    public transient BlockPos blockPos2;
    private transient int value;

    private boolean canAcceptWorld2(World world, BlockPos blockPos, IBlockState iBlockState) {
        Inner1[] inner1Array = Inner1.values();
        int length = inner1Array.length;
        int value = 0;
        while (value < length) {
            Inner1 inner1 = inner1Array[value];
            if (inner1.blockRef == iBlockState.getBlock()) {
                return inner1.canAcceptWorld(world, blockPos, iBlockState);
            }
            ++value;
        }
        return false;
    }

    public FarmProcess(BaritoneCore baritone) {
        super(baritone);
    }

    private boolean canAcceptItemStack(ItemStack itemStack) {
        return !ItemStackUtil.canAcceptItemStack((ItemStack)itemStack) && itemStack.getItem().equals(Items.nether_wart);
    }

    public String getString() {
        return c;
    }

    private boolean canAcceptItemStack2(ItemStack itemStack) {
        return carrot.contains(itemStack.getItem());
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        if (this.hasTimerUtil && this.timerUtil.hasTimeElapsed(2000L, true)) {
            this.hasTimerUtil = false;
        } else if (this.hasTimerUtil && !this.timerUtil.hasTimeElapsed(2000L, true)) {
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        ArrayList<Block> list = new ArrayList<Block>();
        Inner1[] inner1Array = Inner1.values();
        int length = inner1Array.length;
        int value = 0;
        while (value < length) {
            Inner1 inner1 = inner1Array[value];
            list.add(inner1.blockRef);
            ++value;
        }
        list.add(Blocks.farmland);
        if (((Boolean)BaritoneCore.getBaritoneSettings().replantNetherWart.value).booleanValue()) {
            list.add(Blocks.soul_sand);
        }
        if ((Integer)BaritoneCore.getBaritoneSettings().mineGoalUpdateInterval.value != 0 && this.value++ % (Integer)BaritoneCore.getBaritoneSettings().mineGoalUpdateInterval.value == 0) {
            BaritoneCore.getBaritoneThreadPoolExecutor().execute(() -> this.updateArrayList(list));
        }
        ArrayList<BlockPos> list2 = new ArrayList<BlockPos>();
        ArrayList<BlockPos> list3 = new ArrayList<BlockPos>();
        ArrayList<BlockPos> list4 = new ArrayList<BlockPos>();
        ArrayList<BlockPos> list5 = new ArrayList<BlockPos>();
        int value2 = 0;
        int value3 = 0;
        int value4 = 0;
        int value5 = 0;
        int value6 = 0;
        int value7 = 0;
        if (this.blockPos != null && this.blockPos2 != null) {
            value2 = Math.min(this.blockPos.getX(), this.blockPos2.getX());
            value3 = Math.min(this.blockPos.getY(), this.blockPos2.getY());
            value4 = Math.min(this.blockPos.getZ(), this.blockPos2.getZ());
            value5 = Math.max(this.blockPos.getX(), this.blockPos2.getX());
            value6 = Math.max(this.blockPos.getY(), this.blockPos2.getY());
            value7 = Math.max(this.blockPos.getZ(), this.blockPos2.getZ());
        }
        if (this.entries != null) {
            for (BlockPos blockPos : this.entries) {
                IGrowable iGrowable;
                if (this.blockPos != null && this.blockPos2 != null && (blockPos.getX() < value2 || blockPos.getX() > value5 || blockPos.getY() < value3 || blockPos.getY() > value6 || blockPos.getZ() < value4 || blockPos.getZ() > value7)) continue;
                IBlockState iBlockState = this.playerContext.world().getBlockState(blockPos);
                boolean matchesType = this.playerContext.world().getBlockState(blockPos.up()).getBlock() instanceof BlockAir;
                if (iBlockState.getBlock() == Blocks.farmland) {
                    if (!matchesType) continue;
                    list3.add(blockPos);
                    continue;
                }
                if (iBlockState.getBlock() == Blocks.soul_sand) {
                    if (!matchesType) continue;
                    list5.add(blockPos);
                    continue;
                }
                if (this.canAcceptWorld2(this.playerContext.world(), blockPos, iBlockState)) {
                    list2.add(blockPos);
                    continue;
                }
                if (!(iBlockState.getBlock() instanceof IGrowable) || !(iGrowable = (IGrowable)iBlockState.getBlock()).canGrow(this.playerContext.world(), blockPos, iBlockState, true) || !iGrowable.canUseBonemeal(this.playerContext.world(), this.playerContext.world().rand, blockPos, iBlockState)) continue;
                list4.add(blockPos);
            }
        }
        this.baritoneCore.getInputOverrideHandler2().updateState2();
        for (BlockPos blockPos : list2) {
            Optional optional = BaritoneRotationUtil.resolveOptional2((IPlayerContext)this.playerContext, (BlockPos)blockPos);
            if (!optional.isPresent() || !enabled2) continue;
            this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation((PlayerRotation)optional.get(), true);
            MovementHelper.handlePlayerContext3(this.playerContext, this.playerContext.world().getBlockState(blockPos));
            if (this.playerContext.canAcceptBlockPos(blockPos)) {
                this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_LEFT, true);
            }
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        ArrayList<BlockPos> list6 = new ArrayList<BlockPos>(list3);
        list6.addAll(list5);
        for (BlockPos blockPos : list6) {
            boolean enabled3 = list5.contains(blockPos);
            Optional optional = BaritoneRotationUtil.resolveOptional3((Entity)this.playerContext.player(), (BlockPos)blockPos, (Vec3)new Vec3((double)blockPos.getX() + 0.5, (double)(blockPos.getY() + 1), (double)blockPos.getZ() + 0.5), (double)this.playerContext.playerController().getDistance());
            if (!optional.isPresent() || !enabled2 || !this.baritoneCore.getBaritoneItemStackUtil().canAcceptFlag2(true, enabled3 ? this::canAcceptItemStack : this::canAcceptItemStack2)) continue;
            MovingObjectPosition movingObjectPosition = MovingObjectPositionUtil.resolveMovingObjectPosition((Entity)this.playerContext.player(), (PlayerRotation)((PlayerRotation)optional.get()), (double)this.playerContext.playerController().getDistance());
            if (movingObjectPosition.typeOfHit != MovingObjectPosition.MovingObjectType.BLOCK || movingObjectPosition.sideHit != EnumFacing.UP) continue;
            this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation((PlayerRotation)optional.get(), true);
            if (this.playerContext.canAcceptBlockPos(blockPos)) {
                this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_RIGHT, true);
            }
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        for (BlockPos blockPos : list4) {
            Optional optional = BaritoneRotationUtil.resolveOptional2((IPlayerContext)this.playerContext, (BlockPos)blockPos);
            if (!optional.isPresent() || !enabled2 || !this.baritoneCore.getBaritoneItemStackUtil().canAcceptFlag2(true, this::canAcceptItemStack3)) continue;
            this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation((PlayerRotation)optional.get(), true);
            if (this.playerContext.canAcceptBlockPos(blockPos)) {
                this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_RIGHT, true);
            }
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        if (enabled) {
            this.hasTimerUtil = true;
        }
        ArrayList<Object> list7 = new ArrayList<Object>();
        for (BlockPos blockPos : list2) {
            list7.add((Object)new BuilderProcess.Inner8(blockPos));
        }
        if (this.baritoneCore.getBaritoneItemStackUtil().canAcceptFlag2(false, this::canAcceptItemStack2)) {
            for (BlockPos blockPos : list3) {
                list7.add(new GoalBlock(blockPos.up()));
            }
        }
        if (this.baritoneCore.getBaritoneItemStackUtil().canAcceptFlag2(false, this::canAcceptItemStack)) {
            for (BlockPos blockPos : list5) {
                list7.add(new GoalBlock(blockPos.up()));
            }
        }
        if (this.baritoneCore.getBaritoneItemStackUtil().canAcceptFlag2(false, this::canAcceptItemStack3)) {
            for (BlockPos blockPos : list4) {
                list7.add(new GoalBlock(blockPos));
            }
        }
        for (Object e : this.playerContext.world().loadedEntityList) {
            EntityItem entityItem;
            Entity entity;
            if (!(e instanceof Entity) || !((entity = (Entity)e) instanceof EntityItem) || !entity.onGround || !itemFromBlock.contains((entityItem = (EntityItem)entity).getEntityItem().getItem())) continue;
            list7.add(new GoalBlock(new BlockPos(entity.posX, entity.posY + 0.1, entity.posZ)));
        }
        return new GuiClientBlockUtil((IGoal)new GoalComposite(list7.toArray(new IGoal[0])), PathingCommandType.SET_GOAL_AND_PATH);
    }

    public void handleBlockPos(BlockPos blockPos, BlockPos blockPos2) {
        this.blockPos = blockPos;
        this.blockPos2 = blockPos2;
        this.active = true;
        this.entries = null;
    }

    public void resetState() {
        this.active = false;
    }

    private void updateArrayList(ArrayList list2) {
        List list = this.entries = BaritoneType.INSTANCE.resolveList2(this.playerContext, (List)list2, 256, 10, 10);
    }

    public boolean isActive2() {
        return this.active;
    }

    private boolean canAcceptItemStack3(ItemStack itemStack) {
        return !ItemStackUtil.canAcceptItemStack((ItemStack)itemStack) && itemStack.getItem() instanceof ItemDye && EnumDyeColor.byDyeDamage((int)itemStack.getMetadata()) == EnumDyeColor.WHITE;
    }

    public static enum Inner1 {
        WHEAT((BlockCrops)Blocks.wheat),
        CARROTS((BlockCrops)Blocks.carrots),
        POTATOES((BlockCrops)Blocks.potatoes),
        PUMPKIN(Blocks.pumpkin, Inner1::canAcceptBlockState),
        MELON(Blocks.melon_block, Inner1::canAcceptBlockState2),
        NETHERWART(Blocks.nether_wart, Inner1::canAcceptBlockState3),
        SUGARCANE((Block)Blocks.reeds, null){

            @Override
            public boolean canAcceptWorld(World world, BlockPos blockPos, IBlockState iBlockState) {
                return world.getBlockState(blockPos.down()).getBlock() instanceof BlockReed;
            }
        }
        ,
        CACTUS((Block)Blocks.cactus, null){

            @Override
            public boolean canAcceptWorld(World world, BlockPos blockPos, IBlockState iBlockState) {
                return world.getBlockState(blockPos.down()).getBlock() instanceof BlockCactus;
            }
        };

        public transient Predicate<IBlockState> predicate;
        public transient Block blockRef;

        private static final boolean canAcceptBlockState(IBlockState iBlockState) {
            return true;
        }

        private Inner1(BlockCrops blockCrops) {
            this((Block)blockCrops, (IBlockState state2) -> (Integer)state2.getValue(BlockCrops.AGE) >= BlockCrops.AGE.getAllowedValues().size() - 1);
        }

        private static final boolean canAcceptBlockState2(IBlockState iBlockState) {
            return true;
        }

        Inner1(Block block, Predicate predicate, Inner1 inner1) {
            this(block, predicate);
        }

        private Inner1(Block block, Predicate<IBlockState> predicate) {
            this.blockRef = block;
            this.predicate = predicate;
        }

        public boolean canAcceptWorld(World world, BlockPos blockPos, IBlockState iBlockState) {
            return this.predicate.test(iBlockState);
        }

        private static final boolean canAcceptBlockState3(IBlockState iBlockState) {
            return (Integer)iBlockState.getValue((IProperty)BlockNetherWart.AGE) >= 3;
        }
    }
}

