package baritone.api.utils;
import baritone.api.movement.IBehavior;


import baritone.pathing.BaritoneCore;

public class BaritoneBaritoneApiUtil implements IBehavior {
   public transient IPlayerContext playerContext;
   public transient BaritoneCore baritoneCore;

   public BaritoneBaritoneApiUtil(BaritoneCore baritoneCore) {
      this.baritoneCore = baritoneCore;
      this.playerContext = baritoneCore.getBaritoneApiUtil();
      baritoneCore.updateBaritoneBaritoneApiUtil(this);
   }
}
