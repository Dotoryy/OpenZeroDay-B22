package baritone.pathing;

import baritone.api.utils.BetterBlockPos;
import baritone.pathing.Moves;
import baritone.pathing.AbstractNodeCostSearch;
import baritone.pathing.BaritoneCore;
import baritone.api.utils.BaritoneBetterBlockPos;
import baritone.api.utils.BaritoneHelperUtil;
import baritone.api.utils.BaritoneHelperUtilEntry;
import baritone.api.movement.CalculationContext;
import baritone.api.utils.BaritoneLong2DoubleOpenHash;
import baritone.api.movement.PathFavoring;
import baritone.api.movement.MutableMoveResult;
import baritone.api.pathing.goals.IGoal;
import java.util.Optional;

public final class AStarPathFinderCore
extends AbstractNodeCostSearch {
    private transient BaritoneLong2DoubleOpenHash baritoneLong2DoubleOpenHash;
    private transient CalculationContext calculationContext2;

    public AStarPathFinderCore(int posX, int posY, int posZ, IGoal goal, BaritoneLong2DoubleOpenHash baritoneLong2DoubleOpenHash, CalculationContext calculationContext2) {
        super(posX, posY, posZ, goal, calculationContext2);
        this.baritoneLong2DoubleOpenHash = baritoneLong2DoubleOpenHash;
        this.calculationContext2 = calculationContext2;
    }

    @Override
    protected Optional resolveOptional(long timestampMs, long timestampMs2) {
        long value;
        long timestampMs3;
        long value2;
        long timestampMs4;
        this.baritoneHelperUtil2 = this.resolveBaritoneHelperUtil(this.count2, this.count, this.count3, BetterBlockPos.longHash(this.count2, this.count, this.count3));
        this.baritoneHelperUtil2.coordVal2 = 0.0;
        this.baritoneHelperUtil2.coordVal = this.baritoneHelperUtil2.coordVal3;
        BaritoneHelperUtilEntry baritoneHelperUtilEntry = new BaritoneHelperUtilEntry();
        baritoneHelperUtilEntry.updateBaritoneHelperUtil(this.baritoneHelperUtil2);
        double[] dArray = new double[doubleValueArray.length];
        int value3 = 0;
        while (value3 < dArray.length) {
            dArray[value3] = this.baritoneHelperUtil2.coordVal3;
            this.baritoneHelperUtilArray[value3] = this.baritoneHelperUtil2;
            ++value3;
        }
        MutableMoveResult mutableMoveResult = new MutableMoveResult();
        PathFavoring pathFavoring = new PathFavoring(this.calculationContext2.world.getWorldBorder());
        long timeMs = System.currentTimeMillis();
        boolean value4 = (Boolean)BaritoneCore.getBaritoneSettings().slowPath.value;
        if (value4) {
            this.updateString("slowPath is on, path timeout will be " + BaritoneCore.getBaritoneSettings().slowPathTimeoutMS.value + "ms instead of " + timestampMs + "ms");
        }
        long timestampMs5 = timeMs;
        if (value4) {
            timestampMs4 = timestampMs5;
            value2 = (Long)BaritoneCore.getBaritoneSettings().slowPathTimeoutMS.value;
        } else {
            timestampMs4 = timestampMs5;
            value2 = timestampMs;
        }
        long timestampMs6 = timestampMs4 + value2;
        long timestampMs7 = timeMs;
        if (value4) {
            timestampMs3 = timestampMs7;
            value = (Long)BaritoneCore.getBaritoneSettings().slowPathTimeoutMS.value;
        } else {
            timestampMs3 = timestampMs7;
            value = timestampMs2;
        }
        long timestampMs8 = timestampMs3 + value;
        boolean enabled = true;
        int value5 = 0;
        int value6 = 0;
        int value7 = 0;
        boolean enabled2 = !this.baritoneLong2DoubleOpenHash.isActive();
        int value8 = (Integer)BaritoneCore.getBaritoneSettings().pathingMaxChunkBorderFetch.value;
        double amountD = (Boolean)BaritoneCore.getBaritoneSettings().minimumImprovementRepropagation.value != false ? 0.01 : 0.0;
        while (!baritoneHelperUtilEntry.isActive() && value7 < value8 && !this.active) {
            BaritoneHelperUtil baritoneHelperUtil;
            long timeMs2;
            if ((value5 & 0x3F) == 0 && ((timeMs2 = System.currentTimeMillis()) - timestampMs8 >= 0L || !enabled && timeMs2 - timestampMs6 >= 0L)) break;
            if (value4) {
                try {
                    Thread.sleep((Long)BaritoneCore.getBaritoneSettings().slowPathTimeDelayMS.value);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
            }
            this.baritoneHelperUtil = baritoneHelperUtil = baritoneHelperUtilEntry.getBaritoneHelperUtil();
            ++value5;
            if (this.goal.canAcceptIndex(baritoneHelperUtil.count, baritoneHelperUtil.count3, baritoneHelperUtil.count2)) {
                this.updateString("Took " + (System.currentTimeMillis() - timeMs) + "ms, " + value6 + " movements considered");
                return Optional.of(new BaritoneBetterBlockPos(this.baritoneHelperUtil2, baritoneHelperUtil, value5, this.goal, this.calculationContext2));
            }
            Moves[] movesArray = Moves.values();
            int length = movesArray.length;
            int value9 = 0;
            while (value9 < length) {
                Moves moves = movesArray[value9];
                int value10 = baritoneHelperUtil.count + moves.count3;
                int value11 = baritoneHelperUtil.count2 + moves.count2;
                if (!(value10 >> 4 == baritoneHelperUtil.count >> 4 && value11 >> 4 == baritoneHelperUtil.count2 >> 4 || this.calculationContext2.canAcceptIndex2(value10, value11))) {
                    if (!moves.active) {
                        ++value7;
                    }
                } else if ((moves.active || pathFavoring.canAcceptIndex(value10, value11)) && baritoneHelperUtil.count3 + moves.count <= 256 && baritoneHelperUtil.count3 + moves.count >= 0) {
                    mutableMoveResult.resetState();
                    moves.handleCalculationContext(this.calculationContext2, baritoneHelperUtil.count, baritoneHelperUtil.count3, baritoneHelperUtil.count2, mutableMoveResult);
                    ++value6;
                    double cost = mutableMoveResult.cost;
                    if (!(cost >= 1000000.0)) {
                        if (cost <= 0.0 || Double.isNaN(cost)) {
                            throw new IllegalStateException((Object)((Object)moves) + " calculated implausible cost " + cost);
                        }
                        if (!moves.active || pathFavoring.canAcceptIndex(mutableMoveResult.destX, mutableMoveResult.destZ)) {
                            if (!(moves.active || mutableMoveResult.destX == value10 && mutableMoveResult.destZ == value11)) {
                                throw new IllegalStateException((Object)((Object)moves) + " " + mutableMoveResult.destX + " " + value10 + " " + mutableMoveResult.destZ + " " + value11);
                            }
                            if (!moves.active2 && mutableMoveResult.destY != baritoneHelperUtil.count3 + moves.count) {
                                throw new IllegalStateException((Object)((Object)moves) + " " + mutableMoveResult.destY + " " + (baritoneHelperUtil.count3 + moves.count));
                            }
                            long timestampMs9 = BetterBlockPos.longHash(mutableMoveResult.destX, mutableMoveResult.destY, mutableMoveResult.destZ);
                            if (enabled2) {
                                cost *= this.baritoneLong2DoubleOpenHash.resolveDistance(timestampMs9);
                            }
                            BaritoneHelperUtil baritoneHelperUtil2 = this.resolveBaritoneHelperUtil(mutableMoveResult.destX, mutableMoveResult.destY, mutableMoveResult.destZ, timestampMs9);
                            double amountD2 = baritoneHelperUtil.coordVal2 + cost;
                            if (baritoneHelperUtil2.coordVal2 - amountD2 > amountD) {
                                baritoneHelperUtil2.baritoneHelperUtil = baritoneHelperUtil;
                                baritoneHelperUtil2.coordVal2 = amountD2;
                                baritoneHelperUtil2.coordVal = amountD2 + baritoneHelperUtil2.coordVal3;
                                if (baritoneHelperUtil2.isActive()) {
                                    baritoneHelperUtilEntry.updateBaritoneHelperUtil2(baritoneHelperUtil2);
                                } else {
                                    baritoneHelperUtilEntry.updateBaritoneHelperUtil(baritoneHelperUtil2);
                                }
                                int value12 = 0;
                                while (value12 < doubleValueArray.length) {
                                    double amountD3 = baritoneHelperUtil2.coordVal3 + baritoneHelperUtil2.coordVal2 / doubleValueArray[value12];
                                    if (dArray[value12] - amountD3 > amountD) {
                                        dArray[value12] = amountD3;
                                        this.baritoneHelperUtilArray[value12] = baritoneHelperUtil2;
                                        if (enabled && this.resolveDistance(baritoneHelperUtil2) > 25.0) {
                                            enabled = false;
                                        }
                                    }
                                    ++value12;
                                }
                            }
                        }
                    }
                }
                ++value9;
            }
        }
        if (this.active) {
            return Optional.empty();
        }
        System.out.println(String.valueOf(value6) + " movements considered");
        System.out.println("Open set size: " + baritoneHelperUtilEntry.getCount());
        System.out.println("PathNode map size: " + this.getIndex());
        System.out.println(String.valueOf((int)((double)value5 * 1.0 / (double)((float)(System.currentTimeMillis() - timeMs) / 1000.0f))) + " nodes per second");
        Optional optional = this.resolveOptional2(true, value5);
        if (optional.isPresent()) {
            this.updateString("Took " + (System.currentTimeMillis() - timeMs) + "ms, " + value6 + " movements considered");
        }
        return optional;
    }
}

