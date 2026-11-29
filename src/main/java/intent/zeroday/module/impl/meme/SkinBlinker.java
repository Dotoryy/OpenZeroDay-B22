package intent.zeroday.module.impl.meme;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.BooleanSetting;
import intent.zeroday.setting.impl.ClampedNumberSetting;
import intent.zeroday.util.TimerUtil;
import java.util.Random;
import net.minecraft.entity.player.EnumPlayerModelParts;

public final class SkinBlinker extends Module {
   private transient TimerUtil constantlytogglethesecondlayerofyourskinTimerUtil;
   public transient BooleanSetting randomnessSetting;
   public transient BooleanSetting leftSleeveSetting;
   public transient boolean hasRandomValue;
   public transient BooleanSetting leftLegSetting;
   public transient boolean active;
   public transient BooleanSetting rightSleeveSetting;
   public transient BooleanSetting jacketSetting;
   public transient BooleanSetting rightLegSetting;
   public static boolean activeState = false;
   public transient ClampedNumberSetting msSetting;
   public transient BooleanSetting hatSetting;

   public SkinBlinker() {
      super("SkinBlinker", "Constantly toggle the second layer of your skin.", 0, -37376, Category.MEME);
      
      
      
      this.constantlytogglethesecondlayerofyourskinTimerUtil = new TimerUtil();
      this.hatSetting = new BooleanSetting("Hat", true, this);
      this.jacketSetting = new BooleanSetting("Jacket", true, this);
      this.leftLegSetting = new BooleanSetting("Left Leg", true, this);
      this.rightLegSetting = new BooleanSetting("Right Leg", true, this);
      this.leftSleeveSetting = new BooleanSetting("Left Sleeve", true, this);
      this.rightSleeveSetting = new BooleanSetting("Right Sleeve", true, this);
      this.randomnessSetting = new BooleanSetting("Randomness", true, this);
      this.msSetting = new ClampedNumberSetting("Delay", 500.0, 600.0, 100.0, 1000.0, 50.0, "ms", this);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      if (this.isEnabled()) {
         if (this.hasRandomValue && this.constantlytogglethesecondlayerofyourskinTimerUtil.hasTimeElapsed((long)this.msSetting.getRandomValue(), true) && activeState) {
            this.hasRandomValue = false;
            this.active = true;
            if (this.hatSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.HAT, true);
               this.resetState2();
            }

            if (this.jacketSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.JACKET, true);
               this.resetState2();
            }

            if (this.leftLegSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_PANTS_LEG, true);
               this.resetState2();
            }

            if (this.rightLegSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_PANTS_LEG, true);
               this.resetState2();
            }

            if (this.leftSleeveSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_SLEEVE, true);
               this.resetState2();
            }

            if (this.rightSleeveSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_SLEEVE, true);
               this.resetState2();
            }
         } else if (this.active && this.constantlytogglethesecondlayerofyourskinTimerUtil.hasTimeElapsed((long)this.msSetting.getRandomValue(), true) && activeState) {
            this.hasRandomValue = true;
            this.active = false;
            if (this.hatSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.HAT, false);
               this.resetState2();
            }

            if (this.jacketSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.JACKET, false);
               this.resetState2();
            }

            if (this.leftLegSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_PANTS_LEG, false);
               this.resetState2();
            }

            if (this.rightLegSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_PANTS_LEG, false);
               this.resetState2();
            }

            if (this.leftSleeveSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.LEFT_SLEEVE, false);
               this.resetState2();
            }

            if (this.rightSleeveSetting.isEnabled() && (!this.randomnessSetting.isEnabled() || new Random().nextBoolean())) {
               mc.gameSettings.setModelPartEnabled(EnumPlayerModelParts.RIGHT_SLEEVE, false);
               this.resetState2();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      activeState = false;
      this.hasRandomValue = false;
      this.active = false;
   }

   @Override
   public void onEnable() {
      activeState = true;
      this.hasRandomValue = true;
   }
}
