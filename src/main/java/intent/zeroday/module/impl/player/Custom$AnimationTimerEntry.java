package intent.zeroday.module.impl.player;

import intent.zeroday.ui.anim.AnimationTimer;
import intent.zeroday.util.TimerUtil;

// $VF: synthetic class
public final class Custom$AnimationTimerEntry {
   public transient boolean active;
   public transient String nameText = "";
   public transient AnimationTimer animationTimer;
   public transient TimerUtil timerUtil = new TimerUtil();

   public Custom$AnimationTimerEntry(String nameText) {
      this.animationTimer = new AnimationTimer();
      this.nameText = nameText;
      this.timerUtil.reset();
   }
}
