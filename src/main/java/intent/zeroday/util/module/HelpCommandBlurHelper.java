package intent.zeroday.util.module;

import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.StringSetting;

public final class HelpCommandBlurHelper {
   public transient BooleanSetting imgurUploadBooleanSetting;
   public transient StringSetting prefixStringSetting;
   public transient ModeSetting zerodayModeSetting;
   public transient BooleanSetting animationsBooleanSetting;
   public transient ModeSetting espModeSetting;
   public transient ModeSetting zerodayModeSetting2;
   public transient BooleanSetting blurBooleanSetting;
   public transient StringSetting controllerStringSetting;
   public transient BooleanSetting mainMenuBooleanSetting;
   public transient ModeSetting masterModeSetting;
   public transient ModeSetting zerodayModeSetting3;

   public HelpCommandBlurHelper() {
      
      
      this.zerodayModeSetting2 = new ModeSetting("Bow", null, "1.8", "ZeroDay");
      this.zerodayModeSetting3 = new ModeSetting("Eat", null, "1.8", "ZeroDay");
      this.blurBooleanSetting = new BooleanSetting("Blur", true, null);
      this.animationsBooleanSetting = new BooleanSetting("Animations", true, null);
      this.controllerStringSetting = new StringSetting("Controller", "", null);
      this.masterModeSetting = new ModeSetting("ControlStatus", null, "Worker", "Master");
      this.prefixStringSetting = new StringSetting("Prefix", ".", null);
      this.imgurUploadBooleanSetting = new BooleanSetting("Imgur Upload", true, null);
      this.mainMenuBooleanSetting = new BooleanSetting("Main Menu Mute", true, null);
      this.zerodayModeSetting = new ModeSetting("Hurt", null, "1.8", "ZeroDay");
      this.espModeSetting = new ModeSetting("Hightlight", null, "Vanilla", "ESP");
   }
}
