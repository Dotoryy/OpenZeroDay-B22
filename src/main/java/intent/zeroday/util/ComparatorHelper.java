package intent.zeroday.util;

import java.util.Comparator;

public final class ComparatorHelper implements Comparator {
   public int resolveIndex(Vec3dPoint vec3dPoint, Vec3dPoint vec3dPoint2) {
      

      double amountD;
      int value = (amountD = vec3dPoint.coordVal - vec3dPoint2.coordVal) == 0.0 ? 0 : (amountD < 0.0 ? -1 : 1);
      if (value < 0) {
         return 1;
      }

      double amountD2;
      int value2 = (amountD2 = vec3dPoint.coordVal - vec3dPoint2.coordVal) == 0.0 ? 0 : (amountD2 < 0.0 ? -1 : 1);
      return value2 > 0 ? -1 : 0;
   }

   @Override
   public int compare(Object target, Object target2) {
      return this.resolveIndex((Vec3dPoint)target, (Vec3dPoint)target2);
   }
}
