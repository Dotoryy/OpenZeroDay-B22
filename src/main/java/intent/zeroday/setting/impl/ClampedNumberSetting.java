package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.util.module.ScaffoldUtil;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.Supplier;

public final class ClampedNumberSetting extends Setting {
   public transient double coordVal;
   public transient AnimationTimer animationTimer;
   public transient boolean active;
   private transient double coordVal2;
   public transient AnimationTimer animationTimer2;
   public transient AnimationTimer animationTimer3;
   private transient String nameText;
   public transient AnimationTimer animationTimer4;
   public transient AnimationTimer animationTimer5;
   public transient boolean active2;
   public transient double coordVal3;
   private transient double coordVal4;
   public transient String nameText2;
   public transient AnimationTimer animationTimer6;
   private transient double coordVal5;
   public transient AnimationTimer animationTimer7 = new AnimationTimer();

   public void updateDistance(double coordVal3) {
      coordVal3 = transformDistance(coordVal3, this.coordVal2, this.coordVal4);
      
      coordVal3 = Math.round(coordVal3 * ((1.0) / this.coordVal5)) / ((1.0) / this.coordVal5);
      
      if (coordVal3 < this.coordVal3) {
            this.coordVal3 = coordVal3;
         }

         this.coordVal = coordVal3;
   }

   public ClampedNumberSetting(String str, double amountD, double amountD2, double amountD3, double amountD4, double amountD5, Module module2, Supplier<Boolean> supplier) {
      this(str, amountD, amountD2, amountD3, amountD4, amountD5, null, module2, supplier);
   }

   @Override
   public String getMode() {
      return this.nameText;
   }

   public double getCoordVal5() {
      return this.coordVal5;
   }

   public double getMaxValue() {
      return this.coordVal5 == 1.0 ? (int)this.coordVal : transformDistance2(this.coordVal, 2);
   }

   public static final double transformDistance(double posX, double posY, double posZ) {
      posX = Math.max(posY, posX);
      return Math.min(posZ, posX);
   }

   public double getMinValue() {
      return this.coordVal5 == 1.0 ? (int)this.coordVal3 : transformDistance2(this.coordVal3, 2);
   }

   public double getCoordVal2() {
      return this.coordVal2;
   }

   public ClampedNumberSetting(String str, double amountD, double amountD2, double amountD3, double amountD4, double amountD5, Module module3) {
      this(str, amountD, amountD2, amountD3, amountD4, amountD5, null, module3, null);
   }

   public void setCoordVal4(double coordVal4) {
      this.coordVal4 = coordVal4;
   }

   public static final double transformDistance2(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal = new BigDecimal(amountD);
      bigDecimal = bigDecimal.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal.doubleValue();
   }

   public void updateDistance2(double coordVal) {
      
      coordVal = transformDistance(coordVal, this.coordVal2, this.coordVal4);
      
      coordVal = Math.round(coordVal * ((1.0) / this.coordVal5)) / ((1.0) / this.coordVal5);
      if (coordVal > this.coordVal) {
            this.coordVal = coordVal;
         }

         this.coordVal3 = coordVal;
   }

   public void updateState() {
      if (transformDistance2(this.coordVal, 2) < this.coordVal4) {
         this.coordVal = this.coordVal + this.coordVal5;
      }
   }

   public void updateState2() {
      
      ClampedNumberSetting clampedNumberSetting = this;
      if (!(transformDistance2(this.coordVal, 2) > this.coordVal2)) {
            return;
         }

         clampedNumberSetting = this;

      clampedNumberSetting.coordVal = clampedNumberSetting.coordVal - this.coordVal5;
   }

   public void updateState3() {
      if (transformDistance2(this.coordVal3, 2) < this.coordVal4) {
         this.coordVal3 = this.coordVal3 + this.coordVal5;
      }
   }

   public ClampedNumberSetting(
      String nameText, double coordVal3, double coordVal, double coordVal2, double coordVal4, double coordVal5, String nameText2, Module module4, Supplier<Boolean> supplier2
   ) {
      super(module4, nameText, supplier2);
      this.animationTimer5 = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
      this.animationTimer3 = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.animationTimer4 = new AnimationTimer();
      this.animationTimer6 = new AnimationTimer();
      this.nameText = nameText;
      this.coordVal3 = coordVal3;
      this.coordVal = coordVal;
      this.coordVal4 = coordVal4;
      this.coordVal2 = coordVal2;
      this.coordVal5 = coordVal5;
      this.nameText2 = nameText2;
      this.animationTimer3.interpolate((float)this.getRandomValue(), 1.5F);
   }

   @Override
   public String toString() {
      return this.coordVal3 + "-" + this.coordVal;
   }

   public double getCoordVal4() {
      return this.coordVal4;
   }

   public void updateState4() {
      if (transformDistance2(this.coordVal3, 2) > this.coordVal2) {
         this.coordVal3 = this.coordVal3 - this.coordVal5;
      }
   }

   public double getRandomValue() {
      return ScaffoldUtil.resolveAngle(this.getMinValue(), this.getMaxValue());
   }

   public ClampedNumberSetting(String str, double amountD, double amountD2, double amountD3, double amountD4, double amountD5, String str2, Module module5) {
      this(str, amountD, amountD2, amountD3, amountD4, amountD5, str2, module5, null);
   }
}
