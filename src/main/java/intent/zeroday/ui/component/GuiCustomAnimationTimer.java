package intent.zeroday.ui.component;

import intent.zeroday.ui.anim.AnimationTimer;

public abstract class GuiCustomAnimationTimer {
   public transient float renderPos;
   public transient boolean expanded;
   public transient boolean expanded2;
   public transient int offsetPx;
   public transient boolean expanded3;
   public transient float renderPos2;
   public transient int offsetPx2;
   public transient float renderPos3;
   public transient float renderPos4;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   public transient int offsetPx3;
   public transient float renderPos5;
   public transient float renderPos6;
   public transient int offsetPx4;
   public transient AnimationTimer animationTimer2 = new AnimationTimer();

   public GuiCustomAnimationTimer() {
      this.renderPos3 = -1.0F;
   }

   public abstract String getUrl2();
}
