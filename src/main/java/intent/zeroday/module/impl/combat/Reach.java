package intent.zeroday.module.impl.combat;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.module.Module$StateType;
import intent.zeroday.setting.impl.NumberSetting;
import intent.zeroday.ui.component.GuiZeroUtil;

public final class Reach extends Module {
   public transient NumberSetting distanceSetting;
   public static boolean activeState = false;

   @Override
   public void updateState() {
      this.setDisplayName("Reach \u00a77" + GuiZeroUtil.transformDistance(this.distanceSetting.getValue(), 1));
   }

   public Reach() {
      super("Reach", "Reach farther than normal.", 0, -1113857, Category.COMBAT);
      
      
      
      this.distanceSetting = new NumberSetting("Distance", 4.0, 1.0, 7.0, 0.1, this);
      this.updateModuleStateTypeArray(Module$StateType.WATCHDOG, Module$StateType.GWEN, Module$StateType.NCP);
      this.updateState13();
   }

   @Override
   public void onEnable() {
      activeState = true;
   }

   @Override
   public void onDisable() {
      activeState = false;
   }
}
