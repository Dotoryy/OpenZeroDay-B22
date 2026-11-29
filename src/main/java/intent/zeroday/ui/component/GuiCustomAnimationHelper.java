package intent.zeroday.ui.component;
import intent.zeroday.util.TimerUtil;


import intent.zeroday.ui.anim.AnimationTimer;
import java.util.List;

public abstract class GuiCustomAnimationHelper {
   public transient AnimationTimer animationTimer;
   public transient GuiSlideAnimationTimer guiSlideAnimationTimer;
   public transient int offsetPx;
   public transient boolean expanded;
   public transient TimerUtil timerUtil = new TimerUtil();
   public transient AnimationTimer animationTimer2;
   public transient int offsetPx2;
   public transient int offsetPx3;
   public transient int offsetPx4;

   public GuiCustomAnimationHelper() {
      this.guiSlideAnimationTimer = new GuiSlideAnimationTimer(0.0F, 0.0F);
      this.animationTimer = new AnimationTimer();
      this.animationTimer2 = new AnimationTimer();
   }

   public abstract String getName();

   public abstract String getId();

   public abstract String getString();

   public abstract List<GuiCustomAnimationTimer> getCopyOnWriteArrayList();
}
