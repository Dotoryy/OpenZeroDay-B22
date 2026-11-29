package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import java.math.BigDecimal;
import java.math.RoundingMode;

public final class ToggleableNumberSetting extends Setting {
   private transient String nameText;
   private transient double coordVal;
   private transient double coordVal2;
   private transient boolean active;
   private transient double coordVal3;
   private transient double coordVal4;
   private transient String nameText2;

   public static final double transformDistance(double posX, double posY, double posZ) {
      posX = Math.max(posY, posX);
      return Math.min(posZ, posX);
   }

   public void updateDistance(double coordVal2) {
      coordVal2 = transformDistance(coordVal2, this.coordVal3, this.coordVal4);
      coordVal2 = Math.round(coordVal2 * ((1.0) / this.coordVal)) / ((1.0) / this.coordVal);
      this.coordVal2 = coordVal2;
   }

   public void setCoordVal4(double coordVal4) {
      this.coordVal4 = coordVal4;
   }

   public void setActive(boolean active) {
      this.active = active;
   }

   public double getCoordVal() {
      return this.coordVal;
   }

   public String getNameText2() {
      return this.nameText2;
   }

   public void updateState() {
      
      ToggleableNumberSetting toggleableNumberSetting = this;
      if (!(transformDistance2(this.coordVal2, 2) < this.coordVal4)) {
            return;
         }

         toggleableNumberSetting = this;

      toggleableNumberSetting.coordVal2 = toggleableNumberSetting.coordVal2 + this.coordVal;
   }

   public double getCoordVal3() {
      return this.coordVal3;
   }

   public void resetState() {
      
      boolean active = this.active;
      active = !this.active;

      this.active = active;
   }

   @Override
   public String getMode() {
      return this.nameText;
   }

   public boolean isActive() {
      return this.active;
   }

   public boolean isActive2() {
      return this.active;
   }

   public void updateState2() {
      
      ToggleableNumberSetting toggleableNumberSetting2 = this;
      if (!(transformDistance2(this.coordVal2, 2) > this.coordVal3)) {
            return;
         }

         toggleableNumberSetting2 = this;

      toggleableNumberSetting2.coordVal2 = toggleableNumberSetting2.coordVal2 - this.coordVal;
   }

   public ToggleableNumberSetting(String nameText, String nameText2, boolean active, double coordVal2, double coordVal3, double coordVal4, double coordVal, Module module2) {
      super(module2, nameText);
      this.nameText = nameText;
      this.nameText2 = nameText2;
      this.active = active;
      this.coordVal2 = coordVal2;
      this.coordVal4 = coordVal4;
      this.coordVal3 = coordVal3;
      this.coordVal = coordVal;
   }

   public double getCoordVal4() {
      return this.coordVal4;
   }

   public double getDistance() {
      return transformDistance2(this.coordVal2, 2);
   }

   public static final double transformDistance2(double amountD, int value) {
      if (value < 0) {
         throw new IllegalArgumentException();
      }

      BigDecimal bigDecimal = new BigDecimal(amountD);
      bigDecimal = bigDecimal.setScale(value, RoundingMode.HALF_UP);
      return bigDecimal.doubleValue();
   }
}
