package intent.zeroday.setting;

import intent.zeroday.module.Module;
import intent.zeroday.ui.anim.AnimationTimer;
import java.util.function.Supplier;

public class Setting {
   public transient boolean hasSupplier;
   public transient String nameText3;
   public transient Supplier<Boolean> supplier;
   public transient AnimationTimer animationTimer8;

   public Setting(Module module2, String nameText3, Supplier<Boolean> supplier2) {
      this.nameText3 = nameText3;
      this.supplier = supplier2;
      if (supplier2 != null) {
         this.animationTimer8 = new AnimationTimer();
      }

      if (module2 != null) {
         module2.updateSetting(this);
      }
   }

   public String getMode() {
      return this.nameText3;
   }

   public boolean isActive3() {
      

      Supplier supplier3 = this.supplier;
      Setting setting2 = this;
      Setting setting3 = setting2;
      if (supplier3 != null) {
         boolean supplier = this.supplier.get();
         Setting setting4 = setting2;
         setting3 = setting4;
         if (!supplier) {
            return setting4.hasSupplier = false;
         }
      }

      return setting3.hasSupplier = true;
   }

   public boolean isHasSupplier() {
      return this.hasSupplier;
   }

   public Setting(Module module3, String nameText3) {
      
      this.nameText3 = nameText3;
      
      Module module4 = module3;
      if (module3 == null) {
            return;
         }

         module4 = module3;

      module4.updateSetting(this);
   }
}
