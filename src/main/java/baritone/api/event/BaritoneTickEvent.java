package baritone.api.event;

public final class BaritoneTickEvent {
   private static int count;
   private transient int count2;
   private transient BaritoneTickType baritoneTickType;
   private transient BaritoneEventState baritoneEventState;

   public BaritoneTickType getBaritoneTickType() {
      return this.baritoneTickType;
   }

   public BaritoneEventState getBaritoneEventState() {
      return this.baritoneEventState;
   }

   public int getCount2() {
      return this.count2;
   }

   public BaritoneTickEvent(BaritoneEventState baritoneEventState, BaritoneTickType baritoneTickType) {
      this.baritoneEventState = baritoneEventState;
      this.baritoneTickType = baritoneTickType;
      this.count2 = getIndex();
   }

   private static final synchronized int getIndex() {
      return count++;
   }
}
