package intent.zeroday.module.impl.zerodays;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.NumberSetting;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public final class FastBreak extends Module {
   public static boolean activeState = false;
   public transient NumberSetting multiplierSetting;

   @Override
   public void onDisable() {
      
      activeState = false;
      mc.thePlayer.removePotionEffect(Potion.digSpeed.getId());
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   public FastBreak() {
      super("FastBreak", "Break blocks faster than normal.", 0, -16640, Category.ZERODAYS);
      
      
      
      this.multiplierSetting = new NumberSetting("Multiplier", 1.0, 1.0, 10.0, 1.0, this);
      this.updateModuleStateTypeArray(Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void updateState() {
      
      
      boolean enabled = this.isEnabled();
      if (!enabled) {
            return;
         }

         mc.thePlayer.addPotionEffect(new PotionEffect(Potion.digSpeed.getId(), 100, (int)this.multiplierSetting.getValue()));
         enabled = mc.gameSettings.keyBindAttack.isKeyDown();

      if (enabled) {
         this.resetState2();
      }
   }
}
