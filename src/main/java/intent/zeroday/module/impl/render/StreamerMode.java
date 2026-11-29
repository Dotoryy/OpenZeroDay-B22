package intent.zeroday.module.impl.render;

import intent.zeroday.ZeroDayClient;
import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.setting.impl.StringSetting;

public final class StreamerMode extends Module {
   public transient BooleanSetting scoreboardSetting;
   public transient BooleanSetting hideHentaiSetting;
   public transient ModeSetting allSetting;
   public transient BooleanSetting skinSpoofSetting;
   public transient StringSetting planckeSetting;
   public static boolean activeState = false;

   public static final StringSetting getStringSetting() {
      return ZeroDayClient.computeObjectFromClass(StreamerMode.class).planckeSetting;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public StreamerMode() {
      super("StreamerMode", "Hide identifiable, sensitive or NSFW content on screen.", 0, -597760, Category.RENDER);
      
      
      
      
      this.allSetting = new ModeSetting("Protecting", this, "Self", "All");
      this.scoreboardSetting = new BooleanSetting("Scoreboard", true, this);
      this.skinSpoofSetting = new BooleanSetting("Skin Spoof", false, this);
      this.hideHentaiSetting = new BooleanSetting("Hide Hentai", true, this);
      this.planckeSetting = new StringSetting("Fake Name", "Plancke", this);
      this.updateState13();
   }
}
