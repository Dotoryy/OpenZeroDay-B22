package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import java.util.function.Supplier;

public final class KeybindSetting extends Setting {
   public transient boolean active;
   
   public transient AnimationTimer keybindAnimationTimer;
   public transient AnimationTimer animationTimer;
   transient int count;

   public boolean isActive() {
      return this.active;
   }

   public void resetState() {
      this.count = 0;
   }

   

   public void resetState2() {
      
      boolean active = this.active;
      active = !this.active;

      this.active = active;
   }

   public KeybindSetting(int count, Module module2, Supplier supplier) {
      super(module2, "Keybind", supplier);
      
      this.keybindAnimationTimer = new AnimationTimer();
      this.animationTimer = new AnimationTimer();
      this.count = count;
   }

   public int getCount() {
      return this.count;
   }

   public void setCount(int count) {
      this.count = count;
   }

   public KeybindSetting(int value, Module module3) {
      this(value, module3, null);
      
      
   }

   

   public boolean canAcceptIndex(int value) {
      
      int count = this.count;
      if (this.count == value) {
            return true;
         }

         count = 0;

      return (((count) & 1) != 0);
   }
}
