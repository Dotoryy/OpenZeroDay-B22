package intent.zeroday.util;
import baritone.api.event.BaritoneEventState;


import net.minecraft.client.multiplayer.WorldClient;

public final class WorldClientHelper {
   private transient WorldClient worldClient;
   private transient BaritoneEventState baritoneEventState;

   public final WorldClient getWorldClient() {
      return this.worldClient;
   }

   public final BaritoneEventState getBaritoneEventState() {
      return this.baritoneEventState;
   }

   public WorldClientHelper(WorldClient world, BaritoneEventState baritoneEventState) {
      this.worldClient = world;
      this.baritoneEventState = baritoneEventState;
   }
}
