package baritone.api.utils;
import baritone.api.event.IBaritoneEventBus;
import baritone.api.movement.IInputOverrideHandler;
import baritone.api.movement.ILookBehavior;
import baritone.api.movement.IPathingBehavior;
import baritone.api.process.IBuilderProcess;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.process.IExploreProcess;
import baritone.api.process.IFarmProcess;
import baritone.api.process.IFishProcess;
import baritone.api.process.IFollowProcess;
import baritone.api.process.IGetToBlockProcess;
import baritone.api.process.IMineProcess;


public interface IBaritone {
   IMineProcess getMineProcess();

   IFollowProcess getFollowProcess();

   void updateState();

   IBuilderProcess getBuilderProcess2();

   IInputOverrideHandler getInputOverrideHandler();

   IExploreProcess getExploreProcess();

   ICustomGoalProcess getCustomGoalProcess2();

   IFarmProcess getFarmProcess2();

   ISelectionManager getSelectionManager();

   IPathingBehavior getPathingBehavior2();

   ILookBehavior getLookBehavior();

   IBaritoneEventBus getGameEventHandler();

   IFishProcess getFishProcess2();

   IPlayerContext getBaritoneApiUtil();

   IGetToBlockProcess getGetToBlockProcess();

   void updateState3();

   IBaritoneWorldProvider getBaritoneWorldProvider2();
}
