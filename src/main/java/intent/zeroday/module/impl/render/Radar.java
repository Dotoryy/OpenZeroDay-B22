package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;

public final class Radar extends Module {
   public transient NumberSetting numberSetting;
   public transient ModeSetting redSetting;
   public static int count;
   public transient ModeSetting shortSetting;
   public transient NumberSetting numberSetting2;
   public static boolean activeState;
   public transient BooleanSetting edgeFadeSetting;
   public static int count2;
   public static int count3;
   public static int count4;
   public static boolean activeState2;
   public transient BooleanSetting scannerSetting;
   public transient NumberSetting speedSetting;
   public transient BooleanSetting ringsSetting;

   @Override
   public void onEnable() {
      activeState = true;
   }

   public Radar() {
      super("Radar", "Show nearby players.", 0, -597760, Category.RENDER);
      
      
      
      this.scannerSetting = new BooleanSetting("Scanner", true, this);
      this.edgeFadeSetting = new BooleanSetting("Edge Fade", true, this);
      this.ringsSetting = new BooleanSetting("Rings", true, this);
      this.redSetting = new ModeSetting("Color", this, "Green", "Red");
      this.shortSetting = new ModeSetting("Range", this, "Long", "Short");
      this.numberSetting = new NumberSetting("X", 100.0, 1.0, 1000.0, 0.5, this);
      this.numberSetting2 = new NumberSetting("Y", 10.0, 1.0, 1000.0, 0.5, this);
      this.speedSetting = new NumberSetting("Speed", 1.0, 0.25, 4.0, 0.25, this);
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
