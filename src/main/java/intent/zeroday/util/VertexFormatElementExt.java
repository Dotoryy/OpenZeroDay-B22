package intent.zeroday.util;
import intent.zeroday.ui.component.GuiZeroClientUtil;
import intent.zeroday.ui.component.GuiZeroMinecraftHelper;


import java.util.Arrays;

public final class VertexFormatElementExt extends GuiZeroClientUtil {
   public double getDistance() {
      return this.entries.get(0);
   }

   public void updateDouble(Double doubleVal) {
      this.entries.set(2, doubleVal);
   }

   public void updateDouble2(Double doubleVal2) {
      this.entries.set(1, doubleVal2);
   }

   public void updateDouble3(Double doubleVal3) {
      this.entries.set(0, doubleVal3);
   }

   public VertexFormatElementExt(double posX, double posY, double posZ, GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.entries = Arrays.asList(0.0, 0.0, 0.0);
      this.updateDouble3(posX);
      this.updateDouble2(posY);
      this.updateDouble(posZ);
      this.setLabelText("Position");
      this.setLabelText2("Move Player to a position relative to current position.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }

   public double getDistance2() {
      return this.entries.get(1);
   }

   public double getDistance3() {
      return this.entries.get(2);
   }
}
