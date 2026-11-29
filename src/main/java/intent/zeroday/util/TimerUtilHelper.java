package intent.zeroday.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public final class TimerUtilHelper {
   public transient TimerUtil timerUtil;
   public transient long random2;
   public transient double minecraft;
   public transient int random3;
   public transient Vec3dPoint vec3dPoint;
   public transient Random random;
   public transient List<Vec3dPoint> entries = new ArrayList<>();

   public void updateState() {
      this.random3 = this.random.nextInt(5) - 2;
      if (this.entries.size() >= 3) {
         for (int idx = 0; idx < Math.max(1, this.random.nextInt(3)); idx++) {
            this.entries.remove(this.random.nextBoolean() ? this.entries.size() - 1 : 0);
         }
      }
   }

   public void updateState2() {
      if (this.timerUtil.hasTimeElapsed(this.random2, true)) {
         this.random2 = this.random.nextInt(200);
         this.updateState3();
      }
   }

   public Vec3dPoint getVec3dPoint() {
      this.updateState2();
      new ScaledResolution(Minecraft.getMinecraft());
      
      Collections.sort(this.entries, new ComparatorHelper());
      ArrayList list = new ArrayList();

      for (Vec3dPoint vec3dPoint : this.entries) {
         for (Vec3dPoint vec3dPoint2 : this.entries) {
            if (vec3dPoint2.coordVal >= vec3dPoint.coordVal && vec3dPoint2.coordVal2 <= vec3dPoint.coordVal2 && vec3dPoint2 != vec3dPoint
               || vec3dPoint2.coordVal2 - vec3dPoint2.coordVal < 15.0
               || vec3dPoint2.coordVal <= vec3dPoint.coordVal2 && vec3dPoint != vec3dPoint2) {
               list.add(vec3dPoint2);
            }
         }
      }

      for (Vec3dPoint vec3dPoint3 : (java.lang.Iterable<intent.zeroday.util.Vec3dPoint>) (java.lang.Iterable<?>) (list)) {
         this.entries.remove(vec3dPoint3);
      }

      Iterator iter = this.entries.iterator();
      if (iter.hasNext()) {
         Vec3dPoint vec3dPoint4 = (Vec3dPoint)iter.next();
         this.minecraft = vec3dPoint4.coordVal3;
         this.vec3dPoint = vec3dPoint4;
         return vec3dPoint4;
      } else {
         return this.vec3dPoint;
      }
   }

   public void updateState3() {
      this.updateState();
      double maxVal = Math.max(this.random.nextInt(254), 10);
      double minVal = Math.min(254.0, maxVal + Math.max(this.random.nextInt(127), 10));
      double amountD = this.random.nextInt(80) - 40;
      this.entries.add(new Vec3dPoint(maxVal, minVal, amountD));
   }

   public TimerUtilHelper() {
      this.timerUtil = new TimerUtil();
      this.random = new Random();
   }
}
