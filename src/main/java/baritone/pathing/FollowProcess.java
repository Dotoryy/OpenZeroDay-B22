package baritone.pathing;

import baritone.pathing.BaritoneProcessBase;
import baritone.pathing.BaritoneCore;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.PathingCommandType;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.IGoal;
import baritone.api.process.GuiClientBlockUtil;
import baritone.api.process.IFollowProcess;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public final class FollowProcess
extends BaritoneProcessBase
implements IFollowProcess {
    private transient Predicate<Entity> predicate;
    private transient List<Entity> predicate2;
    private static String a = "Following ";

    public void resetState() {
        this.predicate = null;
        this.predicate2 = null;
    }

    private IGoal resolveGoal(Entity entity) {
        BlockPos blockPos;
        if ((Double)BaritoneCore.getBaritoneSettings().followOffsetDistance.value == 0.0) {
            blockPos = new BlockPos(entity);
        } else {
            GoalXZ baritoneHelper8 = GoalXZ.resolveGoalXZ((Vec3)entity.getPositionVector(), (float)((Float)BaritoneCore.getBaritoneSettings().followOffsetDirection.value).floatValue(), (double)((Double)BaritoneCore.getBaritoneSettings().followOffsetDistance.value));
            blockPos = new BlockPos((double)baritoneHelper8.getGoalX(), entity.posY, (double)baritoneHelper8.getGoalZ());
        }
        return new GoalNear(blockPos, ((Integer)BaritoneCore.getBaritoneSettings().followRadius.value).intValue());
    }

    public boolean isActive2() {
        if (this.predicate == null) {
            return false;
        }
        this.updateState();
        return !this.predicate2.isEmpty();
    }

    public void setPredicate(Predicate<Entity> predicate) {
        this.predicate = predicate;
    }

    private boolean canAcceptEntity(Entity entity) {
        Entity entity2 = entity;
        if (entity2 == null) {
            return false;
        }
        boolean isDead = entity.isDead;
        if (isDead) {
            return false;
        }
        boolean enabled = entity.equals((Object)this.playerContext.player());
        if (enabled) {
            return false;
        }
        return this.playerContext.world().loadedEntityList.contains(entity);
    }

    public GuiClientBlockUtil resolveGuiClientBlockUtil(boolean enabled, boolean enabled2) {
        this.updateState();
        GoalComposite goalCompositeHelper = new GoalComposite((IGoal[])this.predicate2.stream().map(this::resolveGoal).toArray(FollowProcess::resolveGoalArray));
        return new GuiClientBlockUtil((IGoal)goalCompositeHelper, PathingCommandType.REVALIDATE_GOAL_AND_PATH);
    }

    public FollowProcess(BaritoneCore baritone) {
        super(baritone);
    }

    public String getString() {
        return a + this.predicate2;
    }

    public List<Entity> getPredicate2() {
        return this.predicate2;
    }

    private static final IGoal[] resolveGoalArray(int value) {
        return new IGoal[value];
    }

    private void updateState() {
        this.predicate2 = Stream.of(this.playerContext.world().loadedEntityList, this.playerContext.world().playerEntities).flatMap(Collection::stream).filter(this::canAcceptEntity).filter(this.predicate).distinct().collect(Collectors.toCollection(ArrayList::new));
    }

    public Predicate<Entity> getPredicate() {
        return this.predicate;
    }
}

