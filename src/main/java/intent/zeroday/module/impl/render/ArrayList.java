package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;

public final class ArrayList extends Module {
   public static boolean activeState = false;
   public transient ModeSetting sigmaSetting;
   public transient BooleanSetting arraylistBoxesSetting;
   public transient ModeSetting offSetting;
   public transient BooleanSetting arrayWaveSetting;
   public transient ModeSetting candySetting;

   public ArrayList() {
      super("ArrayList", "Renders the list of enabled modules.", 0, -597760, Category.RENDER);
      
      
      
      this.sigmaSetting = new ModeSetting("Theme", this, "ZeroDay", "Jello", "Flux", "Astolfo", "Sigma");
      this.candySetting = new ModeSetting("Array", this, this::getBoolean3, "Rainbow", "Solid", "Category", "German", "Chill", "Candy");
      this.arraylistBoxesSetting = new BooleanSetting("Arraylist Boxes", true, this, this::getBoolean4);
      this.offSetting = new ModeSetting("Background", this, this::getBoolean, "On", "Chill", "Off");
      this.arrayWaveSetting = new BooleanSetting("Array Wave", false, this, this::getBoolean2);
      this.updateState13();
   }

   private Boolean getBoolean() {
      return this.sigmaSetting.is("ZeroDay");
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      this.toggle();
   }

   private Boolean getBoolean2() {
      return this.sigmaSetting.is("ZeroDay");
   }

   private Boolean getBoolean3() {
      return this.sigmaSetting.is("ZeroDay");
   }

   private Boolean getBoolean4() {
      return this.sigmaSetting.is("ZeroDay");
   }
}
