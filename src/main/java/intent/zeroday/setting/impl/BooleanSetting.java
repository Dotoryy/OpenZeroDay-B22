package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import java.util.function.Supplier;

public final class BooleanSetting extends Setting {
   private transient String nameText;
   public transient Runnable runnable;
   public transient AnimationTimer animationTimer;
   public transient boolean active;
   public transient AnimationTimer animationTimer2 = new AnimationTimer();

   public boolean isActive() {
      return this.active;
   }

   public void toggle() {
      boolean active = this.active;
         BooleanSetting booleanSetting = this;
         booleanSetting.active = !active;
         Runnable runnable2 = this.runnable;
         if (runnable2 != null) {
            this.runnable.run();
         }
   }

   public void setEnabled(boolean active) {
      this.active = active;
   }

   @Override
   public String toString() {
      return String.valueOf(this.active);
   }

   @Override
   public String getMode() {
      return this.nameText;
   }

   public BooleanSetting(String nameText, boolean active, Module module2, Supplier<Boolean> supplier) {
      super(module2, nameText, supplier);
      this.animationTimer = new AnimationTimer();
      this.nameText = nameText;
      this.active = active;
      this.animationTimer.interpolate(this.isActive() ? 1 : 0, 2.0F);
   }

   public BooleanSetting(String str, boolean enabled, Module module3) {
      this(str, enabled, module3, null);
   }

   public boolean isEnabled() {
      return this.active;
   }

   public BooleanSetting(String str, boolean enabled, Module module4, Supplier<Boolean> supplier2, Runnable runnable3) {
      this(str, enabled, module4, supplier2);
      this.runnable = runnable3;
   }
}
