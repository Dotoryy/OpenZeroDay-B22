package baritone.api.event;
import baritone.api.utils.BaritoneGuiClientHelper;


public final class AbstractGameListener implements IGameEventListener {
   public transient BaritoneGuiClientHelper baritoneGuiClientHelper;

   public AbstractGameListener(BaritoneGuiClientHelper baritoneGuiClientHelper2) {
      this.baritoneGuiClientHelper = baritoneGuiClientHelper2;
      
   }

   @Override
   public void onBaritoneTick(BaritoneTickEvent baritoneTickEvent) {
      
      if (baritoneTickEvent.getBaritoneTickType() == BaritoneTickType.IN) {
         BaritoneGuiClientHelper.updateBaritoneGuiClientHelper(this.baritoneGuiClientHelper);
      }
   }
}
