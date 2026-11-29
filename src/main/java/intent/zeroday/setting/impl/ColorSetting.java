package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.util.render.Render2DUtil;
import java.awt.Color;
import java.util.function.Supplier;

public final class ColorSetting extends Setting {
   public transient int count;
   public transient float factor;
   public transient boolean active;
   public transient boolean active2;
   public transient boolean active3;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   public transient AnimationTimer animationTimer2 = new AnimationTimer();
   public transient float factor2;
   public transient float factor3;
   public transient float factor4;
   public transient boolean active4;

   public void setCount(int count) {
      this.count = count;
   }

   public ColorSetting(String str, int value, Module module2) {
      this(str, value, module2, null);
   }

   public void setColor(int count) {
      this.count = count;
      float[] floatValArr = Color.RGBtoHSB(count >> 16 & 0xFF, count >> 8 & 0xFF, count & 0xFF, null);
      this.setFactor2(floatValArr[2]);
      this.setFactor3(floatValArr[1]);
      this.setFactor4(floatValArr[0]);
      this.setFactor((count >> 24 & 0xFF) / 255.0F);
   }

   public float getFactor() {
      return this.factor;
   }

   public float getFactor3() {
      return this.factor3;
   }

   public float getFactor2() {
      return this.factor2;
   }

   public void setFactor4(float factor4) {
      this.factor4 = factor4;
   }

   public void setFactor2(float factor2) {
      this.factor2 = factor2;
   }

   public ColorSetting(String nameText3, int count, Module module3, Supplier<Boolean> supplier) {
      super(module3, nameText3, supplier);
      this.nameText3 = nameText3;
      this.count = count;
      this.setColor(count);
   }

   public int getColor() {
      return this.count;
   }

   public float getFactor4() {
      return this.factor4;
   }

   public void setFactor(float factor) {
      this.factor = factor;
   }

   public void setFactor3(float factor3) {
      this.factor3 = factor3;
   }

   public void renderAngle(float left, float top, float right, float bottom) {
      this.setColor(Render2DUtil.transformIndex3(new Color(left, top, right).getRGB(), bottom));
   }
}
