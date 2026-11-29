package baritone.api.event;

public final class ChunkPostEvent {
   private transient int count;
   private transient BaritoneEventState baritoneEventState;
   private transient ChunkEventAction chunkEventAction;
   private transient int count2;

   public final int getCount2() {
      return this.count2;
   }

   public final ChunkEventAction getChunkEventAction() {
      return this.chunkEventAction;
   }

   public final int getCount() {
      return this.count;
   }

   public ChunkPostEvent(BaritoneEventState baritoneEventState, ChunkEventAction chunkEventAction, int count, int count2) {
      this.baritoneEventState = baritoneEventState;
      this.chunkEventAction = chunkEventAction;
      this.count = count;
      this.count2 = count2;
   }

   public final BaritoneEventState getBaritoneEventState() {
      return this.baritoneEventState;
   }
}
