package intent.zeroday.ui.component;

import java.util.Arrays;

public final class GuiZeroMotionHelper extends GuiZeroClientUtil {
   public double getDistance() {
      return this.entries.get(1);
   }

   public void updateDouble(Double doubleVal) {
      this.entries.set(1, doubleVal);
   }

   public double getDistance2() {
      return this.entries.get(2);
   }

   public double getDistance3() {
      return this.entries.get(0);
   }

   public void updateDouble2(Double doubleVal2) {
      this.entries.set(0, doubleVal2);
   }

   public void updateDouble3(Double doubleVal3) {
      this.entries.set(2, doubleVal3);
   }

   public GuiZeroMotionHelper(double posX, double posY, double posZ, GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.entries = Arrays.asList(0.0, 0.0, 0.0);
      this.updateDouble2(posX);
      this.updateDouble(posY);
      this.updateDouble3(posZ);
      this.setLabelText("Motion");
      this.setLabelText2("Set Player motion in three dimensions.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }
}
