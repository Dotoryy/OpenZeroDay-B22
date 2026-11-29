package intent.zeroday.util;

public final class Vec3dPoint {
   public transient double coordVal;
   public transient double coordVal2;
   public transient double coordVal3;

   public Vec3dPoint(double coordVal, double coordVal2, double coordVal3) {
      this.coordVal = coordVal;
      this.coordVal2 = coordVal2;
      this.coordVal3 = coordVal3;
   }

   public double getCoordVal() {
      return this.coordVal;
   }

   public void setCoordVal3(double coordVal3) {
      this.coordVal3 = coordVal3;
   }

   public void setCoordVal2(double coordVal2) {
      this.coordVal2 = coordVal2;
   }

   public void setCoordVal(double coordVal) {
      this.coordVal = coordVal;
   }

   public double getCoordVal3() {
      return this.coordVal3;
   }

   public double getCoordVal2() {
      return this.coordVal2;
   }
}
