package baritone.pathing;

import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.CachedWorld;
import baritone.pathing.BaritoneCore;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.PathingCommandType;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalYLevelHelper;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import intent.zeroday.util.IBlockStateEntry;
import baritone.api.process.IExploreProcess;
import intent.zeroday.auth.model.XYDataModel;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ChunkCoordIntPair;

public final class ExploreProcess
extends BaritoneProcessBase
implements IExploreProcess {
    private transient BlockPos blockPos;
    private transient int empty;
    private static int[] intValueArray;
    private transient Inner6 inner6;

    public ExploreProcess(BaritoneCore baritone) {
        super(baritone);
    }

    static final int[] getIndexArray() {
        if (intValueArray != null) {
            return intValueArray;
        }
        int[] nArray = new int[Inner5.values().length];
        try {
            nArray[Inner5.EXPLORED.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[Inner5.NOT_EXPLORED.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[Inner5.UNKNOWN.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        intValueArray = nArray;
        return nArray;
    }

    public void handleIndex2(int value, int value2) {
        this.blockPos = new BlockPos(value, 0, value2);
        this.empty = 0;
    }

    private static final IGoal resolveGoal(int value, int value2) {
        if ((Integer)BaritoneCore.getBaritoneSettings().exploreMaintainY.value == -1) {
            return new GoalXZ(value, value2);
        }
        return new GoalXZ(value, value2){

            public double resolveDistance(int posX, int posY, int posZ) {
                return super.resolveDistance(posX, posY, posZ) + GoalYLevelHelper.resolveDistance2((int)((Integer)BaritoneCore.getBaritoneSettings().exploreMaintainY.value), (int)posY);
            }
        };
    }

    public boolean isActive2() {
        return this.blockPos != null;
    }

    public Inner6 getExploreProcessInner6() {
        Inner6 inner6 = this.inner6 != null ? new Inner3(this.inner6, new Inner2(null), null) : new Inner2(null);
        return inner6;
    }

    private static final IGoal resolveGoal2(BlockPos blockPos) {
        return ExploreProcess.resolveGoal(blockPos.getX(), blockPos.getZ());
    }

    private static final IGoal[] resolveGoalArray(int value) {
        return new IGoal[value];
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        if (enabled) {
            this.updateString2("Failed");
            this.resetState();
            return null;
        }
        Inner6 inner6 = this.getExploreProcessInner6();
        if (!((Boolean)BaritoneCore.getBaritoneSettings().disableCompletionCheck.value).booleanValue() && inner6.getIndex() == 0) {
            this.updateString2("Explored all chunks");
            this.resetState();
            return null;
        }
        IGoal[] goalArray = this.resolveGoalArray2(this.blockPos, inner6);
        if (goalArray == null) {
            this.updateString("awaiting region load from disk");
            return new GuiClientBlockUtil(null, PathingCommandType.REQUEST_PAUSE);
        }
        return new GuiClientBlockUtil((IGoal)new GoalComposite(goalArray), PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH);
    }

    public void handlePath(Path path, boolean enabled) throws Exception {
        this.inner6 = new Inner4(path, enabled, null);
    }

    public void resetState() {
        this.blockPos = null;
    }

    public String getString() {
        return "Exploring around " + this.blockPos + ", distance completed " + this.empty + ", currently going to " + new GoalComposite(this.resolveGoalArray2(this.blockPos, this.getExploreProcessInner6()));
    }

    private IGoal[] resolveGoalArray2(BlockPos blockPos, Inner6 inner6) {
        int value = blockPos.getX() >> 4;
        int value2 = blockPos.getZ() >> 4;
        int minVal = Math.min(inner6.getIndex(), (Integer)BaritoneCore.getBaritoneSettings().exploreChunkSetMinimumSize.value);
        ArrayList<BlockPos> list = new ArrayList<BlockPos>();
        int value3 = (Integer)BaritoneCore.getBaritoneSettings().worldExploringChunkOffset.value;
        int empty = this.empty;
        while (true) {
            int value4 = -empty;
            while (value4 <= empty) {
                int value5 = empty - Math.abs(value4);
                int value6 = 0;
                while (value6 < 2) {
                    block11: {
                        int value7 = (value6 * 2 - 1) * value5;
                        int value8 = Math.abs(value4) + Math.abs(value7);
                        int value9 = value8;
                        if (value9 != empty) {
                            throw new IllegalStateException();
                        }
                        int value10 = ExploreProcess.getIndexArray()[inner6.resolveExploreProcessInner5(value + value4, value2 + value7).ordinal()];
                        switch (value10) {
                            case 3: {
                                return null;
                            }
                            case 2: {
                                break;
                            }
                            case 1: {
                                break block11;
                            }
                        }
                        int value11 = (value + value4 << 4) + 8;
                        int value12 = (value2 + value7 << 4) + 8;
                        int value13 = value3 << 4;
                        int value14 = value4;
                        int value15 = value14 < 0 ? value11 - value13 : value11 + value13;
                        int value16 = value7;
                        int value17 = value16 < 0 ? value12 - value13 : value12 + value13;
                        list.add(new BlockPos(value15, 0, value17));
                    }
                    ++value6;
                }
                ++value4;
            }
            int count = list.size();
            if (count >= minVal) {
                return (IGoal[])list.stream().map(ExploreProcess::resolveGoal2).toArray(ExploreProcess::resolveGoalArray);
            }
            if (list.isEmpty()) {
                this.empty = empty + 1;
            }
            ++empty;
        }
    }

    static final BaritoneCore resolveBaritoneCore(ExploreProcess exploreProcess) {
        return exploreProcess.baritoneCore;
    }

    public final class Inner2
    implements Inner6 {
        private transient IBlockStateEntry iBlockStateEntry;

        private void handleIndex(int value, int value2) {
            ((CachedWorld)this.iBlockStateEntry).handleIndex(value >> 9, value2 >> 9);
        }

        @Override
        public int getIndex() {
            return Integer.MAX_VALUE;
        }

        private Inner2() {
            this.iBlockStateEntry = ExploreProcess.resolveBaritoneCore(ExploreProcess.this).getBaritoneWorldProvider().getBaritoneBaritoneComponent022Helper().getCacheBaritoneComponent022();
        }

        @Override
        public Inner5 resolveExploreProcessInner5(int value, int value2) {
            int value3 = value << 4;
            int value4 = value2 << 4;
            if (this.iBlockStateEntry.canAcceptIndex2(value3, value4)) {
                return Inner5.EXPLORED;
            }
            if (!((CachedWorld)this.iBlockStateEntry).canAcceptIndex(value3, value4)) {
                BaritoneCore.getBaritoneThreadPoolExecutor().execute(() -> this.handleIndex(value3, value4));
                return Inner5.UNKNOWN;
            }
            return Inner5.NOT_EXPLORED;
        }

        Inner2(Inner2 inner2) {
            this();
        }
    }

    public final class Inner3
    implements Inner6 {
        private transient Inner6 inner6;
        private transient Inner6 inner62;

        @Override
        public Inner5 resolveExploreProcessInner5(int value, int value2) {
            if (this.inner62.resolveExploreProcessInner5(value, value2) == Inner5.EXPLORED) {
                return Inner5.EXPLORED;
            }
            return this.inner6.resolveExploreProcessInner5(value, value2);
        }

        Inner3(Inner6 inner6, Inner6 inner62, Inner3 inner3) {
            this(inner6, inner62);
        }

        private Inner3(Inner6 inner6, Inner6 inner62) {
            this.inner62 = inner6;
            this.inner6 = inner62;
        }

        @Override
        public int getIndex() {
            return Math.min(this.inner62.getIndex(), this.inner6.getIndex());
        }
    }

    public final class Inner4
    implements Inner6 {
        private transient XYDataModel[] xyDataModelArray;
        private transient LongOpenHashSet positionsLongOpenHashSet;
        private transient boolean active;

        @Override
        public Inner5 resolveExploreProcessInner5(int value, int value2) {
            if (this.positionsLongOpenHashSet.contains(ChunkCoordIntPair.chunkXZ2Int((int)value, (int)value2)) ^ this.active) {
                return Inner5.EXPLORED;
            }
            return Inner5.UNKNOWN;
        }

        private Inner4(Path path, boolean active) throws Exception {
            this.active = active;
            Gson gson = new GsonBuilder().create();
            this.xyDataModelArray = gson.fromJson((Reader)new InputStreamReader(Files.newInputStream(path, new OpenOption[0])), XYDataModel[].class);
            ExploreProcess.this.updateString2("Loaded " + this.xyDataModelArray.length + " positions");
            this.positionsLongOpenHashSet = new LongOpenHashSet();
            XYDataModel[] xYDataModelArray = this.xyDataModelArray;
            int length = this.xyDataModelArray.length;
            int value = 0;
            while (value < length) {
                XYDataModel xYDataModel = xYDataModelArray[value];
                this.positionsLongOpenHashSet.add(ChunkCoordIntPair.chunkXZ2Int((int)xYDataModel.x, (int)xYDataModel.y));
                ++value;
            }
        }

        @Override
        public int getIndex() {
            boolean active = this.active;
            if (!active) {
                return Integer.MAX_VALUE;
            }
            int value = 0;
            Inner2 inner2 = new Inner2(null);
            XYDataModel[] xYDataModelArray = this.xyDataModelArray;
            int length = this.xyDataModelArray.length;
            int value2 = 0;
            while (value2 < length) {
                int value3;
                XYDataModel xYDataModel = xYDataModelArray[value2];
                if (inner2.resolveExploreProcessInner5(xYDataModel.x, xYDataModel.y) != Inner5.EXPLORED && (value3 = ++value) >= (Integer)BaritoneCore.getBaritoneSettings().exploreChunkSetMinimumSize.value) {
                    return value;
                }
                ++value2;
            }
            return value;
        }

        Inner4(Path path, boolean enabled, Inner4 inner4) throws Exception {
            this(path, enabled);
        }
    }

    public static enum Inner5 {
        EXPLORED,
        NOT_EXPLORED,
        UNKNOWN;

    }

    public static interface Inner6 {
        public int getIndex();

        public Inner5 resolveExploreProcessInner5(int value, int value2);
    }
}

