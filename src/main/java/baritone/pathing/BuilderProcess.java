package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.GoalBlock;
import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
import baritone.api.movement.BlockStateInterface;
import baritone.api.pathing.goals.GoalGetToBlock;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneRotationUtil;
import intent.zeroday.util.BlockUtil;
import intent.zeroday.util.BlockUtilHelper;
import baritone.api.movement.BaritoneInput;
import baritone.api.process.PathingCommandType;
import intent.zeroday.util.EnumFacingAxisApi;
import intent.zeroday.util.EnumFacingAxisHelper;
import baritone.api.pathing.goals.GoalComposite;
import intent.zeroday.util.GuiClientBlockEntry;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.utils.IBaritone;
import intent.zeroday.util.ItemStackUtil;
import intent.zeroday.util.MaterialsHelper;
import intent.zeroday.util.MovingObjectPositionUtil;
import baritone.api.utils.PlayerRotation;
import baritone.api.process.IBuilderProcess;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.CompressedStreamTools;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Tuple;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;

public final class BuilderProcess
extends BaritoneProcessBase
implements IBuilderProcess {
    private transient Vec3i vec3i;
    private transient EnumFacingAxisApi enumFacingAxisApi;
    private transient int value;
    private transient HashSet<BetterBlockPos> empty;
    private transient String nameText;
    private static int[] intValueArray;
    private transient boolean hasBaritoneItemStackUtil;
    private transient LongOpenHashSet longOpenHashSet;
    private transient EnumFacingAxisApi enumFacingAxisApi2;
    private transient int count2;

    static final BaritoneCore resolveBaritoneCore(BuilderProcess builderProcess) {
        return builderProcess.baritoneCore;
    }

    private boolean canAcceptBlockState(IBlockState iBlockState, IBlockState iBlockState2) {
        return iBlockState2 == null || iBlockState.equals(iBlockState2);
    }

    static final List resolveList(BuilderProcess builderProcess, int value) {
        return builderProcess.resolveList2(value);
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        IGoal goal;
        Inner3 inner3;
        this.count2 = this.baritoneCore.getInputOverrideHandler2().canAcceptBaritoneInput(BaritoneInput.CLICK_LEFT) ? 5 : --this.count2;
        this.baritoneCore.getInputOverrideHandler2().updateState2();
        if (this.hasBaritoneItemStackUtil) {
            return new GuiClientBlockUtil(null, PathingCommandType.CANCEL_AND_SET_GOAL);
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().buildInLayers.value).booleanValue()) {
            int value;
            int value2;
            if (this.enumFacingAxisApi2 == null) {
                this.enumFacingAxisApi2 = this.enumFacingAxisApi;
            }
            final EnumFacingAxisApi enumFacingAxisApi = this.enumFacingAxisApi2;
            if (((Boolean)BaritoneCore.getBaritoneSettings().layerOrder.value).booleanValue()) {
                value2 = enumFacingAxisApi.getIndex3() - 1;
                value = enumFacingAxisApi.getIndex3() - this.value;
            } else {
                value2 = this.value - 1;
                value = 0;
            }
            this.enumFacingAxisApi = new EnumFacingAxisApi(){

                public int getIndex() {
                    return enumFacingAxisApi.getIndex();
                }

                public IBlockState resolveBlockState(int posX, int posY, int posZ) {
                    return enumFacingAxisApi.resolveBlockState(posX, posY, posZ);
                }

                public int getIndex2() {
                    return enumFacingAxisApi.getIndex2();
                }

                public boolean canAcceptIndex2(int posX2, int posY2, int posZ2) {
                    return EnumFacingAxisApi.super.canAcceptIndex2(posX2, posY2, posZ2) && posY2 >= value && posY2 <= value2;
                }

                public int getIndex3() {
                    return enumFacingAxisApi.getIndex3();
                }
            };
        }
        if (!this.canAcceptBuilderProcessInner3(inner3 = new Inner3(this))) {
            if (((Boolean)BaritoneCore.getBaritoneSettings().buildInLayers.value).booleanValue() && this.value < this.enumFacingAxisApi2.getIndex3()) {
                this.updateString2("Starting layer " + this.value);
                ++this.value;
                return this.resolveGuiClientBlockUtil(enabled, enabled2);
            }
            Vec3i vec3i = (Vec3i)BaritoneCore.getBaritoneSettings().buildRepeat.value;
            if (vec3i.equals((Object)new Vec3i(0, 0, 0))) {
                this.updateString2("Done building");
                this.resetState();
                return null;
            }
            this.value = 0;
            this.vec3i = new BlockPos(this.vec3i).add(vec3i);
            this.updateString2("Repeating build in vector " + vec3i + ", new origin is " + this.vec3i);
            return this.resolveGuiClientBlockUtil(enabled, enabled2);
        }
        this.updateState();
        Optional optional = this.resolveOptional3(inner3);
        if (optional.isPresent() && enabled2 && this.playerContext.player().onGround) {
            PlayerRotation second = (PlayerRotation)((Tuple)optional.get()).getSecond();
            BetterBlockPos betterBlockPos = (BetterBlockPos)((Object)((Tuple)optional.get()).getFirst());
            this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation(second, true);
            MovementHelper.handlePlayerContext3(this.playerContext, inner3.resolveBlockState4(betterBlockPos));
            if (this.playerContext.player().isSneaking()) {
                this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.SNEAK, true);
            }
            if (this.playerContext.canAcceptBlockPos((BlockPos)betterBlockPos) || this.playerContext.playerRotations().canAcceptPlayerRotation2(second)) {
                this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_LEFT, true);
            }
            return new GuiClientBlockUtil(null, PathingCommandType.CANCEL_AND_SET_GOAL);
        }
        ArrayList<IBlockState> list2 = new ArrayList<IBlockState>();
        Optional optional2 = this.resolveOptional(inner3, list2);
        if (optional2.isPresent() && enabled2 && this.playerContext.player().onGround && this.count2 <= 0) {
            PlayerRotation rotation = Inner5.resolvePlayerRotation((Inner5)optional2.get());
            this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation(rotation, true);
            this.playerContext.player().inventory.currentItem = Inner5.resolveIndex((Inner5)optional2.get());
            this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.SNEAK, true);
            if (this.playerContext.canAcceptBlockPos(Inner5.resolveBlockPos((Inner5)optional2.get())) && this.playerContext.objectMouseOver().sideHit.equals((Object)Inner5.resolveEnumFacing((Inner5)optional2.get())) || this.playerContext.playerRotations().canAcceptPlayerRotation2(rotation)) {
                this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_RIGHT, true);
            }
            return new GuiClientBlockUtil(null, PathingCommandType.CANCEL_AND_SET_GOAL);
        }
        List list = this.resolveList2(36);
        if (((Boolean)BaritoneCore.getBaritoneSettings().allowInventory.value).booleanValue()) {
            ArrayList<Integer> list3 = new ArrayList<Integer>();
            ArrayList<IBlockState> list4 = new ArrayList<IBlockState>();
            block0: for (IBlockState iBlockState : list2) {
                int value3 = 0;
                while (value3 < 9) {
                    if (this.canAcceptBlockState((IBlockState)list.get(value3), iBlockState)) {
                        list3.add(value3);
                        continue block0;
                    }
                    ++value3;
                }
                list4.add(iBlockState);
            }
            int value4 = 9;
            block2: while (value4 < 36) {
                for (IBlockState iBlockState : list4) {
                    if (!this.canAcceptBlockState((IBlockState)list.get(value4), iBlockState)) continue;
                    this.baritoneCore.getBaritoneItemStackUtil().handleIndex2(value4, list3::contains);
                    break block2;
                }
                ++value4;
            }
        }
        if ((goal = this.resolveGoal2(inner3, list.subList(0, 9))) == null && (goal = this.resolveGoal2(inner3, list)) == null) {
            this.updateString2("Unable to do it. Pausing. resume to resume, cancel to cancel");
            this.hasBaritoneItemStackUtil = true;
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        return new GuiClientBlockEntry(goal, PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH, (CalculationContext)inner3);
    }

    private boolean canAcceptBuilderProcessInner3(Inner3 inner3) {
        if (this.empty == null) {
            this.empty = new HashSet();
            this.updateBuilderProcessInner3(inner3);
            if (this.empty.isEmpty()) {
                return false;
            }
        }
        this.updateBuilderProcessInner32(inner3);
        if (this.empty.isEmpty()) {
            this.updateBuilderProcessInner3(inner3);
        }
        return !this.empty.isEmpty();
    }

    private Optional resolveOptional(Inner3 inner3, List list) {
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        int value = -5;
        while (value <= 5) {
            int value2 = -5;
            while (value2 <= 1) {
                int value3 = -5;
                while (value3 <= 5) {
                    IBlockState iBlockState;
                    int value4 = betterBlockPos.blockX + value;
                    int value5 = betterBlockPos.blockY + value2;
                    int value6 = betterBlockPos.blockZ + value3;
                    IBlockState iBlockState2 = Inner3.resolveBlockState3(inner3, value4, value5, value6);
                    if (iBlockState2 != null && MovementHelper.canAcceptIndex(value4, value5, value6, iBlockState = inner3.blockStateInterface.resolveBlockState(value4, value5, value6), inner3.blockStateInterface) && !this.canAcceptBlockState(iBlockState, iBlockState2) && (value2 != 1 || inner3.blockStateInterface.resolveBlockState(value4, value5 + 1, value6).getBlock() != Blocks.air)) {
                        list.add(iBlockState2);
                        Optional optional = this.resolveOptional2(iBlockState2, value4, value5, value6, inner3.blockStateInterface);
                        if (optional.isPresent()) {
                            return optional;
                        }
                    }
                    ++value3;
                }
                ++value2;
            }
            ++value;
        }
        return Optional.empty();
    }

    private IGoal resolveGoal(BlockPos blockPos, Inner3 inner3) {
        if (this.playerContext.world().getBlockState(blockPos).getBlock() != Blocks.air) {
            return new Inner6(blockPos);
        }
        boolean condition = this.playerContext.world().getBlockState(blockPos.up()).getBlock() != Blocks.air;
        EnumFacing[] enumFacingArray = MovementBase.enumFacingArray;
        int length = MovementBase.enumFacingArray.length;
        int value = 0;
        while (value < length) {
            EnumFacing enumFacing = enumFacingArray[value];
            if (MovementHelper.canAcceptPlayerContext4(this.playerContext, blockPos.offset(enumFacing)) && BlockUtil.canAcceptBlock((Block)Inner3.resolveBlockState3(inner3, blockPos.getX(), blockPos.getY(), blockPos.getZ()).getBlock(), (BlockPos)blockPos, (boolean)false, (EnumFacing)enumFacing, null, (World)this.playerContext.world())) {
                return new Inner4(blockPos, condition);
            }
            ++value;
        }
        return new Inner6(blockPos);
    }

    public BuilderProcess(BaritoneCore baritone) {
        super(baritone);
    }

    private void handleList(List list, Inner3 inner3, BetterBlockPos betterBlockPos) {
        boolean enabled = list.add(this.resolveGoal3(betterBlockPos, inner3));
    }

    private List resolveList2(int value) {
        ArrayList<IBlockState> list = new ArrayList<IBlockState>();
        int value2 = 0;
        while (value2 < value) {
            ItemStack itemStack = Arrays.asList(this.playerContext.player().inventory.mainInventory).get(value2);
            if (ItemStackUtil.canAcceptItemStack((ItemStack)itemStack) || !(itemStack.getItem() instanceof ItemBlock)) {
                list.add(Blocks.air.getDefaultState());
            } else {
                list.add(((ItemBlock)itemStack.getItem()).getBlock().getStateFromMeta(itemStack.getItem().getMetadata(itemStack.getMetadata())));
            }
            ++value2;
        }
        return list;
    }

    private void updateState() {
        HashSet<BetterBlockPos> empty = new HashSet<BetterBlockPos>(this.empty);
        empty.removeIf(this::canAcceptBetterBlockPos);
        if (!empty.isEmpty()) {
            this.empty = empty;
        }
    }

    private IGoal resolveGoal2(Inner3 inner3, List<IBlockState> list) {
        ArrayList<BetterBlockPos> list2 = new ArrayList<BetterBlockPos>();
        ArrayList<BetterBlockPos> list3 = new ArrayList<BetterBlockPos>();
        ArrayList<BetterBlockPos> list4 = new ArrayList<BetterBlockPos>();
        this.empty.forEach(pos2 -> BuilderProcess.handleBuilderProcessInner3(inner3, list, list2, list4, list3, pos2));
        ArrayList<IGoal> list5 = new ArrayList<IGoal>();
        list3.forEach(pos3 -> this.handleList(list5, inner3, pos3));
        ArrayList<IGoal> list6 = new ArrayList<IGoal>();
        list2.forEach(pos4 -> this.handleList3(list2, list6, inner3, pos4));
        list4.forEach(pos5 -> BuilderProcess.handleList2(list6, pos5));
        if (!list6.isEmpty()) {
            return new Inner7((IGoal)new GoalComposite(list6.toArray(new IGoal[0])), (IGoal)new GoalComposite(list5.toArray(new IGoal[0])));
        }
        if (list5.isEmpty()) {
            return null;
        }
        return new GoalComposite(list5.toArray(new IGoal[0]));
    }

    private Optional resolveOptional2(IBlockState iBlockState, int posX, int posY, int posZ, BlockStateInterface blockStateInterface) {
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int length = enumFacingArray.length;
        int value = 0;
        while (value < length) {
            EnumFacing enumFacing = enumFacingArray[value];
            BetterBlockPos betterBlockPos = new BetterBlockPos(posX, posY, posZ).offsetFacing(enumFacing);
            IBlockState iBlockState2 = blockStateInterface.resolveBlockState2((BlockPos)betterBlockPos);
            if (!MovementHelper.canAcceptIndex(betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ, iBlockState2, blockStateInterface) && BlockUtil.canAcceptBlock((Block)iBlockState.getBlock(), (BlockPos)new BetterBlockPos(posX, posY, posZ), (boolean)false, (EnumFacing)enumFacing, null, (World)this.playerContext.world())) {
                AxisAlignedBB axisAlignedBB = BlockUtilHelper.resolveAxisAlignedBB((IBlockState)iBlockState2);
                Vec3[] vec3Array = BuilderProcess.resolveVec3Array(enumFacing);
                int length2 = vec3Array.length;
                int value2 = 0;
                while (value2 < length2) {
                    OptionalInt optionalInt;
                    Vec3 vec3 = vec3Array[value2];
                    double amountD = (double)betterBlockPos.blockX + axisAlignedBB.minX * vec3.xCoord + axisAlignedBB.maxX * (1.0 - vec3.xCoord);
                    double amountD2 = (double)betterBlockPos.blockY + axisAlignedBB.minY * vec3.yCoord + axisAlignedBB.maxY * (1.0 - vec3.yCoord);
                    double amountD3 = (double)betterBlockPos.blockZ + axisAlignedBB.minZ * vec3.zCoord + axisAlignedBB.maxZ * (1.0 - vec3.zCoord);
                    PlayerRotation rotation = BaritoneRotationUtil.resolvePlayerRotation3((Vec3)this.playerContext.playerHead(), (Vec3)new Vec3(amountD, amountD2, amountD3), (PlayerRotation)this.playerContext.playerRotations());
                    MovingObjectPosition movingObjectPosition = MovingObjectPositionUtil.resolveMovingObjectPosition((Entity)this.playerContext.player(), (PlayerRotation)rotation, (double)this.playerContext.playerController().getDistance());
                    if (movingObjectPosition != null && movingObjectPosition.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK && movingObjectPosition.getBlockPos().equals((Object)betterBlockPos) && movingObjectPosition.sideHit == enumFacing.getOpposite() && (optionalInt = this.resolveOptionalInt(iBlockState, movingObjectPosition, rotation)).isPresent()) {
                        return Optional.of(new Inner5(this, optionalInt.getAsInt(), betterBlockPos, enumFacing.getOpposite(), rotation));
                    }
                    ++value2;
                }
            }
            ++value;
        }
        return Optional.empty();
    }

    public void handleString(String nameText, EnumFacingAxisApi enumFacingAxisApi, Vec3i vec3i) {
        this.nameText = nameText;
        this.enumFacingAxisApi = enumFacingAxisApi;
        this.enumFacingAxisApi2 = null;
        this.vec3i = vec3i;
        this.hasBaritoneItemStackUtil = false;
        this.value = 0;
        this.longOpenHashSet = new LongOpenHashSet();
    }

    private static final Vec3[] resolveVec3Array(EnumFacing enumFacing) {
        switch (BuilderProcess.getIndexArray()[enumFacing.ordinal()]) {
            case 2: {
                return new Vec3[]{new Vec3(0.5, 1.0, 0.5), new Vec3(0.1, 1.0, 0.5), new Vec3(0.9, 1.0, 0.5), new Vec3(0.5, 1.0, 0.1), new Vec3(0.5, 1.0, 0.9)};
            }
            case 1: {
                return new Vec3[]{new Vec3(0.5, 0.0, 0.5), new Vec3(0.1, 0.0, 0.5), new Vec3(0.9, 0.0, 0.5), new Vec3(0.5, 0.0, 0.1), new Vec3(0.5, 0.0, 0.9)};
            }
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                double amountD = enumFacing.getFrontOffsetX() == 0 ? 0.5 : (double)(1 + enumFacing.getFrontOffsetX()) / 2.0;
                double amountD2 = enumFacing.getFrontOffsetZ() == 0 ? 0.5 : (double)(1 + enumFacing.getFrontOffsetZ()) / 2.0;
                return new Vec3[]{new Vec3(amountD, 0.25, amountD2), new Vec3(amountD, 0.75, amountD2)};
            }
        }
        throw new IllegalStateException();
    }

    public String getString() {
        return this.hasBaritoneItemStackUtil ? "Builder Paused" : "Building " + this.nameText;
    }

    private Optional resolveOptional3(Inner3 inner3) {
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        BetterBlockPos betterBlockPos2 = this.baritoneCore.getPathingBehavior().getBetterBlockPos();
        int value = -5;
        while (value <= 5) {
            int value2 = (Boolean)BaritoneCore.getBaritoneSettings().breakFromAbove.value != false ? -1 : 0;
            while (value2 <= 5) {
                int value3 = -5;
                while (value3 <= 5) {
                    IBlockState iBlockState;
                    IBlockState iBlockState2;
                    int value4 = betterBlockPos.blockX + value;
                    int value5 = betterBlockPos.blockY + value2;
                    int value6 = betterBlockPos.blockZ + value3;
                    if (!(value2 == -1 && value4 == betterBlockPos2.blockX && value6 == betterBlockPos2.blockZ || (iBlockState2 = Inner3.resolveBlockState3(inner3, value4, value5, value6)) == null || (iBlockState = inner3.blockStateInterface.resolveBlockState(value4, value5, value6)).getBlock() == Blocks.air || iBlockState.getBlock() instanceof BlockLiquid || this.canAcceptBlockState(iBlockState, iBlockState2))) {
                        BetterBlockPos betterBlockPos3 = new BetterBlockPos(value4, value5, value6);
                        Optional optional = BaritoneRotationUtil.resolveOptional((EntityPlayerSP)this.playerContext.player(), (BlockPos)betterBlockPos3, (double)this.playerContext.playerController().getDistance());
                        if (optional.isPresent()) {
                            return Optional.of(new Tuple((Object)betterBlockPos3, optional.get()));
                        }
                    }
                    ++value3;
                }
                ++value2;
            }
            ++value;
        }
        return Optional.empty();
    }

    static final int[] getIndexArray() {
        if (intValueArray != null) {
            return intValueArray;
        }
        int[] nArray = new int[EnumFacing.values().length];
        try {
            nArray[EnumFacing.DOWN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[EnumFacing.EAST.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[EnumFacing.NORTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[EnumFacing.SOUTH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[EnumFacing.UP.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[EnumFacing.WEST.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        intValueArray = nArray;
        return nArray;
    }

    public void resetState() {
        this.empty = null;
        this.nameText = null;
        this.enumFacingAxisApi = null;
        this.enumFacingAxisApi2 = null;
        this.value = 0;
        this.hasBaritoneItemStackUtil = false;
        this.longOpenHashSet = null;
    }

    private boolean canAcceptBetterBlockPos(BetterBlockPos betterBlockPos) {
        return betterBlockPos.distanceSq(this.playerContext.player().posX, this.playerContext.player().posY, this.playerContext.player().posZ) > 200.0;
    }

    private static final EnumFacingAxisApi resolveEnumFacingAxisApi(NBTTagCompound nBTTagCompound) {
        return new MaterialsHelper(nBTTagCompound);
    }

    public void resetState2() {
        this.hasBaritoneItemStackUtil = true;
    }

    public IBlockState resolveBlockState4(int posX, int posY, int posZ) {
        if (!this.isActive2()) {
            return null;
        }
        if (!this.enumFacingAxisApi.canAcceptIndex2(posX - this.vec3i.getX(), posY - this.vec3i.getY(), posZ - this.vec3i.getZ())) {
            return null;
        }
        IBlockState iBlockState = this.enumFacingAxisApi.resolveBlockState(posX - this.vec3i.getX(), posY - this.vec3i.getY(), posZ - this.vec3i.getZ());
        if (iBlockState.getBlock() == Blocks.air) {
            return null;
        }
        return iBlockState;
    }

    public void handleBlockPos(BlockPos blockPos, BlockPos blockPos2) {
        BlockPos blockPos3 = new BlockPos(Math.min(blockPos.getX(), blockPos2.getX()), Math.min(blockPos.getY(), blockPos2.getY()), Math.min(blockPos.getZ(), blockPos2.getZ()));
        int value = Math.abs(blockPos.getX() - blockPos2.getX()) + 1;
        int value2 = Math.abs(blockPos.getY() - blockPos2.getY()) + 1;
        int value3 = Math.abs(blockPos.getZ() - blockPos2.getZ()) + 1;
        this.handleString("clear area", (EnumFacingAxisApi)new EnumFacingAxisHelper(value, value2, value3), (Vec3i)blockPos3);
    }

    public boolean isActive2() {
        return this.enumFacingAxisApi != null;
    }

    static final boolean canAcceptBuilderProcess(BuilderProcess builderProcess, IBlockState iBlockState, IBlockState iBlockState2) {
        return builderProcess.canAcceptBlockState(iBlockState, iBlockState2);
    }

    private IGoal resolveGoal3(BlockPos blockPos, Inner3 inner3) {
        if (((Boolean)BaritoneCore.getBaritoneSettings().goalBreakFromAbove.value).booleanValue() && inner3.blockStateInterface.resolveBlockState2(blockPos.up()).getBlock() instanceof BlockAir && inner3.blockStateInterface.resolveBlockState2(blockPos.up(2)).getBlock() instanceof BlockAir) {
            return new Inner7((IGoal)new Inner8(blockPos), (IGoal)new GoalGetToBlock(blockPos.up()){

                public boolean canAcceptIndex(int posX, int posY, int posZ) {
                    if (posY > this.goalY || posX == this.goalZ && posY == this.goalY && posZ == this.goalX) {
                        return false;
                    }
                    return super.canAcceptIndex(posX, posY, posZ);
                }
            });
        }
        return new Inner8(blockPos);
    }

    public void resetState3() {
        this.hasBaritoneItemStackUtil = false;
    }

    private static final void handleList2(List list, BetterBlockPos betterBlockPos) {
        boolean enabled = list.add(new GoalBlock(betterBlockPos.upPos()));
    }

    static final Vec3i resolveVec3i(BuilderProcess builderProcess) {
        return builderProcess.vec3i;
    }

    private OptionalInt resolveOptionalInt(IBlockState iBlockState, MovingObjectPosition movingObjectPosition, PlayerRotation rotation) {
        int value = 0;
        while (value < 9) {
            ItemStack itemStack = Arrays.asList(this.playerContext.player().inventory.mainInventory).get(value);
            if (!ItemStackUtil.canAcceptItemStack((ItemStack)itemStack) && itemStack.getItem() instanceof ItemBlock) {
                float yaw = this.playerContext.player().rotationYaw;
                float horseJumpPower = this.playerContext.player().horseJumpPower;
                this.playerContext.player().rotationYaw = rotation.getYaw();
                this.playerContext.player().horseJumpPower = rotation.getPitch();
                IBlockState iBlockState2 = ((ItemBlock)itemStack.getItem()).getBlock().getStateFromMeta(itemStack.getItem().getMetadata(itemStack.getMetadata()));
                this.playerContext.player().rotationYaw = yaw;
                this.playerContext.player().horseJumpPower = horseJumpPower;
                if (this.canAcceptBlockState(iBlockState2, iBlockState)) {
                    return OptionalInt.of(value);
                }
            }
            ++value;
        }
        return OptionalInt.empty();
    }

    static final EnumFacingAxisApi resolveEnumFacingAxisApi2(BuilderProcess builderProcess) {
        return builderProcess.enumFacingAxisApi;
    }

    private void updateBuilderProcessInner3(Inner3 inner3) {
        this.empty = new HashSet();
        int value = 0;
        while (value < this.enumFacingAxisApi.getIndex3()) {
            int value2 = 0;
            while (value2 < this.enumFacingAxisApi.getIndex()) {
                int value3 = 0;
                while (value3 < this.enumFacingAxisApi.getIndex2()) {
                    if (this.enumFacingAxisApi.canAcceptIndex2(value3, value, value2)) {
                        int value4 = value3 + this.vec3i.getX();
                        int value5 = value + this.vec3i.getY();
                        int value6 = value2 + this.vec3i.getZ();
                        if (inner3.blockStateInterface.canAcceptIndex2(value4, value6)) {
                            if (this.canAcceptBlockState(inner3.blockStateInterface.resolveBlockState(value4, value5, value6), this.enumFacingAxisApi.resolveBlockState(value3, value, value2))) {
                                this.longOpenHashSet.add(BetterBlockPos.longHash(value4, value5, value6));
                            } else {
                                this.empty.add(new BetterBlockPos(value4, value5, value6));
                                this.longOpenHashSet.remove(BetterBlockPos.longHash(value4, value5, value6));
                            }
                        } else if (!this.longOpenHashSet.contains(BetterBlockPos.longHash(value4, value5, value6))) {
                            this.empty.add(new BetterBlockPos(value4, value5, value6));
                        }
                    }
                    ++value3;
                }
                ++value2;
            }
            ++value;
        }
    }

    public boolean canAcceptString(String str, File file, Vec3i vec3i) {
        NBTTagCompound nBTTagCompound;
        try (FileInputStream fileInputStream = new FileInputStream(file)) {
            nBTTagCompound = CompressedStreamTools.readCompressed((InputStream)fileInputStream);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return false;
        }
        if (nBTTagCompound == null) {
            return false;
        }
        this.handleString(str, BuilderProcess.resolveEnumFacingAxisApi(nBTTagCompound), vec3i);
        return true;
    }

    private void updateBuilderProcessInner32(Inner3 inner3) {
        BetterBlockPos betterBlockPos = this.playerContext.playerFeet();
        int value = -5;
        while (value <= 5) {
            int value2 = -5;
            while (value2 <= 5) {
                int value3 = -5;
                while (value3 <= 5) {
                    int value4 = betterBlockPos.blockX + value;
                    int value5 = betterBlockPos.blockY + value2;
                    int value6 = betterBlockPos.blockZ + value3;
                    IBlockState iBlockState = Inner3.resolveBlockState3(inner3, value4, value5, value6);
                    if (iBlockState != null) {
                        BetterBlockPos betterBlockPos2 = new BetterBlockPos(value4, value5, value6);
                        if (this.canAcceptBlockState(inner3.blockStateInterface.resolveBlockState(value4, value5, value6), iBlockState)) {
                            this.empty.remove((Object)betterBlockPos2);
                            this.longOpenHashSet.add(BetterBlockPos.longHash2(betterBlockPos2));
                        } else {
                            this.empty.add(betterBlockPos2);
                            this.longOpenHashSet.remove(BetterBlockPos.longHash2(betterBlockPos2));
                        }
                    }
                    ++value3;
                }
                ++value2;
            }
            ++value;
        }
    }

    private static final void handleBuilderProcessInner3(Inner3 inner3, List list, List list2, List list3, List list4, BetterBlockPos betterBlockPos) {
        IBlockState iBlockState = inner3.blockStateInterface.resolveBlockState2((BlockPos)betterBlockPos);
        if (iBlockState.getBlock() instanceof BlockAir) {
            if (list.contains(Inner3.resolveBlockState3(inner3, betterBlockPos.blockX, betterBlockPos.blockY, betterBlockPos.blockZ))) {
                list2.add(betterBlockPos);
            }
        } else if (iBlockState.getBlock() instanceof BlockLiquid) {
            if (!MovementHelper.canAcceptBlockState4(iBlockState)) {
                list3.add(betterBlockPos);
            }
        } else {
            list4.add(betterBlockPos);
        }
    }

    private void handleList3(List list, List list2, Inner3 inner3, BetterBlockPos betterBlockPos) {
        if (!list.contains((Object)betterBlockPos.downPos()) && !list.contains((Object)betterBlockPos.downBy(2))) {
            list2.add(this.resolveGoal((BlockPos)betterBlockPos, inner3));
        }
    }

    public static final class Inner3
    extends CalculationContext {
        private transient int posY;
        transient BuilderProcess builderProcess;
        private transient EnumFacingAxisApi enumFacingAxisApi;
        private transient List<IBlockState> entries;
        private transient int posZ;
        private transient int posX;

        private IBlockState resolveBlockState2(int posX, int posY, int posZ) {
            if (this.enumFacingAxisApi.canAcceptIndex2(posX - this.posX, posY - this.posY, posZ - this.posZ)) {
                return this.enumFacingAxisApi.resolveBlockState(posX - this.posX, posY - this.posY, posZ - this.posZ);
            }
            return null;
        }

        public double resolveDistance2(int posX, int posY, int posZ) {
            if (!this.hasValue6 || this.canAcceptIndex3(posX, posY, posZ)) {
                return 1000000.0;
            }
            IBlockState iBlockState = this.resolveBlockState2(posX, posY, posZ);
            if (iBlockState == null) {
                return 1.0;
            }
            if (iBlockState.getBlock() == Blocks.air) {
                return 1.0;
            }
            if (BuilderProcess.canAcceptBuilderProcess(this.builderProcess, this.blockStateInterface.resolveBlockState(posX, posY, posZ), iBlockState)) {
                return 3.0;
            }
            return 1.0;
        }

        public double resolveDistance3(int posX, int posY, int posZ) {
            boolean enabled = this.canAcceptIndex3(posX, posY, posZ);
            if (enabled || !this.pathFavoring.canAcceptIndex2(posX, posZ)) {
                return 1000000.0;
            }
            IBlockState iBlockState = this.resolveBlockState2(posX, posY, posZ);
            IBlockState iBlockState2 = iBlockState;
            if (iBlockState2 != null) {
                if (iBlockState.getBlock() == Blocks.air) {
                    return this.value2 * 2.0;
                }
                boolean enabled2 = this.entries.contains(iBlockState);
                if (enabled2) {
                    return 0.0;
                }
                if (!this.hasBaritoneItemStackUtil) {
                    return 1000000.0;
                }
                return this.value2 * 3.0;
            }
            if (this.hasBaritoneItemStackUtil) {
                return this.value2;
            }
            return 1000000.0;
        }

        public Inner3(BuilderProcess builderProcess) {
            super((IBaritone)BuilderProcess.resolveBaritoneCore(builderProcess), true);
            this.builderProcess = builderProcess;
            this.entries = BuilderProcess.resolveList(builderProcess, 9);
            this.enumFacingAxisApi = BuilderProcess.resolveEnumFacingAxisApi2(builderProcess);
            this.posX = BuilderProcess.resolveVec3i(builderProcess).getX();
            this.posY = BuilderProcess.resolveVec3i(builderProcess).getY();
            this.posZ = BuilderProcess.resolveVec3i(builderProcess).getZ();
            this.value4 += 10.0;
            this.value5 = 1.0;
        }

        static final IBlockState resolveBlockState3(Inner3 inner3, int posX, int posY, int posZ) {
            return inner3.resolveBlockState2(posX, posY, posZ);
        }
    }

    public static final class Inner4
    extends GoalGetToBlock {
        private transient boolean active;

        public Inner4(BlockPos blockPos, boolean active) {
            super(blockPos);
            this.active = active;
        }

        public double resolveDistance(int posX, int posY, int posZ) {
            return (double)(this.goalY * 100) + super.resolveDistance(posX, posY, posZ);
        }

        public boolean canAcceptIndex(int posX, int posY, int posZ) {
            int value = posX;
            if (value == this.goalZ && posY == this.goalY && posZ == this.goalX) {
                return false;
            }
            boolean active = this.active;
            if (!active && posY == this.goalY - 1) {
                return false;
            }
            int value2 = posY;
            if (value2 < this.goalY - 1) {
                return false;
            }
            return super.canAcceptIndex(posX, posY, posZ);
        }
    }

    public static final class Inner5 {
        transient BuilderProcess builderProcess2;
        private transient PlayerRotation playerRotation;
        private transient int count;
        private transient EnumFacing enumFacing;
        private transient BlockPos blockPos;

        public Inner5(BuilderProcess builderProcess2, int count, BlockPos blockPos, EnumFacing enumFacing, PlayerRotation playerRotation) {
            this.builderProcess2 = builderProcess2;
            this.count = count;
            this.blockPos = blockPos;
            this.enumFacing = enumFacing;
            this.playerRotation = playerRotation;
        }

        static final BlockPos resolveBlockPos(Inner5 inner5) {
            return inner5.blockPos;
        }

        static final int resolveIndex(Inner5 inner5) {
            return inner5.count;
        }

        static final EnumFacing resolveEnumFacing(Inner5 inner5) {
            return inner5.enumFacing;
        }

        static final PlayerRotation resolvePlayerRotation(Inner5 inner5) {
            return inner5.playerRotation;
        }
    }

    public static final class Inner6
    extends GoalBlock {
        @Override
        public double resolveDistance(int posX, int posY, int posZ) {
            return (double)(this.goalZ * 100) + super.resolveDistance(posX, posY, posZ);
        }

        public Inner6(BlockPos blockPos) {
            super(blockPos.up());
        }
    }

    public static final class Inner7
    implements IGoal {
        private transient IGoal goal;
        private transient IGoal goal2;

        public Inner7(IGoal goal, IGoal goal2) {
            this.goal = goal;
            this.goal2 = goal2;
        }

        public boolean canAcceptIndex(int posX, int posY, int posZ) {
            return this.goal.canAcceptIndex(posX, posY, posZ) || this.goal2.canAcceptIndex(posX, posY, posZ);
        }

        public double resolveDistance(int posX, int posY, int posZ) {
            return this.goal.resolveDistance(posX, posY, posZ);
        }

        public String toString() {
            return "JankyComposite Primary: " + this.goal + " Fallback: " + this.goal2;
        }
    }

    public static final class Inner8
    extends GoalGetToBlock {
        public boolean canAcceptIndex(int posX, int posY, int posZ) {
            if (posY > this.goalY) {
                return false;
            }
            return super.canAcceptIndex(posX, posY, posZ);
        }

        public Inner8(BlockPos blockPos) {
            super(blockPos);
        }
    }
}

