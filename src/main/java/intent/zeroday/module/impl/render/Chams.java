package intent.zeroday.module.impl.render;

import intent.zeroday.module.Category;
import intent.zeroday.module.Module;
import intent.zeroday.setting.impl.ModeSetting;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;

public final class Chams extends Module {
   public static boolean activeState = false;
   public transient ModeSetting colorFillSetting;

   @Override
   public void updateState() {
      this.setDisplayName(this.name + " \u00a77" + this.colorFillSetting.getMode());
   }

   public Chams() {
      super("Chams", "See entities through walls.", 0, -597760, Category.RENDER);
      
      
      
      this.colorFillSetting = new ModeSetting("Mode", this, "No Walls", "Color Fill");
      this.updateState13();
   }

   @Override
   public void onDisable() {
      activeState = false;
   }

   @Override
   public void onEnable() {
      
      
      label16: {
         
         
         
         boolean activeState2 = Draw3DPlayer.activeState;
         if (Draw3DPlayer.activeState) {
               break label16;
            }

            activeState2 = true;

         activeState = activeState2;
         return;
      }

      GuiZeroCustomUtil.handleString("Module Conflict", "Chams may not be enabled when Draw3DPlayer is enabled.", 1500L, GuiZeroModeType.INFO);
      this.toggle();
   }
}
