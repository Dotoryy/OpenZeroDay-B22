package baritone.api.movement;
import baritone.api.utils.PlayerRotation;


public interface ILookBehavior extends IBehavior {
   void handlePlayerRotation(PlayerRotation rotation, boolean enabled);
}
