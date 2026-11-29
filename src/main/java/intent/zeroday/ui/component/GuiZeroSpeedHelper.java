package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroSpeedHelper extends GuiZeroClientUtil {
   public void updateDouble(Double doubleVal) {
      this.entries.set(0, doubleVal);
   }

   public GuiZeroSpeedHelper(double amountD, GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.entries = Arrays.asList(0.0);
      this.updateDouble(amountD);
      this.setLabelText("Speed");
      this.setLabelText2("Set Player movement speed.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }

   public double getDistance() {
      return this.entries.get(0);
   }
}
