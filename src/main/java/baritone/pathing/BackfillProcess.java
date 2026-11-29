package baritone.pathing;

import baritone.pathing.MovementHelper;
import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.PathExecutor;
import baritone.pathing.BaritoneCore;
import baritone.pathing.MovementBase;
import intent.zeroday.util.BlockUtil;
import baritone.api.movement.MovementState;
import baritone.api.movement.BaritoneInput;
import baritone.api.process.PathingCommandType;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.utils.PlayerRotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.chunk.EmptyChunk;

public final class BackfillProcess
extends BaritoneProcessBase {
    public transient HashMap<BlockPos, IBlockState> lookupMap = new HashMap();
    private static int[] intValueArray;

    private boolean canAcceptBlockPos(BlockPos blockPos) {
        return !this.canAcceptBlockPos4(blockPos);
    }

    public List<BlockPos> getList() {
        return this.lookupMap.keySet().stream().filter(this::canAcceptBlockPos3).filter(this::canAcceptBlockPos2).filter(this::canAcceptBlockPos).sorted(Comparator.<BlockPos>comparingDouble(pos -> ((EntityPlayerSP)this.playerContext.player()).getDistanceSq(pos)).reversed()).collect(Collectors.toList());
    }

    public double getDistance() {
        return 5.0;
    }

    public BackfillProcess(BaritoneCore baritone) {
        super(baritone);
    }

    public String getString() {
        return "Backfill";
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

    public void resetState() {
        if (this.lookupMap != null && !this.lookupMap.isEmpty()) {
            this.lookupMap.clear();
        }
    }

    @Override
    public boolean isActive() {
        return true;
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        if (!enabled2) {
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        this.baritoneCore.getInputOverrideHandler2().updateState2();
        for (BlockPos blockPos : this.getList()) {
            MovementState movementState = new MovementState();
            switch (BackfillProcess.getIndexArray()[MovementHelper.resolveMovementHelperInner1(movementState, this.baritoneCore, blockPos, false).ordinal()]) {
                case 3: {
                    break;
                }
                case 1: {
                    this.baritoneCore.getInputOverrideHandler2().handleBaritoneInput(BaritoneInput.CLICK_RIGHT, true);
                    return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
                }
                case 2: {
                    this.baritoneCore.getBaritonePitchHelperHelper().handlePlayerRotation((PlayerRotation)movementState.getMovementTarget().getOptional().get(), true);
                    return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
                }
                default: {
                    throw new IllegalStateException();
                }
            }
        }
        return new GuiClientBlockUtil(null, PathingCommandType.DEFER);
    }

    private void updateState() {
        if (!this.playerContext.getOptional().isPresent()) {
            return;
        }
        this.lookupMap.put((BlockPos)this.playerContext.getOptional().get(), this.playerContext.world().getBlockState((BlockPos)this.playerContext.getOptional().get()));
    }

    public boolean isActive2() {
        if (this.playerContext.player() == null || this.playerContext.world() == null) {
            return false;
        }
        if (!((Boolean)BaritoneCore.getBaritoneSettings().backfill.value).booleanValue()) {
            return false;
        }
        if (((Boolean)BaritoneCore.getBaritoneSettings().allowParkour.value).booleanValue()) {
            this.updateString2("Backfill cannot be used with allowParkour true");
            BaritoneCore.getBaritoneSettings().backfill.value = false;
            return false;
        }
        this.updateState();
        for (BlockPos blockPos : new ArrayList<BlockPos>(this.lookupMap.keySet())) {
            if (!(this.playerContext.world().getChunkFromBlockCoords(blockPos) instanceof EmptyChunk)) continue;
            this.lookupMap.remove(blockPos);
        }
        this.baritoneCore.getInputOverrideHandler2().updateState2();
        return !this.getList().isEmpty();
    }

    private boolean canAcceptBlockPos2(BlockPos blockPos) {
        return BlockUtil.canAcceptBlock((Block)Blocks.dirt, (BlockPos)blockPos, (boolean)false, (EnumFacing)EnumFacing.UP, null, (World)this.playerContext.world());
    }

    private boolean canAcceptBlockPos3(BlockPos blockPos) {
        return this.playerContext.world().getBlockState(blockPos).getBlock() == Blocks.air;
    }

    private boolean canAcceptBlockPos4(BlockPos blockPos) {
        PathExecutor pathExecutor = this.baritoneCore.getPathingBehavior().getPathExecutor();
        if (pathExecutor != null && !pathExecutor.isActive4() && !pathExecutor.isActive2()) {
            MovementBase list = (MovementBase)pathExecutor.getBaritoneApi().getList().get(pathExecutor.getBaritoneApi2());
            return Arrays.asList(list.getBetterBlockPosArray()).contains(blockPos);
        }
        return false;
    }
}

