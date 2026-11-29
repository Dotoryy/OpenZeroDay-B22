package baritone.api.movement;

public final class MutableMoveResult {
   public transient int destX;
   public transient double cost;
   public transient int destY;
   public transient int destZ;

   public MutableMoveResult() {
      this.resetState();
   }

   public final void resetState() {
      this.destX = 0;
      this.destY = 0;
      this.destZ = 0;
      this.cost = 1000000.0;
   }
}
