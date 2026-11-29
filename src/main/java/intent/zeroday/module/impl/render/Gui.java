package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ColorSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.setting.impl.StringSetting;
import java.awt.Color;

public final class Gui extends Module {
   public transient ModeSetting chillSetting;
   public transient ModeSetting fluxSetting;
   public static boolean activeState;
   public transient StringSetting zeroDaySetting;
   public transient NumberSetting logoOpacitySetting;
   public transient ModeSetting offSetting;
   public transient BooleanSetting hudBlurSetting;
   
   public transient ModeSetting astolfodaySetting;
   public transient ColorSetting customColorSetting;
   
   public transient BooleanSetting showGUISetting;
   public transient BooleanSetting lagAnimationsSetting;
   public transient ModeSetting defaultSetting;
   public transient ModeSetting oldImageSetting;
   public transient ModeSetting pushSetting;
   public transient BooleanSetting menuHueSetting;
   

   public int resolveIndex(float amountF) {
      return this.customColorSetting.getColor();
   }

   @Override
   public void onEnable() {
      
      activeState = true;
      this.toggle();
   }

   

   public void updateIndex(int value) {
      
      this.customColorSetting.setColor(value);
      this.chillSetting.canAcceptString("Custom");
   }

   public void handleAngle(float amountF, float amountF2, float amountF3) {
      this.customColorSetting.renderAngle(amountF, amountF2, amountF3, 1.0F);
   }

   static {
      activeState = false;
   }




   public Gui() {
      super("Gui", "Renders the on-screen GUI.", 0, -597760, Category.RENDER);
      
      
      
      
      this.zeroDaySetting = new StringSetting("Client Name", "ZeroDay", this);
      this.pushSetting = new ModeSetting("Block", "Exhibition", this, "ZeroDay", "Exhibition", "Flux", "Push", "1.8");
      this.fluxSetting = new ModeSetting("Hit", "1.8", this, "Flux", "1.8");
      this.oldImageSetting = new ModeSetting("Logo", "Image", this, "Text", "Image", "Old Image");
      this.logoOpacitySetting = new NumberSetting("Logo Opacity", 100.0, 30.0, 100.0, 10.0, "%", this, this::getBoolean2);
      this.menuHueSetting = new BooleanSetting("Menu Hue", true, null);
      this.showGUISetting = new BooleanSetting("Show GUI", true, this);
      this.lagAnimationsSetting = new BooleanSetting("LagAnimations", true, this);
      this.hudBlurSetting = new BooleanSetting("Hud Blur", true, this);
      this.astolfodaySetting = new ModeSetting("Theme", this, "ZeroDay", "Jello", "Flux", "Astolfo", "Sigma", "Astolfoday");
      this.offSetting = new ModeSetting("TabGui", "Lowkey", this, "On", "Lowkey", "Off");
      this.defaultSetting = new ModeSetting("Font", this, "Custom", "Default");
      this.chillSetting = new ModeSetting("Color", "Chill", this, "Custom", "Rainbow", "Chill");
      this.customColorSetting = new ColorSetting("Custom Color", new Color(153, 255, 0, 255).getRGB(), this, this::getBoolean);
      this.updateState13();
   }

   

   @Override
   public void onDisable() {
      activeState = false;
   }

   public void handleIndex(int posX, int posY, int posZ) {
      this.customColorSetting.renderAngle(posX / 255.0F, posY / 255.0F, posZ / 255.0F, 1.0F);
   }

   private Boolean getBoolean() {
      return this.chillSetting.is("Custom");
   }

   public void updateIndex2(int value) {
      this.customColorSetting.setColor(value);
   }

   private Boolean getBoolean2() {
      

      boolean enabled = this.oldImageSetting.is("Image");
      if (!enabled) {
         boolean enabled2 = this.oldImageSetting.is("Old Image");
         if (!enabled2) {
            return false;
         }
      }

      return true;
   }
}
