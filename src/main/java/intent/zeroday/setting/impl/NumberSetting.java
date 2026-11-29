package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.function.Supplier;

public final class NumberSetting extends Setting {
   private transient double coordVal;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   private transient double coordVal2;
   public transient AnimationTimer animationTimer2;
   private transient double coordVal3;
   private transient String nameText;
   public transient AnimationTimer animationTimer3 = new AnimationTimer();
   public transient String nameText2;
   public transient double coordVal4;

   public NumberSetting(String nameText, double coordVal4, double coordVal2, double coordVal, double coordVal3, String nameText2, Module module2, Supplier<Boolean> supplier) {
      super(module2, nameText, supplier);
      this.animationTimer2 = new AnimationTimer();
      this.nameText = nameText;
      this.coordVal4 = coordVal4;
      this.coordVal = coordVal;
      this.coordVal2 = coordVal2;
      this.coordVal3 = coordVal3;
      this.nameText2 = nameText2;
      this.animationTimer3.interpolate((float)this.getValue(), 1.5F);
   }

   public NumberSetting(String str, double amountD, double amountD2, double amountD3, double amountD4, String str2, Module module3) {
      this(str, amountD, amountD2, amountD3, amountD4, str2, module3, null);
   }

   public void setCoordVal(double coordVal) {
      this.coordVal = coordVal;
   }

   @Override
   public String toString() {
      return String.valueOf(this.coordVal4);
   }

   public double getIncrement() {
      return this.coordVal3;
   }

   public double getValue() {
      return transformDistance2(this.coordVal4, 2);
   }

   public double getMax() {
      return this.coordVal;
   }

   public void updateState() {
      
      NumberSetting numberSetting = this;
      if (!(transformDistance2(this.coordVal4, 2) > this.coordVal2)) {
            return;
         }

         numberSetting = this;

      numberSetting.coordVal4 = numberSetting.coordVal4 - this.coordVal3;
   }

   public void setCoordVal2(double coordVal2) {
      this.coordVal2 = coordVal2;
   }

   public static final double transformDistance(double posX, double posY, double posZ) {
      posX = Math.max(posY, posX);
      return Math.min(posZ, posX);
   }

   public void updateState2() {
      
      NumberSetting numberSetting2 = this;
      if (!(transformDistance2(this.coordVal4, 2) < this.coordVal)) {
            return;
         }

         numberSetting2 = this;

      numberSetting2.coordVal4 = numberSetting2.coordVal4 + this.coordVal3;
   }

   public double getMin() {
      return this.coordVal2;
   }

   public static final double transformDistance2(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal = new BigDecimal(amountD);
      bigDecimal = bigDecimal.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal.doubleValue();
   }

   @Override
   public String getMode() {
      return this.nameText;
   }

   public NumberSetting(String str, double amountD, double amountD2, double amountD3, double amountD4, Module module4, Supplier<Boolean> supplier2) {
      this(str, amountD, amountD2, amountD3, amountD4, null, module4, supplier2);
   }

   public NumberSetting(String str, double amountD, double amountD2, double amountD3, double amountD4, Module module5) {
      this(str, amountD, amountD2, amountD3, amountD4, null, module5, null);
   }

   public void setValue(double coordVal4) {
      coordVal4 = transformDistance(coordVal4, this.coordVal2, this.coordVal);
      coordVal4 = Math.round(coordVal4 * ((1.0) / this.coordVal3)) / ((1.0) / this.coordVal3);
      this.coordVal4 = coordVal4;
   }
}
