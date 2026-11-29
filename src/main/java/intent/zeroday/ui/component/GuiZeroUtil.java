package intent.zeroday.ui.component;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class GuiZeroUtil {
   private GuiZeroUtil() {
   }

   public static final double transformDistance(double amountD, int value) {
      return new BigDecimal(amountD).setScale(value, RoundingMode.HALF_EVEN).doubleValue();
   }

   public static final float transformAngle(float amountF, int value) {
      return new BigDecimal(amountF).setScale(value, RoundingMode.HALF_EVEN).floatValue();
   }
}
