package intent.zeroday.util.module;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public final class ScaffoldUtil {
   public static final float resolveAngle(double amountD, double amountD2) {
      try {
         return (float)(SecureRandom.getInstanceStrong().nextDouble() * (amountD - amountD2) + amountD2);
      } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
         noSuchAlgorithmException.printStackTrace();
         return (float)(new SecureRandom().nextDouble() * (amountD - amountD2) + amountD2);
      }
   }
}
