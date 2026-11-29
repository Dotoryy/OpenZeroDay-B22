package baritone.api.event;

public interface IBaritoneEventBus extends IGameEventNotifier {
   void updateGameEventNotifier(IGameEventNotifier gameEventNotifier);
}
