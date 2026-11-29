package intent.zeroday.setting.impl;

import intent.zeroday.module.Module;
import intent.zeroday.setting.Setting;
import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.ui.component.GuiZeroModeType;
import intent.zeroday.ui.component.GuiZeroCustomUtil;
import java.util.function.Supplier;
import intent.zeroday.ui.screen.GuiModernClickGui;

public final class ActionSetting extends Setting {
   public transient Runnable runnable;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   transient String nameText;

   public void updateState() {
      
      

      try {
         this.runnable.run();
      } catch (NullPointerException nullPointerException) {
         
         
         GuiZeroCustomUtil.handleString2(
            "Execution Error", "Was unable to perform button action subroutine.", GuiZeroModeType.IMPORTANT, GuiModernClickGui.class
         );
      }
   }

   public ActionSetting(String str, Runnable runnable2, Module module2) {
      this(str, runnable2, module2, null);
   }

   public String getNameText() {
      return this.nameText;
   }

   public ActionSetting(String nameText, Runnable runnable3, Module module3, Supplier<Boolean> supplier) {
      super(module3, nameText, supplier);
      this.nameText = nameText;
      this.runnable = runnable3;
   }

   public void setNameText(String nameText) {
      this.nameText = nameText;
   }
}
