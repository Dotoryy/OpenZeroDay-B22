package intent.zeroday.ui.component;

import intent.zeroday.module.impl.player.RemoteDesktop;
import intent.zeroday.ui.anim.AnimationTimer;
import org.lwjgl.input.Mouse;

public final class GuiSlideAnimationTimer {
   public transient float renderPos;
   public static int dWheel;
   public transient float renderPos2;
   public transient AnimationTimer animationTimer = new AnimationTimer();
   public transient float animationTimer2;

   public void updateState() {
      
      if (this.animationTimer2 > this.renderPos) {
         this.animationTimer2 = this.renderPos - 0.001F;
      }

      if (this.animationTimer2 < 0.0F) {
         this.animationTimer2 = 0.0F;
      }

      if (Mouse.hasWheel()) {
         int value = (RemoteDesktop.activeState ? dWheel : 0) + Mouse.getDWheel();
         dWheel = 0;
         if (value < 0 && this.animationTimer2 <= this.renderPos) {
            this.animationTimer2 = this.animationTimer2 + this.renderPos2;
            this.animationTimer2 = Math.min(this.renderPos, this.animationTimer2);
            if (this.animationTimer2 < 0.0F) {
               this.animationTimer2 = 0.0F;
            }
         } else if (value > 0) {
            this.animationTimer2 = this.animationTimer2 - this.renderPos2;
            if (this.animationTimer2 < 0.0F) {
               this.animationTimer2 = 0.0F;
            }
         }
      }
   }

   public float getAngle() {
      return Math.round(this.animationTimer.getOutput() * 2.0F) / 2.0F;
   }

   public void resetState() {
      this.animationTimer.prevValue = 0.0F;
      this.animationTimer.currentValue = 0.0F;
      this.animationTimer2 = 0.0F;
   }

   public void updateState2() {
      this.animationTimer.interpolate(this.animationTimer2, 2.0F);
   }

   public float getAngle2() {
      return this.getAngle3() / this.renderPos;
   }

   public boolean isActive() {
      return this.renderPos > 0.0F;
   }

   public GuiSlideAnimationTimer(float renderPos, float renderPos2) {
      this.renderPos = renderPos;
      this.renderPos2 = renderPos2;
   }

   public float getAngle3() {
      return this.animationTimer.getOutput();
   }
}
