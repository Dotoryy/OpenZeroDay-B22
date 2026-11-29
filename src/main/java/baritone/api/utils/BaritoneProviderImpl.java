package baritone.api.utils;
import intent.zeroday.ui.component.GuiZeroEntityPlayer;


import baritone.pathing.BaritoneCore;
import java.util.Collections;
import java.util.List;

public final class BaritoneProviderImpl implements GuiZeroEntityPlayer {
   private transient List<IBaritone> entries;
   private transient BaritoneCore baritoneCore = new BaritoneCore();

   @Override
   public IBaritone getBaritoneCore() {
      return this.baritoneCore;
   }

   @Override
   public BaritoneApiUtilApi getBaritoneApiUtilApi() {
      return BaritoneType.INSTANCE;
   }

   public BaritoneProviderImpl() {
      this.entries = Collections.singletonList(this.baritoneCore);
   }

   @Override
   public List<IBaritone> getEntries() {
      return this.entries;
   }
}
