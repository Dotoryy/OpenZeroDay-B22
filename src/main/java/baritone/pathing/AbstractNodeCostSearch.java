package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.BaritoneHelperCore;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.BaritoneApi;
import baritone.api.utils.BaritoneBetterBlockPos;
import baritone.api.utils.BaritoneHelperUtil;
import baritone.api.movement.CalculationContext;
import baritone.api.event.PathCalcResultType;
import baritone.api.event.PathCalcResult;
import baritone.api.movement.GuiClientBlockHelper;
import baritone.api.pathing.goals.IGoal;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.Optional;
import net.minecraft.util.BlockPos;

public abstract class AbstractNodeCostSearch
implements GuiClientBlockHelper,
BaritoneHelperCore {
    protected transient int count;
    protected transient int count2;
    protected transient BaritoneHelperUtil baritoneHelperUtil;
    private transient CalculationContext calculationContext;
    protected transient BaritoneHelperUtil[] baritoneHelperUtilArray = new BaritoneHelperUtil[doubleValueArray.length];
    protected transient IGoal goal;
    private transient Long2ObjectOpenHashMap<BaritoneHelperUtil> long2ObjectOpenHashMap;
    protected transient boolean active;
    protected static double coordVal = 0.01;
    private volatile transient boolean hasGuiClientBlockPos;
    protected static double[] doubleValueArray = new double[]{1.5, 2.0, 2.5, 3.0, 4.0, 5.0, 10.0};
    protected static double coordVal2 = 5.0;
    protected transient BaritoneHelperUtil baritoneHelperUtil2;
    protected transient int count3;

    protected int getIndex() {
        return this.long2ObjectOpenHashMap.size();
    }

    public synchronized PathCalcResult resolvePathCalcResult(long timestampMs, long timestampMs2) {
        if (this.hasGuiClientBlockPos) {
            throw new IllegalStateException("Path finder cannot be reused!");
        }
        this.active = false;
        try {
            BaritoneApi baritoneApi = ((Optional<BaritoneApi>)this.resolveOptional(timestampMs, timestampMs2)).map(BaritoneApi::getBaritoneApi).orElse(null);
            if (this.active) {
                PathCalcResult pathCalcResult = new PathCalcResult(PathCalcResultType.CANCELLATION);
                return pathCalcResult;
            }
            if (baritoneApi == null) {
                PathCalcResult pathCalcResult2 = new PathCalcResult(PathCalcResultType.FAILURE);
                return pathCalcResult2;
            }
            int value = baritoneApi.getIndex();
            BaritoneApi baritoneApi2 = baritoneApi.resolveBaritoneApi((Object)this.calculationContext.blockStateInterface);
            if (baritoneApi2.getIndex() < value) {
                BaritoneHelperCore.a_.updateString("Cutting off path at edge of loaded chunks");
                BaritoneHelperCore.a_.updateString("Length decreased by " + (value - baritoneApi2.getIndex()));
            } else {
                BaritoneHelperCore.a_.updateString("Path ends within loaded chunks");
            }
            int value2 = baritoneApi2.getIndex();
            BaritoneApi baritoneApi3 = baritoneApi2.resolveBaritoneApi2(this.goal);
            if (baritoneApi3.getIndex() < value2) {
                BaritoneHelperCore.a_.updateString("Static cutoff " + value2 + " to " + baritoneApi3.getIndex());
            }
            if (this.goal.canAcceptBlockPos((BlockPos)baritoneApi3.getBetterBlockPos2())) {
                PathCalcResult pathCalcResult3 = new PathCalcResult(PathCalcResultType.SUCCESS_TO_GOAL, baritoneApi3);
                return pathCalcResult3;
            }
            PathCalcResult pathCalcResult4 = new PathCalcResult(PathCalcResultType.SUCCESS_SEGMENT, baritoneApi3);
            return pathCalcResult4;
        }
        catch (Exception exception) {
            BaritoneHelperCore.a_.updateString("Pathing exception: " + exception);
            exception.printStackTrace();
            PathCalcResult pathCalcResult5 = new PathCalcResult(PathCalcResultType.EXCEPTION);
            return pathCalcResult5;
        }
        finally {
            this.hasGuiClientBlockPos = true;
        }
    }

    public final IGoal getGuiClientBlockPos() {
        return this.goal;
    }

    protected abstract Optional resolveOptional(long timestampMs, long timestampMs2);

    protected Optional resolveOptional2(boolean enabled, int value) {
        if (this.baritoneHelperUtil2 == null) {
            return Optional.empty();
        }
        double amountD = 0.0;
        int value2 = 0;
        while (value2 < doubleValueArray.length) {
            if (this.baritoneHelperUtilArray[value2] != null) {
                double amountD2 = this.resolveDistance(this.baritoneHelperUtilArray[value2]);
                if (amountD2 > amountD) {
                    amountD = amountD2;
                }
                if (amountD2 > 25.0) {
                    if (enabled) {
                        if (doubleValueArray[value2] >= 3.0) {
                            System.out.println("Warning: cost coefficient is greater than three! Probably means that");
                            System.out.println("the path I found is pretty terrible (like sneak-bridging for dozens of blocks)");
                            System.out.println("But I'm going to do it anyway, because yolo");
                        }
                        System.out.println("Path goes for " + Math.sqrt(amountD2) + " blocks");
                        this.updateString("A* cost coefficient " + doubleValueArray[value2]);
                    }
                    return Optional.of(new BaritoneBetterBlockPos(this.baritoneHelperUtil2, this.baritoneHelperUtilArray[value2], value, this.goal, this.calculationContext));
                }
            }
            ++value2;
        }
        if (enabled) {
            this.updateString("Even with a cost coefficient of " + doubleValueArray[doubleValueArray.length - 1] + ", I couldn't get more than " + Math.sqrt(amountD) + " blocks");
            this.updateString("No path found =(");
        }
        return Optional.empty();
    }

    private BaritoneApi resolveBaritoneApi(BaritoneHelperUtil baritoneHelperUtil) {
        return new BaritoneBetterBlockPos(this.baritoneHelperUtil2, baritoneHelperUtil, 0, this.goal, this.calculationContext);
    }

    protected double resolveDistance(BaritoneHelperUtil baritoneHelperUtil) {
        int value = baritoneHelperUtil.count - this.count2;
        int value2 = baritoneHelperUtil.count3 - this.count;
        int value3 = baritoneHelperUtil.count2 - this.count3;
        return value * value + value2 * value2 + value3 * value3;
    }

    public final boolean isHasGuiClientBlockPos() {
        return this.hasGuiClientBlockPos;
    }

    AbstractNodeCostSearch(int count2, int count, int count3, IGoal goal, CalculationContext calculationContext) {
        this.count2 = count2;
        this.count = count;
        this.count3 = count3;
        this.goal = goal;
        this.calculationContext = calculationContext;
        this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap((Integer)BaritoneCore.getBaritoneSettings().pathingMapDefaultSize.value, ((Float)BaritoneCore.getBaritoneSettings().pathingMapLoadFactor.value).floatValue());
    }

    protected BaritoneHelperUtil resolveBaritoneHelperUtil(int posX, int posY, int posZ, long timestampMs) {
        BaritoneHelperUtil baritoneHelperUtil = this.long2ObjectOpenHashMap.get(timestampMs);
        if (baritoneHelperUtil == null) {
            baritoneHelperUtil = new BaritoneHelperUtil(posX, posY, posZ, this.goal);
            this.long2ObjectOpenHashMap.put(timestampMs, baritoneHelperUtil);
        }
        return baritoneHelperUtil;
    }

    public void resetState() {
        this.active = true;
    }

    public Optional getOptional() {
        return this.resolveOptional2(false, 0);
    }

    public Optional<BaritoneApi> getOptional2() {
        return Optional.ofNullable(this.baritoneHelperUtil).map(this::resolveBaritoneApi);
    }

    public BetterBlockPos getBetterBlockPos() {
        return new BetterBlockPos(this.count2, this.count, this.count3);
    }
}

