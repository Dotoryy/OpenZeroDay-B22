package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroGroundHelper extends GuiZeroClientUtil {
   public GuiZeroGroundHelper(boolean enabled, GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.entries = Arrays.asList(0.0);
      this.updateFlag(enabled);
      this.setLabelText("Ground State");
      this.setLabelText2("Set Player OnGround state, client or server side.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }

   public boolean isActive() {
      
      double amountD;
      int value = (amountD = this.entries.get(0) - (0.0)) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      ;

      return (((value) & 1) != 0);
   }

   public void updateFlag(boolean enabled) {
      this.entries.set(0, enabled ? 1.0 : 0.0);
   }
}
