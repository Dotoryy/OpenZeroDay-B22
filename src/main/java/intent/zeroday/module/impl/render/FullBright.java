package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public final class FullBright extends Module {
   public transient BooleanSetting ambienceCtrlSetting;
   public static boolean hasThePlayer = false;
   public transient BooleanSetting antiBlindnessSetting;
   public transient BooleanSetting nightVisionSetting;

   public FullBright() {
      super("FullBright", "Brighten up the world.", 0, -597760, Category.RENDER);
      
      
      
      this.nightVisionSetting = new BooleanSetting("Night Vision", false, this);
      this.antiBlindnessSetting = new BooleanSetting("Anti Blindness", true, this);
      this.ambienceCtrlSetting = new BooleanSetting("Ambience Ctrl", true, this);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      
      if (this.isEnabled()) {
         this.setDisplayName("FullBright" + (!this.nightVisionSetting.isEnabled() && !this.antiBlindnessSetting.isEnabled() ? "" : " \u00a77Potion"));
         if (this.nightVisionSetting.isEnabled()) {
            if (!mc.thePlayer.isPotionActive(16)) {
               mc.thePlayer.addPotionEffect(new PotionEffect(Potion.nightVision.getId(), 16350, 0));
               mc.thePlayer.getActivePotionEffect(Potion.nightVision).setPotionDurationMax(true);
            }
         } else if (mc.thePlayer.isPotionActive(16)) {
            mc.thePlayer.removePotionEffect(16);
         }

         if (mc.thePlayer.isPotionActive(15) && this.antiBlindnessSetting.isEnabled()) {
            mc.thePlayer.removePotionEffect(15);
         }
      }
   }

   @Override
   public void onEnable() {
      hasThePlayer = true;
   }

   @Override
   public void onDisable() {
      
      if (this.nightVisionSetting.isEnabled()) {
         mc.thePlayer.removePotionEffect(16);
      }

      hasThePlayer = false;
   }
}
