package intent.zeroday.ui.component;

public final class HudMotionSample {
   public transient double coordVal;
   public transient boolean active;
   public transient double coordVal2;
   public transient double coordVal3;
   public transient double coordVal4;
   public transient double coordVal5;
   public transient double coordVal6;

   public void setCoordVal6(double coordVal6) {
      this.coordVal6 = coordVal6;
   }

   public double getCoordVal2() {
      return this.coordVal2;
   }

   public double getCoordVal() {
      return this.coordVal;
   }

   public void setCoordVal2(double coordVal2) {
      this.coordVal2 = coordVal2;
   }

   public double getCoordVal3() {
      return this.coordVal3;
   }

   public void setCoordVal(double coordVal) {
      this.coordVal = coordVal;
   }

   public void setCoordVal3(double coordVal3) {
      this.coordVal3 = coordVal3;
   }

   public HudMotionSample(double coordVal2, double coordVal3, double coordVal, double coordVal6) {
      this.coordVal2 = coordVal2;
      this.coordVal3 = coordVal3;
      this.coordVal = coordVal;
      this.coordVal6 = coordVal6;
   }

   public double getCoordVal6() {
      return this.coordVal6;
   }
}
