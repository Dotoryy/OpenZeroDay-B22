package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroTimerHelper extends GuiZeroClientUtil {
   public void updateDouble(Double doubleVal) {
      this.entries.set(0, doubleVal);
   }

   public double getDistance() {
      return this.entries.get(0);
   }

   public GuiZeroTimerHelper(double amountD, GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.entries = Arrays.asList(0.0);
      this.updateDouble(amountD);
      this.setLabelText("Timer Speed");
      this.setLabelText2("Modify the speed of the game.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }
}
