package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.component.GuiCustomGuiCustom;

public final class CustomSky extends Module {
   public transient NumberSetting verticalJustifySetting;
   public transient NumberSetting opacitySetting;
   public transient NumberSetting horizontalJustifySetting;
   public transient BooleanSetting invertJustifySetting;
   public transient NumberSetting resolutionSetting;
   public transient ModeSetting manualSetting;
   public static boolean activeState = false;

   private Boolean getBoolean() {
      return this.manualSetting.is("Manual");
   }

   public CustomSky() {
      super("CustomSky", "Customize the sky with videos, images and more.", 0, -597760, Category.RENDER);
      
      
      
      this.opacitySetting = new NumberSetting("Opacity", 40.0, 0.0, 100.0, 1.0, "%", this);
      this.manualSetting = new ModeSetting("Justify Mode", this, "Rotation", "Manual");
      this.invertJustifySetting = new BooleanSetting("Invert Justify", false, this, this::getBoolean3);
      this.horizontalJustifySetting = new NumberSetting(
         "Horizontal Justify", 50.0, 0.0, 100.0, 1.0, "%", this, this::getBoolean2
      );
      this.verticalJustifySetting = new NumberSetting("Vertical Justify", 50.0, 0.0, 100.0, 1.0, "%", this, this::getBoolean);
      this.resolutionSetting = new NumberSetting("Resolution", 1.0, 1.0, 2.0, 1.0, "x", this);
      this.active12 = true;
      this.updateState13();
   }

   @Override
   public void onDisable() {
      GuiCustomGuiCustom.guiCustomGuiCustom.updateState2();
   }

   @Override
   public void onEnable() {
      GuiCustomGuiCustom.guiCustomGuiCustom.expanded2 = true;
   }

   private Boolean getBoolean2() {
      return this.manualSetting.is("Manual");
   }

   private Boolean getBoolean3() {
      return this.manualSetting.is("Rotation");
   }
}
