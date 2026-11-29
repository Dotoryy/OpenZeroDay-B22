package baritone.pathing;

import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.BaritoneCore;
import baritone.api.process.PathingCommandType;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.process.ICustomGoalProcess;
import net.minecraft.util.BlockPos;

public final class CustomGoalProcess
extends BaritoneProcessBase
implements ICustomGoalProcess {
    private transient IGoal goal;
    private transient Inner1 inner1;
    private static int[] intValueArray;
    private static String a;

    public void resetState2() {
        this.inner1 = Inner1.PATH_REQUESTED;
    }

    static final int[] getIndexArray() {
        if (intValueArray != null) {
            return intValueArray;
        }
        int[] nArray = new int[Inner1.values().length];
        try {
            nArray[Inner1.EXECUTING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[Inner1.GOAL_SET.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[Inner1.NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[Inner1.PATH_REQUESTED.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        intValueArray = nArray;
        return nArray;
    }

    public CustomGoalProcess(BaritoneCore baritone) {
        super(baritone);
    }

    public void resetState() {
        this.inner1 = Inner1.NONE;
        this.goal = null;
    }

    public String getString() {
        return a + this.goal;
    }

    public IGoal getGuiClientBlockPos() {
        return this.goal;
    }

    public boolean isActive2() {
        return this.inner1 != Inner1.NONE;
    }

    static {
        a = "Custom Goal ";
    }

    public void updateGoal(IGoal goal) {
        this.goal = goal;
        if (this.inner1 == Inner1.NONE) {
            this.inner1 = Inner1.GOAL_SET;
        }
        if (this.inner1 == Inner1.EXECUTING) {
            this.inner1 = Inner1.PATH_REQUESTED;
        }
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        switch (CustomGoalProcess.getIndexArray()[this.inner1.ordinal()]) {
            case 2: {
                return new GuiClientBlockUtil(this.goal, PathingCommandType.CANCEL_AND_SET_GOAL);
            }
            case 3: {
                GuiClientBlockUtil guiClientBlockUtil = new GuiClientBlockUtil(this.goal, PathingCommandType.FORCE_REVALIDATE_GOAL_AND_PATH);
                this.inner1 = Inner1.EXECUTING;
                return guiClientBlockUtil;
            }
            case 4: {
                if (enabled) {
                    this.resetState();
                    return new GuiClientBlockUtil(this.goal, PathingCommandType.CANCEL_AND_SET_GOAL);
                }
                if (this.goal == null || this.goal.canAcceptBlockPos((BlockPos)this.playerContext.playerFeet()) && this.goal.canAcceptBlockPos((BlockPos)this.baritoneCore.getPathingBehavior().getBetterBlockPos())) {
                    this.resetState();
                    if (((Boolean)BaritoneCore.getBaritoneSettings().disconnectOnArrival.value).booleanValue()) {
                        this.playerContext.world().sendQuittingDisconnectingPacket();
                    }
                    return new GuiClientBlockUtil(this.goal, PathingCommandType.CANCEL_AND_SET_GOAL);
                }
                return new GuiClientBlockUtil(this.goal, PathingCommandType.SET_GOAL_AND_PATH);
            }
        }
        throw new IllegalStateException();
    }

    public static enum Inner1 {
        NONE,
        GOAL_SET,
        PATH_REQUESTED,
        EXECUTING;

    }
}

