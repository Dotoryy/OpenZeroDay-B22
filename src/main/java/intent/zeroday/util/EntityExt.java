package intent.zeroday.util;
import intent.zeroday.ui.component.GuiZeroClientUtil;
import intent.zeroday.ui.component.GuiZeroMinecraftHelper;


import java.util.Arrays;

public final class EntityExt extends GuiZeroClientUtil {
   public void updateDouble(Double doubleVal) {
      this.entries.set(0, doubleVal);
   }

   public double getDistance() {
      return this.entries.get(0);
   }

   public void updateDouble2(Double doubleVal2) {
      this.entries.set(1, doubleVal2);
   }

   public double getDistance2() {
      return this.entries.get(1);
   }

   public EntityExt(double amountD, double amountD2, GuiZeroMinecraftHelper... guiZeroMinecraftHelperArr) {
      super();
      
      this.entries = Arrays.asList(0.0, 0.0);
      this.updateDouble(amountD);
      this.updateDouble2(amountD2);
      this.setLabelText("Rotation");
      this.setLabelText2("Rotate Player head, client or server side.");
      this.copyOnWriteArrayList.addAll(Arrays.asList(guiZeroMinecraftHelperArr));
   }
}
