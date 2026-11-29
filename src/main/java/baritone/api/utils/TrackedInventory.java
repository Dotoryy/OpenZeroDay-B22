package baritone.api.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;

public final class TrackedInventory implements ITrackedInventory {
   private transient int count;
   private transient int count2;
   private transient List<ItemStack> entries = new ArrayList<>();

   public TrackedInventory(TrackedInventory trackedInventory) {
      this();
   }

   private TrackedInventory() {
   }

   public static final List resolveList(TrackedInventory trackedInventory) {
      return trackedInventory.entries;
   }

   public void updatePlayerContext(IPlayerContext playerContext) {
      this.entries.clear();
      this.entries.addAll(playerContext.player().openContainer.getInventory().subList(0, this.count2));
   }

   public static final void handleTrackedInventory(TrackedInventory trackedInventory, int value) {
      trackedInventory.count2 = value;
   }

   @Override
   public final List<ItemStack> getList() {
      return Collections.unmodifiableList(this.entries);
   }

   @Override
   public final int getCount2() {
      return this.count2;
   }

   public static final int resolveIndex(TrackedInventory trackedInventory) {
      return trackedInventory.count;
   }

   public static final void handleTrackedInventory2(TrackedInventory trackedInventory, int value) {
      trackedInventory.count = value;
   }
}
